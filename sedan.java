class sedan extends vehicle implements Automobile{
    public sedan(String brand) {
        super(brand);
    }
    @Override
    public void accelerate(){ speed+=10;
        System.out.println("Sedan is accelerating.");
    }
    public void accelerate(int increment) {
        speed=speed+increment;
        System.out.println("Sedan is accelerating by:" +increment+ " km/hr");




    }

    @Override
    public void gas() {
        System.out.println("Refuel Sedan.");

    }

    @Override
    public void stop() {
        speed= String.valueOf(0);
    }

    @Override
    public void openTrunk() {
        System.out.println("Trunk opened.");

    }

    @Override
    public void setClimateConditions(int temperature) {
        System.out.println("Ac temp is:"+temperature+ "degrees");
    }
}
