import java.util.Scanner;
public class Main {
    static {
        System.out.println("      FALTU college");
        System.out.println("Enter your addmision number for see your details");
    }
     int numb;
    public void setNumb(int n)
    {
        numb = n;
    }
    public int getNumb()
    {
        return numb;
    }

    String edit;
    public void setEdit(String ye)
    {
        this.edit = ye;
    }
    public String setEdit()
    {
        return this.setEdit();
    }
    College kriti = new College();
    College priya = new College();
    College vishu = new College();
    College Ayush = new College();
    College ujjawal = new College();
    College manjit = new College();

    void print()
    {
        switch (this.getNumb())
        {
            case 1:

                kriti.setStudentname("kriti kumari");
                kriti.setStdntadmisionnumb(01);
                kriti.setStdntsubject("BCA");
                kriti.setStdntaddress("Ram krishna nagar\npatna Bihar");
                kriti.display();
                break;
            case 2:

                priya.setStudentname("Priya kumari");
                priya.setStdntadmisionnumb(02);
                priya.setStdntsubject("BCA");
                priya.setStdntaddress("Kankarbagh near T29\npatna Bihar");
                priya.display();
                break;
            case 3:

                vishu.setStudentname("Vishnu Priya kumari");
                vishu.setStdntadmisionnumb(03);
                vishu.setStdntsubject("BCA");
                vishu.setStdntaddress("Postal park\npatna Bihar");
                vishu.display();
                break;
            case 4:

                Ayush.setStudentname("Ayush kumar");
                Ayush.setStdntadmisionnumb(04);
                Ayush.setStdntsubject("inter(Science)");
                Ayush.setStdntaddress("Parsa bazzar\npatna Bihar");
                Ayush.display();
                break;
            case 5:

                ujjawal.setStudentname("Ujjawal kumar");
                ujjawal.setStdntadmisionnumb(05);
                ujjawal.setStdntsubject("inter(Science)");
                ujjawal.setStdntaddress("PMCH gandhi maidan\npatna Bihar");
                ujjawal.display();
                break;
            case 6:

                manjit.setStudentname("Manjit kumar");
                manjit.setStdntadmisionnumb(06);
                manjit.setStdntsubject("BCA 2nd year");
                manjit.setStdntaddress("Postal park bigrahpur\npatna Bihar");
                manjit.display();
                break;
            default:
                System.out.println("Addmission number is invailid");
        }
    }
    String address;
    public void setAddress(String add)
    {
        this.address = add;
    }
    public String getAddress()
    {
        return this.address;
    }
    void editdetail(String y)
    {
        Scanner sc = new Scanner(System.in);
        switch (this.setEdit())
        {
            case "YES": case "Yes": case "yes":
            if(this.getNumb() == 1)
            {
                kriti.setStdntaddress(this.address);

            }
            else if(this.getNumb() == 2)
            {
                priya.setStdntaddress(this.address);
            }
            else if(this.getNumb() == 3)
            {
                vishu.setStdntaddress(this.address);
            }
            else if(this.getNumb() == 4)
            {
                Ayush.setStdntaddress(this.address);
            }
            else if(this.getNumb() == 5)
            {
                ujjawal.setStdntaddress(this.address);
            }
            else if(this.getNumb() == 6)
            {
                manjit.setStdntaddress(this.address);
            }
            else
            {
                System.out.println("Enter valid input\n");
            }
            break;
            default:
                System.out.println("thank you for checking");
        }
    }
}