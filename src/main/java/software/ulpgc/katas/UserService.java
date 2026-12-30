package software.ulpgc.katas;

import java.io.IOException;
import java.util.Optional;

public interface UserService {
    Optional<User> find(int id) throws IOException, InterruptedException;
}
