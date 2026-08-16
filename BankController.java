import java.util.HashMap;
import java.io.*;

public class BankController {
    private HashMap<String, Account> accounts = new HashMap<>();
    private final String FILE_NAME = "bank_data.ser";

    public BankController() { load(); }

    public void register(Account acc) {
        accounts.put(acc.getId(), acc);
        save();
    }

    public Account login(String id, String pin) {
        Account acc = accounts.get(id);
        if (acc != null && acc.checkPin(pin)) return acc;
        return null;
    }

    public void save() {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(FILE_NAME))) {
            oos.writeObject(accounts);
        } catch (IOException e) { e.printStackTrace(); }
    }

    @SuppressWarnings("unchecked")
    private void load() {
        File file = new File(FILE_NAME);
        if (!file.exists()) return;
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(file))) {
            accounts = (HashMap<String, Account>) ois.readObject();
        } catch (Exception e) { System.out.println("No existing data found."); }
    }
}