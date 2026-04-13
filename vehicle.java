public abstract class vehicle{
    protected String brand;
    protected String speed;

    public vehicle(String brand) {
        this.brand = brand;
        this.speed = String.valueOf(0);
    }

    public abstract void accelerate();

    public abstract void accelerate (int increment);
    public abstract void gas();
    public abstract void stop();

    public void displaySpeed(){
        System.out .println("Current speed:" +speed+ "km/hr");
    }
}
