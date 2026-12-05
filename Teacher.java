public class Teacher{

    private String fName, lName;
    private int ID, KRA;

    public String getFNAme(){return fName;}
    public String getLName(){return lName;}
    public int getID(){return ID;}
    public int getKRA(){return KRA;}

    public void setFName(String fName){
        this.fName = fName;
    }
    public void setLName(String lName){
        this.lName = lName;
    }
    public void setID(int ID){
        this.ID = ID;
    }
    public void setKRA(int KRA){
        this.KRA = KRA;
    }

    public void moveForward(){}
    public void moveBackward(){}
    public void moveLeft(){}
    public void moveRight(){}
    public void eat(){}

    public static void main(String[] args){

        Teacher teacher1 = new Teacher();
        teacher1.fName = "Max";
        teacher1.lName = "Verstaphen";
        teacher1.ID = 1234;
        teacher1.KRA = 6767;


        System.out.print("Teacher name is: ");
        System.out.println(teacher1.getFNAme());
        System.out.println(teacher1.getLName());
        System.out.println(teacher1.getID());
        System.out.println(teacher1.getKRA());

    }

}