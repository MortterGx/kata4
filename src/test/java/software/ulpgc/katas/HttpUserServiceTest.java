package software.ulpgc.katas;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

import java.net.URI;
import java.io.IOException;

class HttpUserServiceTest {
    @Test void queriesLocalService() throws Exception {
        var server = DemoServer.start(0);
        try {
            var service = new HttpUserService(URI.create("http://127.0.0.1:" + server.getAddress().getPort()));
            assertEquals(1, service.find(1).orElseThrow().id());
            assertTrue(service.find(99).isEmpty());
        } finally { server.stop(0); }
    }
    @Test void rejectsInvalidJsonAndUrl() {
        assertThrows(IOException.class, () -> new UserMapper().parse("{"));
        assertThrows(IllegalArgumentException.class, () -> new HttpUserService(URI.create("file:/tmp")));
    }
}
