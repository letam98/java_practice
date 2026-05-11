package inheritance.single;
//single inhertiance
public class Animal {

    void eat()
    {
        System.out.println("eating animal");
    }
}
class Dog extends Animal{
    void barking()
    {
        System.out.println("dog barking");
    }

    @Override
    void eat() {
        super.eat();
        System.out.println("dog is eating");
    }
}

class Main{

    public static void main(String[] args) {
        Dog d=new Dog();
        d.eat();
        d.barking();

    }
}