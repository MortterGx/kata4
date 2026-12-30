package software.ulpgc.katas;

import com.google.gson.Gson;
import com.google.gson.JsonParseException;
import java.io.IOException;

public class UserMapper {
    public User parse(String json) throws IOException {
        try {
            User user = new Gson().fromJson(json, User.class);
            if (user == null || user.id() <= 0 || user.name() == null || user.name().isBlank()
                    || user.city() == null || user.city().isBlank())
                throw new IOException("Respuesta de usuario incompleta");
            return user;
        } catch (JsonParseException e) {
            throw new IOException("Respuesta JSON inválida", e);
        }
    }
}
