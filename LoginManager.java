package carWash;
import java.util.ArrayList;

public class LoginManager{
   
    private ArrayList<User> users;

    public LoginManager(ArrayList<User> users)
    {
        this.users = users;
    }

    public User login(String username, String password)
    {
        for (User user : users)
        {
            if(user.getUsername().equals(username) && user.getPassword().equals(password))
            {
                return user;
            }
        }
        return null;
    }
public void checkLogin(String username, String password)
{
    User loggedInUser = login(username, password);

    if (loggedInUser instanceof Admin)
    {
        System.out.println("Admin dashboard");
    }
    else if (loggedInUser instanceof Employee )
    {
        System.out.println("Employee dashboard");
    }
}
}