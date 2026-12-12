package carWash;

public class Employee extends User {

   public  Employee(int user_id, String name, String username, String password) {
        super(user_id, name, username, password);
    }

    @Override
    public String getRole() {
        return "Employee";
    }

}
