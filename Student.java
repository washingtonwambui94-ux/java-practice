
public class Student{
        private String name;
        private int id;
        private String grade;
        private int feesPaid;
        private int feesTotal;
    
    public Student(int id, String name, String grade){
        this.id=id;
        this.name=name;
        this.grade=grade;
        this.feesPaid=0;
        this.feesTotal=28_000;
    }
    //Getters- reads the private data from outside this class
    public int getId(){
        return id;
    }
    public String getName(){
        return name;
    }
    public String getGrade(){
        return grade;
    }
    public int getFeesPaid(){
        return feesPaid;
    }
    public int getFeesTotal(){
        return feesTotal;
    }
    //Setters- Methods to CHANGE the private data
    public void setGrade(String grade){
        this.grade = grade;
    }
    public void updateFeesPaid(int fees){
        this.feesPaid+=fees;
    }
    public String toString(){
        return "ID: " + id + "NAME: " + name + "GRADE: " + grade + "FEESPAID: $" + feesPaid;
    }
}