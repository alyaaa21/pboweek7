public class Dog extends Animal {
    private String breed;

    public Dog(){

    }
    
    public Dog(String name, int age, String breed){
        this.name = name;
        this.age = age;
        this.breed = breed;
    }

    String getBreed(){
        return breed;
    }

    void setBreed(String breed){
        this.breed = breed;
    }

    void makeSound(){
        System.out.println(name+" guk guk");
    }

    void info(){
        System.out.println(name+" adalah anjing");
    }

}

