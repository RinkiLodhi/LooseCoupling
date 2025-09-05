
public class AppRunner {
    public static void main(String[] args) {

Car car1 = new Car(new PetrolEngine());
car1.startCar();

Car car2 = new Car(new DieselEngine());
car2.startCar();

    }
}
