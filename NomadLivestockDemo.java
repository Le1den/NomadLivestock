import java.util.ArrayList;

// 1. Abstract Class: Livestock (Maliin eronkhii class)
abstract class Livestock {
    protected String name;
    protected int age;

    public Livestock(String name, int age) {
        this.name = name;
        this.age = age;
    }

    // Abstract method: Mal bur ooroor duugarna
    abstract String makeSound();

    // Base method: Eronkhii uildel
    void graze() {
        System.out.println(name + " belchij baina.");
    }

    // Overloading: Idshnii turliig zaakh
    void graze(String food) {
        System.out.println(name + " " + food + " idej baina.");
    }
}

// 2. Interface: Workable (Ajil hiih chadvar)
interface Workable {
    String performTask();
}

// 3. Inheritance: Udamshil
class Horse extends Livestock implements Workable {
    public Horse(String name, int age) { super(name, age); }

    @Override
    String makeSound() { return "Yantsgaana!"; }

    @Override
    public String performTask() { return "Unalgad kheregleegdene."; }
}

class Camel extends Livestock implements Workable {
    public Camel(String name, int age) { super(name, age); }

    @Override
    String makeSound() { return "Builna!"; }

    @Override
    public String performTask() { return "Teevert yavna."; }
}

class Sheep extends Livestock {
    public Sheep(String name, int age) { super(name, age); }

    @Override
    String makeSound() { return "Maa!"; }
}

// 4. Herd Class: Polimorfizm kharuulakh
class Herd {
    private ArrayList<Livestock> list = new ArrayList<>();

    public void addAnimal(Livestock animal) {
        list.add(animal);
    }

    public void startRoutine() {
        System.out.println("=== Khotoonii ajil ekhellee ===");
        for (Livestock animal : list) {
            System.out.print(animal.name + ": " + animal.makeSound());
            
            // Casting: Ajil hiideg eseekhiig shalgakh
            if (animal instanceof Workable) {
                Workable worker = (Workable) animal;
                System.out.print(" | Ajil: " + worker.performTask());
            }
            System.out.println();
        }
    }
}

// 5. Main Class
public class NomadLivestockDemo {
    public static void main(String[] args) {
        Herd myHerd = new Herd();
        
        myHerd.addAnimal(new Horse("Sharga", 4));
        myHerd.addAnimal(new Camel("Khuren", 6));
        myHerd.addAnimal(new Sheep("Khalzan", 2));

        myHerd.startRoutine();
    }
}
