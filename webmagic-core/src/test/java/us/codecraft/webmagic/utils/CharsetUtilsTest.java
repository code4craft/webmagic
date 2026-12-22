package us.codecraft.webmagic.utils;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;

import java.io.IOException;
import java.nio.charset.StandardCharsets;

import org.junit.jupiter.api.Test;

class CharsetUtilsTest {

    @Test
    void testDetectCharset() throws IOException {
        assertNull(CharsetUtils.detectCharset(null, new byte[0]));
    }

    @Test
    void testDetectCharsetFromInvalidMetaCharsetList() throws IOException {
        byte[] html = "<html><head><meta http-equiv=\"Content-Type\" content=\"text/html; charset=gb2312 gbk utf-8 UTF-8 Big5\"></head></html>".getBytes(StandardCharsets.UTF_8);
        assertEquals("gb2312", CharsetUtils.detectCharset("text/html", html));
    }

    @Test
    void testDetectCharsetFromQuotedMetaCharset() throws IOException {
        byte[] html = "<html><head><meta http-equiv=\"Content-Type\" content=\"text/html; charset=\'UTF-8\'\"></head></html>".getBytes(StandardCharsets.UTF_8);
        assertEquals("UTF-8", CharsetUtils.detectCharset("text/html", html));
    }
}
