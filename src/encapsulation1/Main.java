package encapsulation1;
public class Main {
    public static void main(String[] args) {
        Pet petCat = new Pet();
        petCat.setType("cat");
        petCat.setName("Ati");
        petCat.setAge(3);
        petCat.setAlive(true);
        petCat.setColor("grey");

        System.out.println("Type: " + petCat.getType());
        System.out.println("Name: " + petCat.getName());
        System.out.println("Age: " + petCat.getAge());
        System.out.println("Alive: " + petCat.getAlive());
        System.out.println("Color: " + petCat.getColor());
        System.out.println();

        Pet petDog = new Pet();

        petDog.setType("dog");
        petDog.setName("Bobik");
        petDog.setAge(15);
        petDog.setAlive(false);
        petDog.setColor("black");


        System.out.println("Type: " + petDog.getType());
        System.out.println("Name: " + petDog.getName());
        System.out.println("Age: " + petDog.getAge());
        System.out.println("Alive: " + petDog.getAlive());
        System.out.println("Color: " + petDog.getColor());
    }
}