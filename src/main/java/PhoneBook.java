import java.util.HashMap;
import java.util.Map;
import java.util.TreeMap;

public class PhoneBook {

    private Map<String, String> nameToNumber;
    private Map<String, String> numberToName;

    public PhoneBook() {
        nameToNumber = new TreeMap<>();
        numberToName = new HashMap<>();
    }

    public int add(String name, String number) {
        if (!nameToNumber.containsKey(name)) {
            nameToNumber.put(name, number);
            numberToName.put(number, name);
        }
        return nameToNumber.size();
    }

    public String findByNumber(String number) {
        return numberToName.get(number);
    }

    public String findByName(String name) {
        return nameToNumber.get(name);
    }

    public String printAllNames() {
        return String.join(" ", nameToNumber.keySet());
    }
}
