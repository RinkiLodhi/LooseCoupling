public class DataManager {
    private DataRepository repository;

    public DataManager(DataRepository repository) {
        this.repository = repository;
    }

    public void processAndStoreData(String info) {
        System.out.println("Processing data: " + info);
        repository.saveData(info);
    }

    public void retrieveData() {
        String data = repository.loadData();
        System.out.println(data);
    }
}

