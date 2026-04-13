 class sportscar extends vehicle implements Automobile{
     public sportscar(String brand) {
         super(brand);
     }

     @Override
     public void accelerate() {

     }

     @Override
    public void openTrunk() {
        System.out.println("Sports car has limited trunk space.");
    }

    @Override
    public void setClimateConditions(int temperature) {
         System.out.println("Acc temp is:"+temperature+"degrees.");

    }

    @Override
    public void accelerate(int i) {
         speed+=25;
         System.out.println("Sports car is moving fast.");

    }

    @Override
    public void gas() {
        System.out.println("Refuel Sports Car.");
    }

    @Override
    public void stop() {
        speed = String.valueOf(0);
        System.out.println("Sports car is braking.");
    }
}
