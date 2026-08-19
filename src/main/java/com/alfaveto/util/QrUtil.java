package com.alfaveto.util;

import com.google.zxing.BarcodeFormat;
import com.google.zxing.EncodeHintType;
import com.google.zxing.MultiFormatWriter;
import com.google.zxing.client.j2se.MatrixToImageWriter;
import com.google.zxing.common.BitMatrix;
import jakarta.enterprise.context.ApplicationScoped;

import java.io.ByteArrayOutputStream;
import java.util.HashMap;
import java.util.Map;

@ApplicationScoped
public class QrUtil {

    /**
     * Generates a QR code image as a byte array (PNG format) from input text/URL.
     *
     * @param text   The content to encode (e.g., AADE verification URL)
     * @param width  Width of the output image in pixels
     * @param height Height of the output image in pixels
     * @return PNG image bytes
     */
    public byte[] generateQrCodeImage(String text, int width, int height) {
        try {
            Map<EncodeHintType, Object> hints = new HashMap<>();
            hints.put(EncodeHintType.CHARACTER_SET, "UTF-8");

            // Encode the string into a matrix of black/white pixels
            BitMatrix bitMatrix = new MultiFormatWriter().encode(
                    text,
                    BarcodeFormat.QR_CODE,
                    width,
                    height,
                    hints
            );

            // Write the matrix directly to a byte array stream as a PNG
            ByteArrayOutputStream outputStream = new ByteArrayOutputStream();
            MatrixToImageWriter.writeToStream(bitMatrix, "PNG", outputStream);

            return outputStream.toByteArray();
        } catch (Exception e) {
            throw new RuntimeException("Failed to generate QR code image", e);
        }
    }
}