package carWash;

public class Admin extends User {

    public Admin(int user_id, String name, String username, String password) {
        super(user_id, name, username, password);
    }

    @Override
    public String getRole() {
        return "Admin";
    }
}
