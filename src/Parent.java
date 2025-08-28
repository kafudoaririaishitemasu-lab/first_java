import java.util.Scanner;
public class Parent {
    private int userId;
    private String userName;
    private long userMobNumber;
    void setUserName(String userName)
    {
        this.userName = userName;
    }

    public String getUserName() {
        return userName;
    }

    void setUserId(int userId)
    {
        this.userId = userId;
    }
    public int getUserId() {
        return userId;
    }

    void setUserMobNumber(long userMobNumber)
    {
        this.userMobNumber = userMobNumber;
    }

    public long getUserMobNumber() {
        return userMobNumber;
    }
    void display()
    {
        System.out.println(this.userName);
        System.out.println(this.userId);
        System.out.println(this.userMobNumber);

    }
}
