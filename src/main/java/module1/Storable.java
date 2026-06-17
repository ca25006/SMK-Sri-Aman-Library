package module1;

import java.util.List;

public interface Storable {
    void addUser(UserRecord user);
    List<UserRecord> executeQuery(String query, String filter);
}
