class bus extends vehicle {

    public bus(String brand) {
        super(brand);
    }

    @Override
    public void accelerate() {

    }


    @Override
        public void accelerate (int i) {
        speed +=5;
        System.out.println("Bus slowly picking up speed");

        }

        @Override
        public void gas () {
        System.out.println("Fill the bus with gas");

        }

        @Override
        public void stop () {
            speed= String.valueOf(0);
            System.out.println("Bus braking.");
        }

}
