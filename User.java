package carWash;

public abstract class User {

    private int user_id;
    private String name;
    private String username;
    private String password;

    public User(int user_id, String name, String username, String password) {
        this.user_id = user_id;
        this.name = name;
        this.username = username;
        this.password = password;
    }

    public void setName(String name)
    {
        this.name = name;
    }

    public int getId() {
        return user_id;
    }

    public String getName() {
        return name;
    }

    public String getUsername() {
        return username;
    }

    public String getPassword() {
        return password;
    }

    public abstract String getRole();
}
