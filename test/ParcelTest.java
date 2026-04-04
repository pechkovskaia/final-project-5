
import ru.yandex.practicum.delivery.*;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class ParcelTest {

    @Test
    void testStandardParcelCost() {
        StandardParcel parcel = new StandardParcel("Диск CD(набор)", 10, "Санкт-Петербург", 1);

        double cost = parcel.calculateDeliveryCost();

        assertEquals(2 * 10, cost);
    }

    @Test
    void testFragileParcelCost() {
        FragileParcel parcel = new FragileParcel("Ваза для сухоцветов", 5, "Москва", 1);

        double cost = parcel.calculateDeliveryCost();

        assertEquals(4 * 5, cost);
    }

    @Test
    void testPerishableParcelCost() {
        PerishableParcel parcel = new PerishableParcel("Еда: шоколадные батончики с ванильнм кремом", 3, "Тула", 1, 5);

        double cost = parcel.calculateDeliveryCost();

        assertEquals(3 * 3, cost);
    }
}