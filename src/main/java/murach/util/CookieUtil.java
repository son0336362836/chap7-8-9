package murach.util;

import java.io.ByteArrayOutputStream;
import java.nio.charset.StandardCharsets;

import jakarta.servlet.http.Cookie;

public class CookieUtil {

    public static String getCookieValue(Cookie[] cookies, String cookieName) {
        if (cookies == null || cookieName == null) {
            return "";
        }
        for (Cookie cookie : cookies) {
            if (cookieName.equals(cookie.getName())) {
                return decodeCookieValue(cookie.getValue());
            }
        }
        return "";
    }

    /**
     * Percent-encodes bytes that are disallowed in RFC 6265 cookie values
     * (whitespace, quotes, commas, semicolons, backslashes, control chars, non-ASCII)
     * while keeping normal ASCII cookie-octets readable (e.g. emails and names).
     */
    public static String encodeCookieValue(String value) {
        if (value == null) {
            return "";
        }
        byte[] bytes = value.getBytes(StandardCharsets.UTF_8);
        StringBuilder sb = new StringBuilder(bytes.length);
        for (byte raw : bytes) {
            int b = raw & 0xFF;
            if (isSafeCookieOctet(b) && b != '%') {
                sb.append((char) b);
            } else {
                sb.append('%');
                sb.append(Character.toUpperCase(Character.forDigit((b >> 4) & 0xF, 16)));
                sb.append(Character.toUpperCase(Character.forDigit(b & 0xF, 16)));
            }
        }
        return sb.toString();
    }

    public static String decodeCookieValue(String value) {
        if (value == null) {
            return "";
        }
        if (value.indexOf('%') < 0) {
            return value;
        }
        ByteArrayOutputStream out = new ByteArrayOutputStream(value.length());
        for (int i = 0; i < value.length(); i++) {
            char c = value.charAt(i);
            if (c == '%' && i + 2 < value.length()) {
                int hi = Character.digit(value.charAt(i + 1), 16);
                int lo = Character.digit(value.charAt(i + 2), 16);
                if (hi >= 0 && lo >= 0) {
                    out.write((hi << 4) | lo);
                    i += 2;
                    continue;
                }
            }
            byte[] utf8 = String.valueOf(c).getBytes(StandardCharsets.UTF_8);
            out.write(utf8, 0, utf8.length);
        }
        return out.toString(StandardCharsets.UTF_8);
    }

    private static boolean isSafeCookieOctet(int b) {
        return b == 0x21
                || (b >= 0x23 && b <= 0x2B)
                || (b >= 0x2D && b <= 0x3A)
                || (b >= 0x3C && b <= 0x5B)
                || (b >= 0x5D && b <= 0x7E);
    }
}
