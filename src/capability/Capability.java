package capability;

import model.Resource;
import model.User;

public class Capability<T> {
    private final User user;
    private final Resource resource;

    public Capability(User user, Resource resource) {
        this.user = user;
        this.resource = resource;
    }

    public User getUser() {
        return user;
    }

    public Resource getResource() {
        return resource;
    }
}