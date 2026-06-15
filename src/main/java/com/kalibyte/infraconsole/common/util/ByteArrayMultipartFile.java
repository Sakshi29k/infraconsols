package com.kalibyte.infraconsole.common.util;

import org.springframework.web.multipart.MultipartFile;

import java.io.ByteArrayInputStream;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.Path;

/**
 * A {@link MultipartFile} implementation backed by a {@code byte[]}.
 *
 * <p>Used when programmatically generated files (e.g., PDFs, Excel reports)
 * need to be stored via {@link com.kalibyte.infraconsole.fileservice.FileStorageService}.
 *
 * <p>This adapter allows in-memory byte arrays to be treated as uploaded files,
 * enabling consistent storage patterns across user-uploaded and system-generated content.
 *
 * <h3>Usage Example</h3>
 * <pre>{@code
 * byte[] pdfBytes = pdfGenerator.generate(...);
 * MultipartFile file = new ByteArrayMultipartFile(
 *     pdfBytes,
 *     "offer-letter",
 *     "Offer_Letter_John_Doe.pdf",
 *     "application/pdf"
 * );
 * String path = fileStorageService.storeFile(file, "offer-letters");
 * }</pre>
 *
 * @author Kalibyte Development Team
 * @since 1.0
 */
public class ByteArrayMultipartFile implements MultipartFile {

    private final byte[] content;
    private final String name;
    private final String originalFilename;
    private final String contentType;

    /**
     * Constructs a new {@code ByteArrayMultipartFile}.
     *
     * @param content          the file content as a byte array (must not be {@code null})
     * @param name             the form field name (arbitrary for programmatic use)
     * @param originalFilename the filename with extension (used for MIME type detection)
     * @param contentType      the MIME type (e.g., {@code "application/pdf"})
     * @throws IllegalArgumentException if {@code content} or {@code originalFilename} is {@code null}
     */
    public ByteArrayMultipartFile(byte[] content,
                                  String name,
                                  String originalFilename,
                                  String contentType) {
        if (content == null) {
            throw new IllegalArgumentException("Content must not be null");
        }
        if (originalFilename == null || originalFilename.isBlank()) {
            throw new IllegalArgumentException("Original filename must not be null or blank");
        }

        this.content = content;
        this.name = name != null ? name : "file";
        this.originalFilename = originalFilename;
        this.contentType = contentType != null ? contentType : "application/octet-stream";
    }

    /**
     * Convenience constructor with default field name "file".
     *
     * @param content          the file content
     * @param originalFilename the filename with extension
     * @param contentType      the MIME type
     */
    public ByteArrayMultipartFile(byte[] content,
                                  String originalFilename,
                                  String contentType) {
        this(content, "file", originalFilename, contentType);
    }

    @Override
    public String getName() {
        return name;
    }

    @Override
    public String getOriginalFilename() {
        return originalFilename;
    }

    @Override
    public String getContentType() {
        return contentType;
    }

    @Override
    public boolean isEmpty() {
        return content.length == 0;
    }

    @Override
    public long getSize() {
        return content.length;
    }

    @Override
    public byte[] getBytes() throws IOException {
        return content;
    }

    @Override
    public InputStream getInputStream() throws IOException {
        return new ByteArrayInputStream(content);
    }

    /**
     * Writes the file content to the specified destination.
     *
     * @param dest the destination file (parent directory must exist)
     * @throws IOException              if an I/O error occurs
     * @throws IllegalStateException    if file has already been moved
     */
    @Override
    public void transferTo(File dest) throws IOException, IllegalStateException {
        Files.write(dest.toPath(), content);
    }

    /**
     * Writes the file content to the specified destination path.
     *
     * @param dest the destination path (parent directory must exist)
     * @throws IOException              if an I/O error occurs
     * @throws IllegalStateException    if file has already been moved
     * @since Spring Framework 5.1
     */
    public void transferTo(Path dest) throws IOException, IllegalStateException {
        Files.write(dest, content);
    }

    @Override
    public String toString() {
        return "ByteArrayMultipartFile{" +
                "name='" + name + '\'' +
                ", originalFilename='" + originalFilename + '\'' +
                ", contentType='" + contentType + '\'' +
                ", size=" + content.length +
                " bytes}";
    }
}