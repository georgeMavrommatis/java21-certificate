package CERTIFCATE.Serialization.Hook.inheritance;

import CERTIFCATE.Serialization.SerializationUtils;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.Serializable;

public class Mammal implements Serializable {
    private int id;

    public Mammal() {
        this.id = 4;
    }

    public void setId(int id) {
        this.id = id;
    }

    @Override
    public String toString() {
        return "Mammal{" +
                "id=" + id +
                '}';
    }
}

class Chimpanzee extends Mammal {
    private static final long serialVersionUID = 2L;
    private transient String name;
    private transient int age = 10;
    private static char type = 'C';

    {
        this.age = 14;
    }

    public Chimpanzee() {
        this("Unknown", 12, 'Q');
    }

    public Chimpanzee(String name, int age, char type) {
        this.name = name;
        this.age = age;
        this.type = type;
        setId(9);
    }

    @Override
    public String toString() {

        return super.toString() + " Chimpanzee{" +
                "name='" + name + '\'' +
                ", age=" + age +
                '}';
    }

    //TODO JVM picks up this method signature as a hook for deserialization
    private void readObject(ObjectInputStream in)
            throws ClassNotFoundException, IOException {
        in.defaultReadObject();

        // custom logic
        this.age = 1000;
    }
}

class Parent{
    public String name;

    Parent() {}
    Parent(String name) {
        this.name = name;
    }

    private void readObject(ObjectInputStream in)
            throws ClassNotFoundException, IOException {
        in.defaultReadObject();

        // custom logic
        this.name = "readObject reflected by Parent";
    }

    @Override
    public String toString() {
        return "Parent{" +
                "name='" + name + '\'' +
                '}';
    }
}

class Child extends Parent implements Serializable{
    public int age;
    public Child(String name, int age) {
        super(name);
        this.age = age;
    }

    private void readObject(ObjectInputStream in)
            throws ClassNotFoundException, IOException {
        in.defaultReadObject();

        // custom logic
        this.name = "readObject reflected by Child";
    }

    @Override
    public String toString() {
        return super.toString() + " Child{" +
                "age=" + age +
                '}';
    }
}

class Main {
    public static void main(String[] args) {
        parentSerializableChildNotWithHook();
        ChildSerializableParentNotWithHook();
    }

    private static void ChildSerializableParentNotWithHook() {
        System.out.println("\nChildSerializableParentNotWithHook");
        String path = "deserialized.ser";
        Child c = new Child("Alice", 30);
        SerializationUtils.serialize(c, path);
        Child restored = SerializationUtils.deserialize(path);
        System.out.println("Deserialized: " + restored);
    }

    private static void parentSerializableChildNotWithHook() {
        System.out.println("\nparentSerializableChildNot");
        String path = "deserialized.ser";
        Chimpanzee c = new Chimpanzee("Alice", 30, 'X');
        SerializationUtils.serialize(c, path);
        Mammal restored = SerializationUtils.deserialize(path);
        System.out.println("Deserialized: " + restored);
    }
}
