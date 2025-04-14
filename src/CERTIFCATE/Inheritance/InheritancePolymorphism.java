package CERTIFCATE.Inheritance;



public class InheritancePolymorphism {
    static interface Animal{
        public default void play(){
            System.out.println("Animal play");
        }

        /*todo not needed to override*/
        String toString();
        /*todo not needed to override*/
        boolean equals(Object o);
    }

    static class Dog implements Animal{
        public void play(){
            System.out.println("Dog play");
        }
    }

    static class Cat implements Animal{
        public void play(){
            System.out.println("Cat play");
        }
    }

    static void play(Animal animal){
        animal.play();
    }
    public static void main(String[] args) {
        Animal a1 = new Dog();
        Dog a2 = new Dog();
        Animal a3 = new Cat();
        play(a1);
        play(a2);
        play(a3);
    }
}
