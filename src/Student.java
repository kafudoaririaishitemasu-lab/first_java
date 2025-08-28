import java.util.Scanner;
public class Student {
    public static void main(String[] args) {
        Main obj = new Main();
        College stdnt = new College();
        Scanner sc = new Scanner(System.in);
        int num = sc.nextInt();
        obj.setNumb(num);
        obj.print();
        String editdetail = sc.nextLine();
        System.out.println("If you want to edit your Address type yes\nelse something did you want to edit" +
                " tell the college comunity");
        String edit = sc.nextLine();
        obj.setEdit(edit);
        System.out.println("Enter your new addresss");
        String add = sc.nextLine();
        obj.setAddress(add);
        obj.print();
    }
}
