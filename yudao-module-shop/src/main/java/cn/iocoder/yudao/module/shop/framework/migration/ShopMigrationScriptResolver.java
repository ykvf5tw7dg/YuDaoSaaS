package cn.iocoder.yudao.module.shop.framework.migration;

import cn.hutool.core.util.HexUtil;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.stream.Stream;

import org.springframework.core.io.Resource;
import org.springframework.core.io.support.PathMatchingResourcePatternResolver;
import org.springframework.core.io.support.ResourcePatternResolver;
import org.springframework.stereotype.Component;

/**
 * Shop 数据库迁移脚本解析器。
 */
@Component
public class ShopMigrationScriptResolver {

    private static final Pattern SCRIPT_NAME_PATTERN = Pattern.compile("^V([0-9]+(?:\\.[0-9]+)*)__([A-Za-z0-9_-]+)\\.sql$");
    private static final String CLASSPATH_PREFIX = "classpath:";
    private static final String CLASSPATH_ALL_PREFIX = "classpath*:";

    private final ResourcePatternResolver resourcePatternResolver;

    public ShopMigrationScriptResolver() {
        this(new PathMatchingResourcePatternResolver());
    }

    ShopMigrationScriptResolver(ResourcePatternResolver resourcePatternResolver) {
        this.resourcePatternResolver = resourcePatternResolver;
    }

    /**
     * 解析指定目录下的版本 SQL 脚本。
     *
     * @param location SQL 目录
     * @return 按版本号升序排列的脚本列表
     */
    public List<ShopMigrationScript> resolveScripts(String location) {
        if (location != null && (location.startsWith(CLASSPATH_PREFIX) || location.startsWith(CLASSPATH_ALL_PREFIX))) {
            return resolveClasspathScripts(location);
        }
        Path sqlDirectory = Path.of(location);
        if (!Files.exists(sqlDirectory)) {
            return List.of();
        }
        if (!Files.isDirectory(sqlDirectory)) {
            throw new IllegalStateException("Shop SQL 路径不是目录：" + location);
        }

        List<ShopMigrationScript> scripts = new ArrayList<>();
        try (Stream<Path> stream = Files.list(sqlDirectory)) {
            stream.filter(Files::isRegularFile)
                    .filter(path -> SCRIPT_NAME_PATTERN.matcher(path.getFileName().toString()).matches())
                    .forEach(path -> scripts.add(resolveScript(path)));
        } catch (IOException ex) {
            throw new IllegalStateException("读取 Shop SQL 目录失败：" + location, ex);
        }

        validateDuplicateVersion(scripts);
        scripts.sort(Comparator.comparing(ShopMigrationScript::getVersion, this::compareVersion));
        return scripts;
    }

    private List<ShopMigrationScript> resolveClasspathScripts(String location) {
        String resourcePath = location.startsWith(CLASSPATH_ALL_PREFIX)
                ? location.substring(CLASSPATH_ALL_PREFIX.length())
                : location.substring(CLASSPATH_PREFIX.length());
        resourcePath = trimSlashes(resourcePath);
        String pattern = CLASSPATH_ALL_PREFIX + resourcePath + "/V*__*.sql";
        List<ShopMigrationScript> scripts = new ArrayList<>();
        try {
            for (Resource resource : resourcePatternResolver.getResources(pattern)) {
                if (resource.isReadable() && resource.getFilename() != null
                        && SCRIPT_NAME_PATTERN.matcher(resource.getFilename()).matches()) {
                    scripts.add(resolveScript(resource));
                }
            }
        } catch (IOException ex) {
            throw new IllegalStateException("读取 Shop SQL 资源目录失败：" + location, ex);
        }
        validateDuplicateVersion(scripts);
        scripts.sort(Comparator.comparing(ShopMigrationScript::getVersion, this::compareVersion));
        return scripts;
    }

    private ShopMigrationScript resolveScript(Path path) {
        String scriptName = path.getFileName().toString();
        Matcher matcher = SCRIPT_NAME_PATTERN.matcher(scriptName);
        if (!matcher.matches()) {
            throw new IllegalStateException("Shop SQL 文件名不符合规范：" + scriptName);
        }

        try {
            String content = Files.readString(path, StandardCharsets.UTF_8);
            return new ShopMigrationScript(matcher.group(1), scriptName, content, checksum(content));
        } catch (IOException ex) {
            throw new IllegalStateException("读取 Shop SQL 文件失败：" + scriptName, ex);
        }
    }

    private ShopMigrationScript resolveScript(Resource resource) {
        String scriptName = resource.getFilename();
        Matcher matcher = SCRIPT_NAME_PATTERN.matcher(scriptName);
        if (!matcher.matches()) {
            throw new IllegalStateException("Shop SQL 文件名不符合规范：" + scriptName);
        }
        try (var inputStream = resource.getInputStream()) {
            String content = new String(inputStream.readAllBytes(), StandardCharsets.UTF_8);
            return new ShopMigrationScript(matcher.group(1), scriptName, content, checksum(content));
        } catch (IOException ex) {
            throw new IllegalStateException("读取 Shop SQL 资源失败：" + scriptName, ex);
        }
    }

    private String trimSlashes(String value) {
        String result = value == null ? "" : value.trim();
        while (result.startsWith("/")) {
            result = result.substring(1);
        }
        while (result.endsWith("/")) {
            result = result.substring(0, result.length() - 1);
        }
        return result;
    }

    private void validateDuplicateVersion(List<ShopMigrationScript> scripts) {
        Set<String> versions = new HashSet<>();
        for (ShopMigrationScript script : scripts) {
            if (!versions.add(script.getVersion())) {
                throw new IllegalStateException("Shop SQL 版本重复：" + script.getVersion());
            }
        }
    }

    private int compareVersion(String left, String right) {
        String[] leftParts = left.split("\\.");
        String[] rightParts = right.split("\\.");
        int maxLength = Math.max(leftParts.length, rightParts.length);
        for (int i = 0; i < maxLength; i++) {
            int leftPart = i < leftParts.length ? Integer.parseInt(leftParts[i]) : 0;
            int rightPart = i < rightParts.length ? Integer.parseInt(rightParts[i]) : 0;
            if (leftPart != rightPart) {
                return Integer.compare(leftPart, rightPart);
            }
        }
        return 0;
    }

    private String checksum(String content) {
        try {
            MessageDigest digest = MessageDigest.getInstance("SHA-256");
            return HexUtil.encodeHexStr(digest.digest(content.getBytes(StandardCharsets.UTF_8)));
        } catch (NoSuchAlgorithmException ex) {
            throw new IllegalStateException("当前 JDK 不支持 SHA-256", ex);
        }
    }

}
