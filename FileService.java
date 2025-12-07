import java.io.*;
import java.util.List;

public class FileService {
    private static final String FILE_NAME = "expenses.dat";

    public void save(List<Expense> expenses) {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(FILE_NAME))) {
            oos.writeObject(expenses);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public List<Expense> load() {
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(FILE_NAME))) {
            return (List<Expense>) ois.readObject();
        } catch (Exception e) {
            return new java.util.ArrayList<>();
        }
    }
}
