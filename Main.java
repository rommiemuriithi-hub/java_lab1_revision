public class Main {
    public void main(String[] args) {
        sedan mySedan = new sedan("Toyota Vitz.");

        System.out.println("--Demonstrating overloading.");
        mySedan.accelerate();
        mySedan.displaySpeed();

        System.out.println("--Demonstrating Overriding.");
        mySedan.accelerate(25);
        mySedan.displaySpeed();

        System.out.println("--Interface usage.");
        mySedan.openTrunk();

    }

}
