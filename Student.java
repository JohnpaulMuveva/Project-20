public class Student {
    private String studentId;
    private String name;
    private int yearOfStudy;
    private int borrowedCount;
    
    public Student (String studentId, String name, int yearOfStudy){
        this.studentId = studentId;
        this.name = name;
        this.yearOfStudy = yearOfStudy;
        this.borrowedCount = 0;
    }
    public String getStudentId(){
        return studentId;
    }
    public String getName(){
        return name;
    }
    public int getBorrowedCount(){
        return borrowedCount();
    }
    public void borrowBook(){
        borrowedCount++;
    }
    public void displayStudent(){
        System.out.println("Student ID:" + studentId);
        System.out.println("Name" + name);
        System.out.println("Year of Study" + yearOfStudy);
        System.out.println("Books Borrowed" + borrowedCount);
        System.out.println("-------------------");
    }

}
