package Polymorphism;
class Animal{
    String name;
    String sound;
    void makeSound(){
        System.out.println("This is Aniaml Class");
    }
    void makeSound(String name, String sound){
        String result = String.format("Name = %s and Sound=%s", name , sound);
        System.out.println(result);

    }
    
    void display(){
        String result = String.format("Name = %s and Sound=%s", name , sound);
        System.out.println(result);
    }
}
class Cat extends Animal{
     int legs;
     Cat(String name , String sound,int legs){
        super.name = name;
        super.sound = sound;
        this.legs = legs;
     }
     @Override
         void makeSound(){
        System.out.println("This is Aniaml Class");
    }

}

public class MainPoly {
    public static void main(String[] args) {
        Animal n1 = new Animal();
        n1.makeSound();
    }
    
}
