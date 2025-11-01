package com.art.steamaccountbook.utils;

import org.apache.commons.lang3.StringUtils;
import java.io.*;
import java.nio.charset.StandardCharsets;
import java.nio.file.*;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Stream;

/**
 * 文件操作工具类
 */
public class FileUtils {

    /**
     * 读取文件内容为字符串
     *
     * @param filePath 文件路径
     * @return 文件内容
     */
    public static String readFileToString(String filePath) {
        if (StringUtils.isBlank(filePath)) {
            return null;
        }

        try {
            return Files.readString(Paths.get(filePath), StandardCharsets.UTF_8);
        } catch (IOException e) {
            throw new RuntimeException("读取文件失败: " + filePath, e);
        }
    }

    /**
     * 将字符串写入文件
     *
     * @param filePath 文件路径
     * @param content  文件内容
     */
    public static void writeStringToFile(String filePath, String content) {
        if (StringUtils.isBlank(filePath)) {
            throw new IllegalArgumentException("文件路径不能为空");
        }

        try {
            // 确保父目录存在
            Path path = Paths.get(filePath);
            if (path.getParent() != null) {
                Files.createDirectories(path.getParent());
            }
            Files.writeString(path, content, StandardCharsets.UTF_8, StandardOpenOption.CREATE, StandardOpenOption.TRUNCATE_EXISTING);
        } catch (IOException e) {
            throw new RuntimeException("写入文件失败: " + filePath, e);
        }
    }

    /**
     * 追加内容到文件
     *
     * @param filePath 文件路径
     * @param content  要追加的内容
     */
    public static void appendStringToFile(String filePath, String content) {
        if (StringUtils.isBlank(filePath)) {
            throw new IllegalArgumentException("文件路径不能为空");
        }

        try {
            // 确保父目录存在
            Path path = Paths.get(filePath);
            if (path.getParent() != null) {
                Files.createDirectories(path.getParent());
            }
            Files.writeString(path, content, StandardCharsets.UTF_8, StandardOpenOption.CREATE, StandardOpenOption.APPEND);
        } catch (IOException e) {
            throw new RuntimeException("追加文件失败: " + filePath, e);
        }
    }

    /**
     * 读取文件所有行
     *
     * @param filePath 文件路径
     * @return 文件行列表
     */
    public static List<String> readLines(String filePath) {
        if (StringUtils.isBlank(filePath)) {
            return new ArrayList<>();
        }

        try {
            return Files.readAllLines(Paths.get(filePath), StandardCharsets.UTF_8);
        } catch (IOException e) {
            throw new RuntimeException("读取文件行失败: " + filePath, e);
        }
    }

    /**
     * 将行列表写入文件
     *
     * @param filePath 文件路径
     * @param lines    行列表
     */
    public static void writeLines(String filePath, List<String> lines) {
        if (StringUtils.isBlank(filePath)) {
            throw new IllegalArgumentException("文件路径不能为空");
        }

        if (lines == null) {
            lines = new ArrayList<>();
        }

        try {
            // 确保父目录存在
            Path path = Paths.get(filePath);
            if (path.getParent() != null) {
                Files.createDirectories(path.getParent());
            }
            Files.write(path, lines, StandardCharsets.UTF_8, StandardOpenOption.CREATE, StandardOpenOption.TRUNCATE_EXISTING);
        } catch (IOException e) {
            throw new RuntimeException("写入文件行失败: " + filePath, e);
        }
    }

    /**
     * 检查文件是否存在
     *
     * @param filePath 文件路径
     * @return 是否存在
     */
    public static boolean fileExists(String filePath) {
        if (StringUtils.isBlank(filePath)) {
            return false;
        }

        return Files.exists(Paths.get(filePath));
    }

    /**
     * 创建目录
     *
     * @param dirPath 目录路径
     */
    public static void createDirectory(String dirPath) {
        if (StringUtils.isBlank(dirPath)) {
            throw new IllegalArgumentException("目录路径不能为空");
        }

        try {
            Files.createDirectories(Paths.get(dirPath));
        } catch (IOException e) {
            throw new RuntimeException("创建目录失败: " + dirPath, e);
        }
    }

    /**
     * 删除文件或目录
     *
     * @param filePath 文件或目录路径
     */
    public static void delete(String filePath) {
        if (StringUtils.isBlank(filePath)) {
            return;
        }

        try {
            Path path = Paths.get(filePath);
            if (Files.isDirectory(path)) {
                try (Stream<Path> paths = Files.walk(path)) {
                    paths.sorted((a, b) -> -a.compareTo(b)) // 反向排序，先删除文件再删除目录
                         .forEach(p -> {
                             try {
                                 Files.delete(p);
                             } catch (IOException e) {
                                 throw new RuntimeException("删除失败: " + p, e);
                             }
                         });
                }
            } else {
                Files.deleteIfExists(path);
            }
        } catch (IOException e) {
            throw new RuntimeException("删除失败: " + filePath, e);
        }
    }

    /**
     * 获取文件扩展名
     *
     * @param fileName 文件名
     * @return 扩展名，不包含点号
     */
    public static String getFileExtension(String fileName) {
        if (StringUtils.isBlank(fileName)) {
            return "";
        }

        int lastDotIndex = fileName.lastIndexOf('.');
        if (lastDotIndex == -1 || lastDotIndex == fileName.length() - 1) {
            return "";
        }

        return fileName.substring(lastDotIndex + 1);
    }

    /**
     * 获取不带扩展名的文件名
     *
     * @param fileName 文件名
     * @return 不带扩展名的文件名
     */
    public static String getFileNameWithoutExtension(String fileName) {
        if (StringUtils.isBlank(fileName)) {
            return "";
        }

        int lastDotIndex = fileName.lastIndexOf('.');
        if (lastDotIndex == -1) {
            return fileName;
        }

        return fileName.substring(0, lastDotIndex);
    }

    /**
     * 复制文件
     *
     * @param sourcePath 源文件路径
     * @param targetPath 目标文件路径
     */
    public static void copyFile(String sourcePath, String targetPath) {
        if (StringUtils.isBlank(sourcePath) || StringUtils.isBlank(targetPath)) {
            throw new IllegalArgumentException("源文件路径和目标文件路径不能为空");
        }

        try {
            Path source = Paths.get(sourcePath);
            Path target = Paths.get(targetPath);

            // 确保目标目录存在
            if (target.getParent() != null) {
                Files.createDirectories(target.getParent());
            }

            Files.copy(source, target, StandardCopyOption.REPLACE_EXISTING);
        } catch (IOException e) {
            throw new RuntimeException("复制文件失败: " + sourcePath + " -> " + targetPath, e);
        }
    }

    /**
     * 移动文件
     *
     * @param sourcePath 源文件路径
     * @param targetPath 目标文件路径
     */
    public static void moveFile(String sourcePath, String targetPath) {
        if (StringUtils.isBlank(sourcePath) || StringUtils.isBlank(targetPath)) {
            throw new IllegalArgumentException("源文件路径和目标文件路径不能为空");
        }

        try {
            Path source = Paths.get(sourcePath);
            Path target = Paths.get(targetPath);

            // 确保目标目录存在
            if (target.getParent() != null) {
                Files.createDirectories(target.getParent());
            }

            Files.move(source, target, StandardCopyOption.REPLACE_EXISTING);
        } catch (IOException e) {
            throw new RuntimeException("移动文件失败: " + sourcePath + " -> " + targetPath, e);
        }
    }

    /**
     * 获取文件大小（字节）
     *
     * @param filePath 文件路径
     * @return 文件大小
     */
    public static long getFileSize(String filePath) {
        if (StringUtils.isBlank(filePath)) {
            return 0;
        }

        try {
            return Files.size(Paths.get(filePath));
        } catch (IOException e) {
            throw new RuntimeException("获取文件大小失败: " + filePath, e);
        }
    }
}