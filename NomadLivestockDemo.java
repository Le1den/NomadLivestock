import java.util.ArrayList;

// 1. Abstract Klass: Mal (Livestock)
// Bugdend baidag niitleg shinjuudiig end todorkhoilno [cite: 12, 17]
abstract class Livestock {
    protected String name; // Ner [cite: 18]
    protected int age;    // Nas [cite: 18]

    // Konstruktor: 'this' ashiglan utga onooh [cite: 19, 56]
    public Livestock(String name, int age) {
        this.name = name;
        this.age = age;
    }

    // Abstract arga: Mal bur ooroor duugarna [cite: 20, 59]
    abstract String makeSound();

    // Engiin arga: Belchikh [cite: 21, 60]
    void graze() {
        System.out.println(this.name + " talbaid belchine.");
    }

    // Argiin dahin todorkhoilolt (Overloading): Idshnii turliig zaakh [cite: 22, 63]
    void graze(String food) {
        System.out.println(this.name + " " + food + "-yg songon belchine.");
    }
}

// 2. Interface: Ajliin Uureg (WorkRole)
// Teever bolon unalgiin uurgiig todorkhoilno [cite: 13, 24]
interface WorkRole {
    String performTask(); // [cite: 25, 69]
}

// 3. Todorkhoi Klassuud (Inheritance) [cite: 26]

// Mori: Livestock-oos ovlon, WorkRole-yg kheregjүүлne [cite: 27, 72]
class Horse extends Livestock implements WorkRole {
    public Horse(String name, int age) {
        super(name, age); // 'super' ashiglan etseg klassiin konstruktoryg duudakh [cite: 31, 74]
    }

    @Override
    String makeSound() { return "Yantsgaana!"; } // [cite: 30, 78]

    @Override
    public String performTask() {
        return "Mori talbaid unalgad kheregleegdene."; // [cite: 29, 82]
    }
}

// Khoni: Zovkhon Livestock-oos ovlono [cite: 32, 86]
class Sheep extends Livestock {
    public Sheep(String name, int age) {
        super(name, age);
    }

    @Override
    String makeSound() { return "Maa!"; } // [cite: 34, 92]
}

// Temee: Goviin teevert kheregleegdene [cite: 35, 96]
class Camel extends Livestock implements WorkRole {
    public Camel(String name, int age) {
        super(name, age);
    }

    @Override
    String makeSound() { return "Builna!"; } // [cite: 38, 102]

    @Override
    public String performTask() {
        return "Temee goviin teevert kheregleegdene."; // [cite: 37, 106]
    }
}

// Urgutgol: Yamaa klass (Goat) 
class Goat extends Livestock {
    public Goat(String name, int age) {
        super(name, age);
    }

    @Override
    String makeSound() { return "Mee!"; }
    
    // Adilkhan nertei bolovch parameter oor (Overloading) 
    public String makeSound(int volume) {
        if (volume > 5) return "MEEE! (Changa)";
        return "mee.. (Ayarkhan)";
    }
}

// 4. Sureg Klass: Polimorfizm kharuulakh (Herd) [cite: 15, 40]
class Herd {
    private ArrayList<Livestock> livestockList = new ArrayList<>(); // [cite: 41, 111]

    public void addAnimal(Livestock animal) {
        livestockList.add(animal); // [cite: 41, 113]
    }

    public void dailyRoutine() {
        System.out.println("=== Udur tutmiin ajil ekhellee ===");
        for (Livestock animal : livestockList) {
            // Polimorfizm: animal bur ooroor duugarna [cite: 42, 117]
            System.out.println("Mal: " + animal.name + " | Duu: " + animal.makeSound());
            
            // Instanceof bolon Casting: Ajil khiideg eseekhiig shalgakh [cite: 43, 118]
            if (animal instanceof WorkRole) {
                WorkRole worker = (WorkRole) animal; // Casting [cite: 119]
                System.out.println("-> Uureg: " + worker.performTask());
            }
            animal.graze(); // [cite: 139]
            System.out.println("----------------------------------");
        }
    }
}

// 5. Main Arga: Programmiig ajilluulakh [cite: 44, 125]
public class NomadLivestockDemo {
    public static void main(String[] args) {
        Herd myHerd = new Herd();

        // Objectuud uusgekh [cite: 46, 128]
        myHerd.addAnimal(new Horse("Sharga", 4));
        myHerd.addAnimal(new Sheep("Khalzan", 2));
        myHerd.addAnimal(new Camel("Khuren", 6));
        myHerd.addAnimal(new Goat("Tsagaan", 3));

        // Polimorfizm turshikh [cite: 48, 131]
        myHerd.dailyRoutine();
        
        // Overloading turshikh
        System.out.println("\n=== Overloading Turshilt ===");
        Goat tsetsegee = new Goat("Tsetsegee", 1);
        tsetsegee.graze("Ereentsel ovs"); // graze(String food) duudaj baina
        System.out.println("Yamaanii duu: " + tsetsegee.makeSound(8)); // makeSound(int volume)
    }
}
