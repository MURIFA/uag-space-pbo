/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.uagspace.util;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
/**
 *
 * @author USER
 */
public final class FileUtil {
    private static final String UPLOAD_DIR = "uploads";
    private FileUtil() {}
    public static boolean isValidDocument(File file) {
        if (file == null || !file.isFile()) return false;
        String name = file.getName().toLowerCase();
        boolean extOk = name.endsWith(".pdf") || name.endsWith(".jpg")
                || name.endsWith(".jpeg") || name.endsWith(".png");
        boolean sizeOk = file.length() <= 5L * 1024 * 1024; // Maks 5 MB
        return extOk && sizeOk;
    }
    public static String copyToUploads(File source) throws IOException {
        Path dir = Paths.get(UPLOAD_DIR);
        if (!Files.exists(dir)) Files.createDirectories(dir);
        String newName = System.currentTimeMillis() + "_" + 
source.getName().replaceAll("\\s+", "_");
        Path target = dir.resolve(newName);
        Files.copy(source.toPath(), target, StandardCopyOption.REPLACE_EXISTING);
        return target.toString();
    }
}
