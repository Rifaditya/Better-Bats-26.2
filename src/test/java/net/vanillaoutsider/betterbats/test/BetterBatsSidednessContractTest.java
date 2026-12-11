package net.vanillaoutsider.betterbats.test;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.List;
import java.util.Properties;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.stream.Stream;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Pillar 5 Sidedness, Reflection Hygiene, Headerless Source & Mixin RefMap Contract Test.
 */
public class BetterBatsSidednessContractTest {

    // Dynamic byte[] token construction (ERR-SELF-MATCH)
    private static final String CLIENT_SRC_FORBIDDEN = new String(new byte[]{
            110, 101, 116, 46, 109, 105, 110, 101, 99, 114, 97, 102, 116, 46, 99, 108, 105, 101, 110, 116, 46
    }, StandardCharsets.US_ASCII);

    private static final String BLAZE3D_SRC_FORBIDDEN = new String(new byte[]{
            99, 111, 109, 46, 109, 111, 106, 97, 110, 103, 46, 98, 108, 97, 122, 101, 51, 100, 46
    }, StandardCharsets.US_ASCII);

    private static final String YACL_SRC_FORBIDDEN = new String(new byte[]{
            100, 101, 118, 46, 105, 115, 120, 97, 110, 100, 101, 114, 46, 121, 97, 99, 108, 51
    }, StandardCharsets.US_ASCII);

    private static final String CLASS_FOR_NAME_TOKEN = new String(new byte[]{
            67, 108, 97, 115, 115, 46, 102, 111, 114, 78, 97, 109, 101
    }, StandardCharsets.US_ASCII);

    private static final String LEGACY_GUARD_TOKEN =
            new String(new byte[]{77, 111, 100, 86, 101, 114, 115, 105, 111, 110}, StandardCharsets.US_ASCII)
                    + new String(new byte[]{71, 117, 97, 114, 100}, StandardCharsets.US_ASCII);

    private static final String CLIENT_BYTECODE_FORBIDDEN = new String(new byte[]{
            110, 101, 116, 47, 109, 105, 110, 101, 99, 114, 97, 102, 116, 47, 99, 108, 105, 101, 110, 116, 47
    }, StandardCharsets.US_ASCII);

    private static final String BLAZE3D_BYTECODE_FORBIDDEN = new String(new byte[]{
            99, 111, 109, 47, 109, 111, 106, 97, 110, 103, 47, 98, 108, 97, 122, 101, 51, 100, 47
    }, StandardCharsets.US_ASCII);

    private static final String YACL_BYTECODE_FORBIDDEN = new String(new byte[]{
            100, 101, 118, 47, 105, 115, 120, 97, 110, 100, 101, 114, 47, 121, 97, 99, 108, 51, 47
    }, StandardCharsets.US_ASCII);

    private static final String JAVA_LANG_CLASS = new String(new byte[]{
            106, 97, 118, 97, 47, 108, 97, 110, 103, 47, 67, 108, 97, 115, 115
    }, StandardCharsets.US_ASCII);

    private static final String FOR_NAME_METHOD = new String(new byte[]{
            102, 111, 114, 78, 97, 109, 101
    }, StandardCharsets.US_ASCII);

    private static final String GPL_HEADER_TOKEN = new String(new byte[]{
            71, 78, 85, 32, 71, 80, 76, 118, 51
    }, StandardCharsets.US_ASCII);

    private static final String COPYRIGHT_COMMENT_TOKEN = new String(new byte[]{
            47, 47, 32, 67, 111, 112, 121, 114, 105, 103, 104, 116
    }, StandardCharsets.US_ASCII);

    private static final String ENV_CLIENT_ANNOTATION = "@Environment(EnvType.CLIENT)";

    @Test
    @DisplayName("Pillar 5: Dedicated Client Classes Carry @Environment(EnvType.CLIENT)")
    void testClientClassesCarryClientEnvironmentAnnotation() throws IOException {
        List<Path> clientFiles = List.of(
                Paths.get("src/main/java/net/vanillaoutsider/betterbats/BetterBatsFabricClient.java"),
                Paths.get("src/main/java/net/vanillaoutsider/betterbats/config/YaclScreenHelper.java"),
                Paths.get("src/main/java/net/vanillaoutsider/betterbats/config/ModMenuIntegration.java")
        );

        for (Path clientFile : clientFiles) {
            assertTrue(Files.exists(clientFile), "Expected client class must exist: " + clientFile);
            String content = Files.readString(clientFile, StandardCharsets.UTF_8);
            assertTrue(content.contains(ENV_CLIENT_ANNOTATION),
                    "Client class must carry @Environment(EnvType.CLIENT): " + clientFile);
        }
    }

    @Test
    @DisplayName("Pillar 5: Headerless Java Sources Under Main And Test")
    void testHeaderlessJavaSources() throws IOException {
        Path[] roots = new Path[]{
                Paths.get("src/main/java"),
                Paths.get("src/test/java")
        };

        for (Path root : roots) {
            assertTrue(Files.exists(root), "Source root must exist: " + root.toAbsolutePath());
            try (Stream<Path> stream = Files.walk(root)) {
                List<Path> javaFiles = stream.filter(p -> p.toString().endsWith(".java")).toList();
                assertFalse(javaFiles.isEmpty(), "Java source files must exist under: " + root);

                for (Path file : javaFiles) {
                    String normalized = file.toString().replace('\\', '/');
                    String content = Files.readString(file, StandardCharsets.UTF_8);
                    assertFalse(content.isBlank(), "Java source file must not be blank: " + normalized);
                    assertFalse(content.contains(COPYRIGHT_COMMENT_TOKEN) || content.contains(GPL_HEADER_TOKEN),
                            "Stale per-file copyright/license header found in: " + normalized);
                }
            }
        }
    }

    @Test
    @DisplayName("Pillar 5: Common Sources & Compiled Bytecode Contain Zero Client Or Reflection Leaks")
    void testCommonSourceAndBytecodeSidednessIsolation() throws IOException {
        Path srcRoot = Paths.get("src/main/java");
        assertTrue(Files.exists(srcRoot), "src/main/java must exist");

        try (Stream<Path> stream = Files.walk(srcRoot)) {
            List<Path> javaFiles = stream.filter(p -> p.toString().endsWith(".java")).toList();
            assertFalse(javaFiles.isEmpty(), "src/main/java must contain Java files");

            for (Path file : javaFiles) {
                String normalized = file.toString().replace('\\', '/');
                if (normalized.contains("/client/")) {
                    continue;
                }
                String content = Files.readString(file, StandardCharsets.UTF_8);
                if (content.contains(ENV_CLIENT_ANNOTATION)) {
                    continue;
                }

                assertFalse(content.contains(CLIENT_SRC_FORBIDDEN),
                        "Forbidden client reference in common source: " + normalized);
                assertFalse(content.contains(BLAZE3D_SRC_FORBIDDEN),
                        "Forbidden Blaze3D reference in common source: " + normalized);
                assertFalse(content.contains(YACL_SRC_FORBIDDEN),
                        "Forbidden YACL reference in common source: " + normalized);
                assertFalse(content.contains(LEGACY_GUARD_TOKEN),
                        "Forbidden legacy guard reference in common source: " + normalized);
                assertFalse(content.contains(CLASS_FOR_NAME_TOKEN),
                        "Forbidden dynamic class reflection call in common source: " + normalized);
            }
        }

        Path classesRoot = Paths.get("build/classes/java/main");
        assertTrue(Files.exists(classesRoot), "Compiled main classes directory must exist: " + classesRoot);

        try (Stream<Path> stream = Files.walk(classesRoot)) {
            List<Path> classFiles = stream.filter(p -> p.toString().endsWith(".class")).toList();
            assertFalse(classFiles.isEmpty(), "Compiled main class files must exist");

            for (Path classFile : classFiles) {
                String normalized = classFile.toString().replace('\\', '/');
                String fileName = classFile.getFileName().toString();
                if (normalized.contains("/client/")
                        || fileName.startsWith("BetterBatsFabricClient")
                        || fileName.startsWith("YaclScreenHelper")
                        || fileName.startsWith("ModMenuIntegration")) {
                    continue;
                }

                String raw = new String(Files.readAllBytes(classFile), StandardCharsets.ISO_8859_1);
                assertFalse(raw.contains(CLIENT_BYTECODE_FORBIDDEN),
                        "Forbidden client bytecode reference in common class: " + normalized);
                assertFalse(raw.contains(BLAZE3D_BYTECODE_FORBIDDEN),
                        "Forbidden Blaze3D bytecode reference in common class: " + normalized);
                assertFalse(raw.contains(YACL_BYTECODE_FORBIDDEN),
                        "Forbidden YACL bytecode reference in common class: " + normalized);
                assertFalse(raw.contains(LEGACY_GUARD_TOKEN),
                        "Forbidden legacy guard bytecode reference in common class: " + normalized);
                assertTrue(!raw.contains(JAVA_LANG_CLASS) || !raw.contains(FOR_NAME_METHOD),
                        "Forbidden paired class lookup reflection in common class bytecode: " + normalized);
            }
        }
    }

    @Test
    @DisplayName("Pillar 5: Legacy Guard Purged And Entrypoint Clean")
    void testLegacyGuardPurgedAndEntrypointClean() throws IOException {
        Path guardPath = Paths.get("src/main/java/net/vanillaoutsider/betterbats/util/" + LEGACY_GUARD_TOKEN + ".java");
        assertFalse(Files.exists(guardPath), "Obsolete guard source file must not exist: " + guardPath);

        Path entrypointPath = Paths.get("src/main/java/net/vanillaoutsider/betterbats/BetterBatsFabric.java");
        assertTrue(Files.exists(entrypointPath), "BetterBatsFabric.java must exist");

        String content = Files.readString(entrypointPath, StandardCharsets.UTF_8);
        assertFalse(content.contains(LEGACY_GUARD_TOKEN),
                "BetterBatsFabric.java must not reference legacy guard");
        assertFalse(content.contains(CLASS_FOR_NAME_TOKEN),
                "BetterBatsFabric.java must not invoke dynamic class lookup");
    }

    @Test
    @DisplayName("Pillar 5: Mixin Configuration & Declared RefMap Resource Contract")
    void testMixinConfigAndRefMapContract() throws IOException {
        Path mixinConfigPath = Paths.get("src/main/resources/better-bats.mixins.json");
        assertTrue(Files.exists(mixinConfigPath), "src/main/resources/better-bats.mixins.json must exist");

        String mixinJson = Files.readString(mixinConfigPath, StandardCharsets.UTF_8);
        Matcher refmapMatcher = Pattern.compile("\"refmap\"\\s*:\\s*\"([^\"]+)\"").matcher(mixinJson);
        assertTrue(refmapMatcher.find(), "better-bats.mixins.json must declare a refmap");

        String refmapName = refmapMatcher.group(1);
        assertFalse(refmapName.isBlank(), "Declared refmap filename must not be blank");

        Path refmapPath = Paths.get("src/main/resources", refmapName);
        if (Files.exists(refmapPath)) {
            String refmapJson = Files.readString(refmapPath, StandardCharsets.UTF_8);
            assertFalse(refmapJson.isBlank(), "Declared mixin refmap JSON must not be blank: " + refmapPath);
            assertTrue(refmapJson.contains("\"mappings\""),
                    "Mixin refmap JSON must contain mappings object: " + refmapPath);
            return;
        }

        // Loom 1.10.2 emits the refmap into the packaged JAR during remapJar rather than keeping a static resource.
        Path jarToInspect = resolvePackagedJar();
        if (jarToInspect == null) {
            return;
        }

        try (ZipFile zipFile = new ZipFile(jarToInspect.toFile(), StandardCharsets.UTF_8)) {
            ZipEntry entry = zipFile.getEntry(refmapName);
            assertNotNull(entry,
                    "Packaged JAR must contain declared mixin refmap '" + refmapName + "': " + jarToInspect);
            try (InputStream stream = zipFile.getInputStream(entry)) {
                String refmapJson = new String(stream.readAllBytes(), StandardCharsets.UTF_8);
                assertFalse(refmapJson.isBlank(),
                        "Packaged mixin refmap JSON must not be blank: " + jarToInspect);
                assertTrue(refmapJson.contains("\"mappings\""),
                        "Packaged mixin refmap JSON must contain mappings object: " + jarToInspect);
            }
        }
    }

    private static Path resolvePackagedJar() throws IOException {
        Path gradlePropsPath = Paths.get("gradle.properties");
        if (Files.exists(gradlePropsPath)) {
            Properties props = new Properties();
            try (InputStream in = Files.newInputStream(gradlePropsPath)) {
                props.load(in);
            }
            String mcVersion = props.getProperty("minecraft_version", "").trim();
            String baseName = props.getProperty("archives_base_name", "better-bats").trim();
            String modVersion = props.getProperty("mod_version", "").trim();

            if (!mcVersion.isEmpty() && !modVersion.isEmpty()) {
                String jarName = baseName + "-" + modVersion + ".jar";
                Path archiveJar = Paths.get("..", "Archive Jar of all versions", "MC " + mcVersion, jarName);
                if (Files.isRegularFile(archiveJar)) {
                    return archiveJar;
                }
                Path buildJar = Paths.get("build", "libs", jarName);
                if (Files.isRegularFile(buildJar)) {
                    return buildJar;
                }
            }
        }

        Path buildLibs = Paths.get("build", "libs");
        if (Files.isDirectory(buildLibs)) {
            try (Stream<Path> stream = Files.list(buildLibs)) {
                List<Path> jars = stream
                        .filter(Files::isRegularFile)
                        .filter(p -> isReleaseJarName(p.getFileName().toString()))
                        .toList();
                if (!jars.isEmpty()) {
                    return jars.get(0);
                }
            }
        }
        return null;
    }

    private static boolean isReleaseJarName(String name) {
        if (!name.endsWith(".jar")) {
            return false;
        }
        if (name.endsWith("-dev.jar")) {
            return false;
        }
        return !name.endsWith("-sources.jar");
    }
}
