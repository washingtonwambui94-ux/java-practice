 class Pet {
    private String name, petType, petOwner;
    private int petAge;

    public String getName(){return name; }
    public String getPetType(){return petType; }
    public String getPetOwner(){return petOwner; }
    public int getPetAge(){return petAge; }

    public void setName (String name){
        this.name = name;
    }
    public void setPetType (String petType){
        this.petType = petType;
    }
    public void setPetOwner(String petOwner){
        this.petOwner = petOwner; 
    }
    public void setPetAge(int petAge){
        this.petAge = petAge; 
    }

    public static void main(String[] args) {
        Pet pet1 = new Pet();
        pet1.name = "Max";
        pet1.petType = "German shepherd";
        pet1.petOwner = "Kimi";
        pet1.petAge = 3;

        Pet pet2 = new Pet();
        pet2.name = "Norris";
        pet2.petType = "Bulldog";
        pet2.petOwner = "Russel";
        pet2.petAge = 2;

        Pet pet3 = new Pet();
        pet3.name = "Piastri";
        pet3.petType = "Bosco";
        pet3.petOwner = "Toto";
        pet3.petAge = 1;

        System.out.print("Pet 1:");
        System.out.println("Pet name: " + pet1.getName());
        System.out.println("Pet type: " + pet1.getPetType());
        System.out.println("Pet Owner: " + pet1.getPetOwner());
        System.out.println("Pet age: " + pet1.getPetAge());
    }
}