package edu.campus.booking;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.io.IOException;
import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Stream;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

class SourceEncodingTests {

    private static final byte[] UTF_8_BOM = {(byte) 0xEF, (byte) 0xBB, (byte) 0xBF};

    @Test
    void everyFileUnderSrcHasNoUtf8Bom() throws IOException {
        assertTrue(filesWithUtf8Bom(Path.of("src")).isEmpty());
    }

    @Test
    void detectorFlagsTemporaryFileStartingWithUtf8Bom(@TempDir Path tempDir) throws IOException {
        Path file = tempDir.resolve("with-bom.txt");
        Files.write(file, new byte[] {(byte) 0xEF, (byte) 0xBB, (byte) 0xBF, 'x'});

        assertTrue(filesWithUtf8Bom(tempDir).contains(file));
    }

    private static List<Path> filesWithUtf8Bom(Path root) throws IOException {
        List<Path> files = new ArrayList<>();
        try (Stream<Path> paths = Files.walk(root)) {
            for (Path path : paths.filter(Files::isRegularFile).toList()) {
                if (startsWithUtf8Bom(path)) {
                    files.add(path);
                }
            }
        }
        return files;
    }

    private static boolean startsWithUtf8Bom(Path file) throws IOException {
        try (InputStream input = Files.newInputStream(file)) {
            return Arrays.equals(input.readNBytes(UTF_8_BOM.length), UTF_8_BOM);
        }
    }
}
