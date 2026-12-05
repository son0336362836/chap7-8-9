package murach.util;

import jakarta.servlet.http.Cookie;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;

class CookieUtilTest {

    @Test
    void getCookieValueReturnsMatchingValueOrEmpty() {
        Cookie[] cookies = {
                new Cookie("userEmail", "jsmith@gmail.com"),
                new Cookie("firstNameCookie", "John")
        };

        assertEquals("jsmith@gmail.com", CookieUtil.getCookieValue(cookies, "userEmail"));
        assertEquals("John", CookieUtil.getCookieValue(cookies, "firstNameCookie"));
        assertEquals("", CookieUtil.getCookieValue(cookies, "missing"));
        assertEquals("", CookieUtil.getCookieValue(null, "userEmail"));
    }

    @Test
    void encodeAndDecodeCookieValueHandlesRfc6265AndUtf8() {
        assertEquals("jsmith@gmail.com", CookieUtil.encodeCookieValue("jsmith@gmail.com"));
        assertEquals("john+music@gmail.com", CookieUtil.decodeCookieValue(CookieUtil.encodeCookieValue("john+music@gmail.com")));

        String encodedName = CookieUtil.encodeCookieValue("Nguyễn Minh Sơn");
        assertFalse(encodedName.contains(" "));
        assertFalse(encodedName.contains(";"));
        assertEquals("Nguyễn Minh Sơn", CookieUtil.decodeCookieValue(encodedName));

        Cookie[] cookies = {new Cookie("firstNameCookie", encodedName)};
        assertEquals("Nguyễn Minh Sơn", CookieUtil.getCookieValue(cookies, "firstNameCookie"));
    }
}
