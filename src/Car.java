class Car {
    private Engine engine; //Interrface reference
// Constructor Injection
    public Car(Engine engine) {
        this.engine = engine;
    }
    void startCar(){
        engine.start();
    }
}


