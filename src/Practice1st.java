import java.util.Scanner;
public class Practice1st {
    private String name;
    private long mobNo;
    private int id;

    public void setId(int id)
    {
        this.id = id;
    }
    public void setMobNo(long mob)
    {
        this.mobNo = mob;
        display();
    }
    public void setName(String name)
    {
        this.name = name;
    }
    private void display()
    {
        System.out.println(this.name);
        System.out.println(this.id);
        System.out.println(this.mobNo);
    }




}
