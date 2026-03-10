
public class Student {
    public int studentId;
    public String firstName;
    public String lastName;
    public String status; //  ENROLLED, UNDER-REVIEW, and REJECTED


    public Student(int studentId, String firstName, String lastName, String status) {
        this.studentId = studentId;
        this.firstName = firstName;
        this.lastName = lastName;
        this.status = status;
    }

    @Override
    public String toString() {
        String str = "ID:'" + this.studentId + "'";
        str += "\tNAME: '" + this.lastName + ", ";
        str += this.firstName + "'";
        str += "\tSTATUS: '" + this.status + "'";
        return str;
    }
}