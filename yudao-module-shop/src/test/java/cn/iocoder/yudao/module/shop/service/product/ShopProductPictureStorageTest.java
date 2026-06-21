package cn.iocoder.yudao.module.shop.service.product;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;
import org.springframework.mock.web.MockMultipartFile;

import java.nio.file.Files;
import java.nio.file.Path;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

class ShopProductPictureStorageTest {

    @TempDir
    Path tempDir;

    @Test
    void saveImage_replacesOldLocalPicture() throws Exception {
        ShopProductPictureStorage storage = new ShopProductPictureStorage(tempDir);
        String oldUrl = storage.save(new MockMultipartFile("file", "old.png", "image/png", "old".getBytes()), null);
        Path oldPath = tempDir.resolve(oldUrl.replace("/product-picture/", ""));
        assertTrue(Files.exists(oldPath));

        String newUrl = storage.save(new MockMultipartFile("file", "new.jpg", "image/jpeg", "new".getBytes()), oldUrl);

        assertTrue(newUrl.startsWith("/product-picture/"));
        assertTrue(Files.exists(tempDir.resolve(newUrl.replace("/product-picture/", ""))));
        assertFalse(Files.exists(oldPath));
    }

    @Test
    void deleteImage_removesLocalPicture() throws Exception {
        ShopProductPictureStorage storage = new ShopProductPictureStorage(tempDir);
        String imageUrl = storage.save(new MockMultipartFile("file", "old.png", "image/png", "old".getBytes()), null);
        Path imagePath = tempDir.resolve(imageUrl.replace("/product-picture/", ""));
        assertTrue(Files.exists(imagePath));

        storage.delete(imageUrl);

        assertFalse(Files.exists(imagePath));
    }

}
