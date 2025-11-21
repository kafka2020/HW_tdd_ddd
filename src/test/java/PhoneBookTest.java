import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class PhoneBookTest {

    private PhoneBook phoneBook;

    @BeforeEach
    void setUp() {
        phoneBook = new PhoneBook();
    }

    @Test
    public void testAddShouldReturnCorrectCount() {

        assertEquals(1, phoneBook.add("Маша", "1234"));
        assertEquals(2, phoneBook.add("Иван", "0000"));
        assertEquals(3, phoneBook.add("Зоя", "1233"));
        assertEquals(4, phoneBook.add("Петя", "4444"));
    }

    @Test
    public void testAddWithDuplicateNameShouldNotIncreaseCount() {

        int firstAdd = phoneBook.add("Вася", "2222");
        int secondAdd = phoneBook.add("Вася", "4444");

        assertEquals(1, firstAdd);
        assertEquals(1, secondAdd);
    }

    @Test
    public void testFindByNumberShouldReturnCorrectName() {

        phoneBook.add("Маша", "1234");
        phoneBook.add("Иван", "0000");

        assertEquals("Маша", phoneBook.findByNumber("1234"));
        assertEquals("Иван", phoneBook.findByNumber("0000"));
        assertNull(phoneBook.findByNumber("3232323232"));
    }

    @Test
    public void testFindByNumberWithEmptyBookShouldReturnNull() {

        assertNull(phoneBook.findByNumber("1234"));
    }

    @Test
    public void testFindByNameShouldReturnCorrectNumber() {

        phoneBook.add("Маша", "1234");
        phoneBook.add("Иван", "0000");


        assertEquals("1234", phoneBook.findByName("Маша"));
        assertEquals("0000", phoneBook.findByName("Иван"));
        assertNull(phoneBook.findByName("Джордж"));
    }

    @Test
    public void testFindByNameWithEmptyBookShouldReturnNull() {

        assertNull(phoneBook.findByName("Кирилл"));
    }

    @Test
    public void testPrintAllNamesShouldReturnNamesInAlphabeticalOrder() {

        phoneBook.add("Маша", "1234");
        phoneBook.add("Эля", "0000");
        phoneBook.add("Аня", "1111");
        phoneBook.add("Андрей", "3333");

        String result = phoneBook.printAllNames();

        assertEquals("Андрей Аня Маша Эля", phoneBook.printAllNames());
    }

    @Test
    public void testPrintAllNamesWithEmptyBookShouldReturnEmptyString() {

        String result = phoneBook.printAllNames();

        assertTrue(result.isEmpty());
    }
}