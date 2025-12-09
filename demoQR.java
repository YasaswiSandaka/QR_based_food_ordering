package com.userface.QR;

import java.io.File;
import java.nio.file.FileSystems;
import java.nio.file.Path;
import com.google.zxing.BarcodeFormat;
import com.google.zxing.WriterException;
import com.google.zxing.client.j2se.MatrixToImageWriter;
import com.google.zxing.common.BitMatrix;
import com.google.zxing.qrcode.QRCodeWriter;

public class demoQR {
    public static void main(String[] args) {
        try {
            // Replace with your laptop IP
            String restaurantURL = "http://192.168.0.2:8080/QR_based_food_ordering/menu.jsp";

            String filePath = "C:\\Users\\YASASWI\\eclipse-workspace\\jee1\\QR_based_food_ordering\\restaurantQR.jpg";
            int width = 300;
            int height = 300;

            QRCodeWriter qrCodeWriter = new QRCodeWriter();
            BitMatrix bitMatrix = qrCodeWriter.encode(restaurantURL, BarcodeFormat.QR_CODE, width, height);

            Path path = FileSystems.getDefault().getPath(filePath);
            MatrixToImageWriter.writeToPath(bitMatrix, "jpg", path);

            System.out.println("✔ QR Code Generated Successfully!");
            System.out.println("Saved at: " + filePath);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
