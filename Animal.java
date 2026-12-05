public class Animal {
    public void move(){
        System.out.println("Animals Can Move");
    }
    public static void main(){
        Animal a=new Animal();
        Animal b=new Dog();
        a.move();
        b.move();
    }
}
class Dog extends Animal{
    public void move(){
        System.out.println("Dogs Can Run And Walk");
    }
}
