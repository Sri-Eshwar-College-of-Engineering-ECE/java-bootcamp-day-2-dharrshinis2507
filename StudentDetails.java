public class StudentDetails
{
    String name = "Raj";     
    int rollNo = 101;        

    void display()
    {
        String college = "ABC Engineering College";

        System.out.println("Name: " + name);
        System.out.println("Roll No: " + rollNo);
        System.out.println("College: " + college);
    }

    public static void main(String[] args)
    {
        StudentDetails student = new StudentDetails();

        student.display();
    }
}
