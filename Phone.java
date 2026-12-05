public class Phone {
    
    private String phoneOwner, phoneType;
    private int phoneIEMEI, ownerId;

    public String getPhoneOwner(){return phoneOwner;}
    public String getPhoneType(){return phoneType;}
    public int getPhoneIEMEI(){return phoneIEMEI;}
    public int getOwnerId(){return ownerId;}

    public void setPhoneOwner(String phoneOwner){
        this.phoneOwner = phoneOwner;
    }
    public void setPhoneType(String phoneType){
        this.phoneType = phoneType;
    }
    public void setIEMEI(int phoneIEMEI){
        this.phoneIEMEI = phoneIEMEI;
    }
    public void setId(int ownerId){
        this.ownerId = ownerId;
    }

    public void collect(){}
    public void fix(){}
    public void store(){}
    public void issue(){}

    public static void main(String [] args){

        Phone phone1 = new Phone();
        phone1.phoneOwner = "Sally";
        phone1.phoneType = "Samsung";
        phone1.phoneIEMEI = 27272;
        phone1.ownerId = 123123;

        System.out.print("Phone type: ");
        System.out.println(phone1.getPhoneType());
        System.out.println(phone1.getPhoneOwner());
        System.out.println(phone1.getPhoneIEMEI());
        System.out.println(phone1.getOwnerId());

    }

}
