package DAO;

import java.util.ArrayList;
import java.util.List;

public class UserDAO {
    private List<UserModel> models = new ArrayList<>();
    private long nextId = 1L;


    public UserModel save(UserModel model) {
        model.setId(nextId++);
        models.add(model);

        return model;
    }

    public UserModel update(UserModel model) {

        var toUpdate = findById(model.getId());
        models.remove(toUpdate);
        models.add(model);
        return model;
    }

    public UserModel delete(long id) {
        var toDelete = findById(id);
        models.remove(toDelete);
        return toDelete;
    }

    public List<UserModel> findAll() {
        return models;
        }

    public UserModel findById(final long id) {
        var message = "User not found";
        return models.stream().filter(user -> user.getId() == id)
                .findFirst()
                .orElseThrow(() -> new RuntimeException(message));
    }






}
