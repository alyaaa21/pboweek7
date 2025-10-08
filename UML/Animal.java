public class Animal {
    String name;
    int age;

    public Animal(){

    }

    public Animal(String name, int age){
        this.name = name;
        this.age = age;
    }

    String getName(){
        return name;
    }

    void setName(String name){
        this.name = name;
    }

    int getAge(){
        return age;
    }

    void setAge(int age){
        this.age = age; 
    }

    void makeSound(){
        System.out.println(name+" membuat suara");
    }

    void info(){
        System.out.println(name+" adalah hewan");
    }
}
