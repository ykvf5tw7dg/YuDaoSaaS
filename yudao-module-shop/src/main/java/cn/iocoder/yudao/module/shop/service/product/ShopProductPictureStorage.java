package cn.iocoder.yudao.module.shop.service.product;

import org.springframework.stereotype.Component;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Locale;
import java.util.UUID;

import static cn.iocoder.yudao.framework.common.exception.util.ServiceExceptionUtil.exception;
import static cn.iocoder.yudao.module.shop.enums.ErrorCodeConstants.SHOP_PRODUCT_PICTURE_INVALID;

/**
 * 商品图片本地存储。
 */
@Component
public class ShopProductPictureStorage {

    private static final String URL_PREFIX = "/product-picture/";
    private static final DateTimeFormatter FILE_TIME_FORMATTER = DateTimeFormatter.ofPattern("yyyyMMddHHmmssSSS");

    private final Path baseDir;

    public ShopProductPictureStorage() {
        this(Paths.get("product_picture").toAbsolutePath().normalize());
    }

    ShopProductPictureStorage(Path baseDir) {
        this.baseDir = baseDir.toAbsolutePath().normalize();
    }

    /**
     * 保存新图片，并在保存成功后删除旧的本地图片。
     *
     * @param file        新图片
     * @param oldImageUrl 旧图片地址
     * @return 新图片地址
     */
    public String save(MultipartFile file, String oldImageUrl) {
        validateImage(file);
        try {
            Files.createDirectories(baseDir);
            String filename = buildFilename(file);
            Path targetPath = baseDir.resolve(filename).normalize();
            try (InputStream inputStream = file.getInputStream()) {
                Files.copy(inputStream, targetPath);
            }
            deleteLocalFile(oldImageUrl);
            return URL_PREFIX + filename;
        } catch (IOException ex) {
            throw exception(SHOP_PRODUCT_PICTURE_INVALID);
        }
    }

    /**
     * 删除本地商品图片。
     *
     * @param imageUrl 图片地址
     */
    public void delete(String imageUrl) {
        try {
            deleteLocalFile(imageUrl);
        } catch (IOException ex) {
            throw exception(SHOP_PRODUCT_PICTURE_INVALID);
        }
    }

    public String getResourceLocation() {
        return baseDir.toUri().toString();
    }

    public Path getBaseDir() {
        return baseDir;
    }

    public Path resolveLocalFile(String imageUrl) {
        if (imageUrl == null || !imageUrl.startsWith(URL_PREFIX)) {
            return null;
        }
        String filename = imageUrl.substring(URL_PREFIX.length());
        if (filename.contains("/") || filename.contains("\\")) {
            return null;
        }
        return baseDir.resolve(filename).normalize();
    }

    public String toImageUrl(Path path) {
        Path normalized = path.toAbsolutePath().normalize();
        if (!normalized.startsWith(baseDir)) {
            return null;
        }
        Path relative = baseDir.relativize(normalized);
        if (relative.getNameCount() != 1) {
            return null;
        }
        return URL_PREFIX + relative.getFileName();
    }

    private void validateImage(MultipartFile file) {
        if (file == null || file.isEmpty() || file.getContentType() == null
                || !file.getContentType().toLowerCase(Locale.ROOT).startsWith("image/")) {
            throw exception(SHOP_PRODUCT_PICTURE_INVALID);
        }
    }

    private String buildFilename(MultipartFile file) {
        String extension = getExtension(file);
        return LocalDateTime.now().format(FILE_TIME_FORMATTER) + "_" + UUID.randomUUID() + extension;
    }

    private String getExtension(MultipartFile file) {
        String originalFilename = file.getOriginalFilename();
        if (originalFilename != null) {
            int dotIndex = originalFilename.lastIndexOf('.');
            if (dotIndex >= 0 && dotIndex < originalFilename.length() - 1) {
                String extension = originalFilename.substring(dotIndex).toLowerCase(Locale.ROOT);
                if (extension.matches("\\.(jpg|jpeg|png|gif|webp|bmp)")) {
                    return extension;
                }
            }
        }
        String contentType = file.getContentType();
        if ("image/jpeg".equalsIgnoreCase(contentType)) {
            return ".jpg";
        }
        if ("image/png".equalsIgnoreCase(contentType)) {
            return ".png";
        }
        if ("image/gif".equalsIgnoreCase(contentType)) {
            return ".gif";
        }
        if ("image/webp".equalsIgnoreCase(contentType)) {
            return ".webp";
        }
        return ".png";
    }

    private void deleteLocalFile(String imageUrl) throws IOException {
        if (imageUrl == null || !imageUrl.startsWith(URL_PREFIX)) {
            return;
        }
        String filename = imageUrl.substring(URL_PREFIX.length());
        if (filename.contains("/") || filename.contains("\\")) {
            return;
        }
        Files.deleteIfExists(baseDir.resolve(filename).normalize());
    }

}
