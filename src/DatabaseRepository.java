public class DatabaseRepository implements DataRepository{
    public void saveData(String data)
    {

        System.out.println("Saving data to database:" + data);
    }
    public String loadData(){

        return " Data loaded from database.";
    }
}
