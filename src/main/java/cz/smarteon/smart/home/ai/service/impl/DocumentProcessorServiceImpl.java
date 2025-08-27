package cz.smarteon.smart.home.ai.service.impl;

import com.opencsv.CSVReader;
import cz.smarteon.smart.home.ai.model.Document;
import cz.smarteon.smart.home.ai.model.DocumentSegment;
import cz.smarteon.smart.home.ai.model.ProcessingStatus;
import cz.smarteon.smart.home.ai.service.DocumentProcessorService;
import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.text.PDFTextStripper;
import org.jsoup.Jsoup;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;
import java.io.IOException;
import java.io.InputStreamReader;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Service
public class DocumentProcessorServiceImpl implements DocumentProcessorService {

    private static final Logger log = LoggerFactory.getLogger(DocumentProcessorServiceImpl.class);

    @Override
    public Document processDocument(MultipartFile file) {
        String contentType = file.getContentType();
        Document document = new Document();
        document.setOriginalFileName(file.getOriginalFilename());
        document.setUploadedAt(LocalDateTime.now());
        document.setStatus(ProcessingStatus.PROCESSING);

        try {
            if (contentType != null) {
                if (contentType.equals("application/pdf")) {
                    return processPdf(file);
                } else if (contentType.equals("text/html")) {
                    return processHtml(file);
                } else if (contentType.equals("text/csv")) {
                    return processCsv(file);
                } else if (contentType.startsWith("image/")) {
                    return processImageWithText(file);
                }
            }
            document.setStatus(ProcessingStatus.FAILED);
        } catch (Exception e) {
            log.error("Error processing document: {}", file.getOriginalFilename(), e);
            document.setStatus(ProcessingStatus.FAILED);
        }

        return document;
    }

    @Override
    public Document processPdf(MultipartFile file) {
        Document document = new Document();
        document.setOriginalFileName(file.getOriginalFilename());
        document.setFileType("PDF");
        document.setUploadedAt(LocalDateTime.now());

        try (PDDocument pdfDocument = PDDocument.load(file.getInputStream())) {
            PDFTextStripper stripper = new PDFTextStripper();
            String text = stripper.getText(pdfDocument);
            
            // Простая сегментация текста
            List<DocumentSegment> segments = new ArrayList<>();
            String[] paragraphs = text.split("\n\n");
            
            for (int i = 0; i < paragraphs.length; i++) {
                DocumentSegment segment = new DocumentSegment();
                segment.setSegmentType("PARAGRAPH");
                segment.setContent(paragraphs[i].trim());
                segment.setSegmentOrder(i);
                segments.add(segment);
            }
            
            document.setSegments(segments);
            document.setStatus(ProcessingStatus.COMPLETED);
            document.setProcessedAt(LocalDateTime.now());
            
        } catch (IOException e) {
            log.error("Error processing PDF: {}", file.getOriginalFilename(), e);
            document.setStatus(ProcessingStatus.FAILED);
        }
        
        return document;
    }

    @Override
    public Document processHtml(MultipartFile file) {
        Document document = new Document();
        document.setOriginalFileName(file.getOriginalFilename());
        document.setFileType("HTML");
        document.setUploadedAt(LocalDateTime.now());

        try {
            String htmlContent = new String(file.getBytes());
            var doc = Jsoup.parse(htmlContent);
            
            List<DocumentSegment> segments = new ArrayList<>();
            doc.select("h1, h2, h3, h4, h5, h6").forEach(element -> {
                DocumentSegment segment = new DocumentSegment();
                segment.setSegmentType("HEADING");
                segment.setContent(element.text());
                segment.setSegmentOrder(segments.size());
                segments.add(segment);
            });
            

            doc.select("p").forEach(element -> {
                DocumentSegment segment = new DocumentSegment();
                segment.setSegmentType("PARAGRAPH");
                segment.setContent(element.text());
                segment.setSegmentOrder(segments.size());
                segments.add(segment);
            });
            
            document.setSegments(segments);
            document.setStatus(ProcessingStatus.COMPLETED);
            document.setProcessedAt(LocalDateTime.now());
            
        } catch (IOException e) {
            log.error("Error processing HTML: {}", file.getOriginalFilename(), e);
            document.setStatus(ProcessingStatus.FAILED);
        }
        
        return document;
    }

    @Override
    public Document processCsv(MultipartFile file) {
        Document document = new Document();
        document.setOriginalFileName(file.getOriginalFilename());
        document.setFileType("CSV");
        document.setUploadedAt(LocalDateTime.now());
        try (CSVReader reader = new CSVReader(new InputStreamReader(file.getInputStream()))) {
            List<String[]> allData = reader.readAll();
            List<DocumentSegment> segments = new ArrayList<>();
            for (int i = 0; i < allData.size(); i++) {
                String[] row = allData.get(i);
                DocumentSegment segment = new DocumentSegment();
                segment.setSegmentType("TABLE_ROW");
                segment.setContent(String.join(" | ", row));
                segment.setSegmentOrder(i);
                segments.add(segment);
            }
            
            document.setSegments(segments);
            document.setStatus(ProcessingStatus.COMPLETED);
            document.setProcessedAt(LocalDateTime.now());
        } catch (Exception e) {
            log.error("Error processing CSV: {}", file.getOriginalFilename(), e);
            document.setStatus(ProcessingStatus.FAILED);
        }
        
        return document;
    }

    @Override
    public Document processImageWithText(MultipartFile file) {
        Document document = new Document();
        document.setOriginalFileName(file.getOriginalFilename());
        document.setFileType("IMAGE");
        document.setUploadedAt(LocalDateTime.now());
        document.setStatus(ProcessingStatus.FAILED); // По умолчанию
        log.warn("OCR processing not implemented for file: {}", file.getOriginalFilename());
        return document;
    }
}