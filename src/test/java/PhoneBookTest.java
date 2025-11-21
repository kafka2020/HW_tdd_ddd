import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class PhoneBookTest {

    @Test
    public void testAddShouldReturnCorrectCount() {
        PhoneBook phoneBook = new PhoneBook();

        assertEquals(1, phoneBook.add("Маша", "1234"));
        assertEquals(2, phoneBook.add("Иван", "0000"));
        assertEquals(3, phoneBook.add("Зоя", "1233"));
        assertEquals(4, phoneBook.add("Петя", "4444"));
    }

    @Test
    public void testAddWithDuplicateNameShouldNotIncreaseCount() {
        PhoneBook phoneBook = new PhoneBook();

        int firstAdd = phoneBook.add("Вася", "2222");
        int secondAdd = phoneBook.add("Вася", "4444");

        assertEquals(1, firstAdd);
        assertEquals(1, secondAdd);
    }
}