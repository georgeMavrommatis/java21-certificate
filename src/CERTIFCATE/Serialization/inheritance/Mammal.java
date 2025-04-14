package CERTIFCATE.Serialization.inheritance;

import CERTIFCATE.Serialization.SerializationUtils;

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
}

class TestCase{
    public String name;

    TestCase(){//TODO will be called upon deserialization, not necessary to exist.
        this.name = "testCase1";
    }

    TestCase(String name){
        this.name = name;
    }

    @Override
    public String toString() {
        return "TestCase{" +
                "name='" + name + '\'' +
                '}';
    }
}

class Room extends TestCase{
    public Integer roomNumber;

    Room() {//TODO will be called upon deserialization, not necessary to exist.
        this.roomNumber = 42;//TODO this will be called upon deserialization, as it is not serializable but child object is.
        this.name = "testcase2";
    }

    Room(int roomNumber) {
        this.roomNumber = roomNumber;
        this.name = "testcase3";
    }

    @Override
    public String toString() {
        return super.toString() + " Room{" +
                "roomNumber=" + roomNumber +
                '}';
    }
}

class Cage extends Room implements Serializable{

    public String cellNumber;

    public Cage() {
        super(1);
        this.cellNumber = "Cell#2";
    }

    public Cage(String cellNumber) {
        super(1);
        this.cellNumber = cellNumber;
    }

    @Override
    public String toString() {
        return super.toString() + " Cage{" +
                "cellNumber='" + cellNumber + '\'' +
                '}';
    }
}

class Main {
    public static void main(String[] args) {
        parentSerializableChildNot();
        parentNotSerializableChildYes();
        parentSerializableChildNot2();
    }

    private static void parentNotSerializableChildYes() {
        System.out.println("\nparentNotSerializableChildYes");
        String path = "deserialized.ser";
        Cage c = new Cage("cell#4");
        SerializationUtils.serialize(c, path);
        Room restored = SerializationUtils.deserialize(path);
        System.out.println("Deserialized: " + restored);
    }

    private static void parentSerializableChildNot() {
        System.out.println("\nparentSerializableChildNot");
        String path = "deserialized.ser";
        Chimpanzee c = new Chimpanzee("Alice", 30, 'X');
        SerializationUtils.serialize(c, path);
        Mammal restored = SerializationUtils.deserialize(path);
        System.out.println("Deserialized: " + restored);
    }

    private static void parentSerializableChildNot2() {
        System.out.println("\nparentSerializableChildNot2");
        String path = "deserialized.ser";
        Mammal c = new Chimpanzee("Alice", 30, 'X');
        SerializationUtils.serialize(c, path);
        Chimpanzee restored = SerializationUtils.deserialize(path);
        System.out.println("Deserialized: " + restored);
    }
}
