 class motorcycle extends vehicle{
     public motorcycle(String brand) {
         super(brand);
     }

     @Override
     public void accelerate() {

     }

     @Override
    public void accelerate(int i) {
            speed +=15;
            System.out.println("Motorcycle is accelerating");
    }

    @Override
    public void gas(){
        System.out.println("Filling in tank.");

    }

    @Override
    public void stop() {
        speed +=0;
        System.out.println("Motorcycle braking");
    }
}
