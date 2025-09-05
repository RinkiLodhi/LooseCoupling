public class FileRepository implements DataRepository{
    public void saveData(String data){
        System.out.println("Saving data to file:"+ data);

    }
    public String loadData(){
        return "Data loaded from file.";
    }

}
