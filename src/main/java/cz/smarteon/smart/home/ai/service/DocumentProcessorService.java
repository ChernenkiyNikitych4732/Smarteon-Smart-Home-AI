package cz.smarteon.smart.home.ai.service;

import cz.smarteon.smart.home.ai.model.Document;
import org.springframework.web.multipart.MultipartFile;

public interface DocumentProcessorService {
    Document processDocument(MultipartFile file);
    Document processPdf(MultipartFile file);
    Document processHtml(MultipartFile file);
    Document processCsv(MultipartFile file);
    Document processImageWithText(MultipartFile file);
}