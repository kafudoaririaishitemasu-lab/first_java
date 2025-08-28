import java.lang.System;
public class College {

    private String studentname;
   private int stdntadmisionnumb;
    private String stdntsubject;
    private String stdntaddress;

    public void setStdntsubject(String stdntsubject) {
        this.stdntsubject = stdntsubject;
    }

    public String getStdntsubject() {
        return stdntsubject;
    }

    public void setStudentname(String studentname) {
        this.studentname = studentname;
    }

    public String getStudentname() {
        return studentname;
    }
    public void setStdntadmisionnumb(int n)
    {
        this.stdntadmisionnumb = n;
    }
    public int getStdntadmisionnumb()
    {
        return this.stdntadmisionnumb;
    }
    public void setStdntaddress(String add)
    {
        this.stdntaddress = add;
    }
    public String getStdntaddress()
    {
        return this.stdntaddress;
    }
    public void display()
    {
        System.out.println("Name : "+this.studentname);
        System.out.println("Admission no : "+this.stdntadmisionnumb);
        System.out.println("Subject : "+this.stdntsubject);
        System.out.println("Address : "+this.stdntaddress);
    }
}
