package murach.data;

import java.nio.file.Path;
import java.util.ArrayList;

import murach.business.User;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

class UserIOTest {

    private static final String EMAIL_LIST_PATH =
            Path.of("src", "main", "webapp", "WEB-INF", "EmailList.txt").toString();

    @Test
    void getUsersLoadsDefaultSeedUsers() {
        ArrayList<User> users = UserIO.getUsers(EMAIL_LIST_PATH);

        assertTrue(users.size() >= 2);
        assertEquals("jsmith@gmail.com", users.get(0).getEmail());
        assertEquals("joelmurach@yahoo.com", users.get(1).getEmail());
    }

    @Test
    void addAndGetUserPersistAndReadBack(@TempDir Path tempDir) {
        String filepath = tempDir.resolve("EmailList.txt").toString();

        User user = new User("Son", "Nguyen", "son@example.com");
        assertTrue(UserIO.add(user, filepath));

        User loaded = UserIO.getUser("SON@EXAMPLE.COM", filepath);
        assertNotNull(loaded);
        assertEquals("son@example.com", loaded.getEmail());
        assertEquals("Son", loaded.getFirstName());
        assertEquals("Nguyen", loaded.getLastName());

        assertNull(UserIO.getUser("missing@example.com", filepath));
        assertEquals(1, UserIO.getUsers(filepath).size());
    }
}
