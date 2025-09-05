public class DataRunner {
    public static void main(String[] args) {
        // FileRepository:
        DataManager fileManager = new DataManager(new FileRepository());
        fileManager.processAndStoreData("User123 info");
        fileManager.retrieveData();

        // DatabaseRepository:
        DataManager dbManager = new DataManager(new DatabaseRepository());
        dbManager.processAndStoreData("User456 info");
        dbManager.retrieveData();
    }
}


