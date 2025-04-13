package CERTIFCATE.Serialization.simpleclass;

import CERTIFCATE.Serialization.SerializationUtils;

import java.io.Serializable;

class Mother implements Serializable {
    private final transient String name;
    private final int age;
    public static transient String maritalStatus = "M";
    private Person child;

    {
        //default child
        this.child = new Person("John",2);
    }

    static{
        maritalStatus = "S";
    }

    Mother(String name, int age, Person child) {
        this.name = name;
        this.age = age;
        this.child = child;
    }

    @Override
    public String toString() {
        return "Mother{" +
                "name='" + name + '\'' +
                ", age=" + age +
                ", child=" + child +
                ", maritalStatus=" + maritalStatus +
                '}';
    }
}

public class Person implements Serializable {
    private static final long serialVersionUID = 1L;

    private String name;
    private int age;
    private  Toy toy; //TODO If not transient it would fail serialization of Person/Mother with java.io.NotSerializableException

    {
        this.toy=new Toy("Dino");
    }

    public Person(String name, int age) {
        this.name = name;
        this.age = age;
    }

    @Override
    public String toString() {
        return "Person{" +
                "name='" + name + '\'' +
                ", age=" + age +
                ", toy=" + toy +
                '}';
    }
}

class Toy{
    private String name;

    Toy(String name){
        this.name = name;
    }
}

class Main {
    public static void main(String[] args) {
        String path = "deserialized.ser";
        Person p = new Person("Alice", 30);
        Mother m = new Mother("Mom",34, p);
        SerializationUtils.serialize(m, path);
        Mother.maritalStatus = "D";
        Mother restored = SerializationUtils.deserialize(path);
        System.out.println("Deserialized: " + restored);
    }
}


