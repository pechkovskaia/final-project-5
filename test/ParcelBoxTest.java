
import ru.yandex.practicum.delivery.*;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class ParcelBoxTest {

    @Test
    void testAddParcelSuccess() {
        ParcelBox<StandardParcel> box = new ParcelBox<>(50);

        StandardParcel parcel = new StandardParcel("Набор косметики", 10, "Москва", 1);
        box.addParcel(parcel);

        Assertions.assertEquals(1, box.getAllParcels().size());
    }

    @Test
    void testAddParcelOverweight() {
        ParcelBox<StandardParcel> box = new ParcelBox<>(10);

        StandardParcel p1 = new StandardParcel("Набор книг о Гарри Поттере", 8, "Санкт-Петербург", 1);
        StandardParcel p2 = new StandardParcel("Спортивный инвентарь", 5, "Санкт-Петербург", 1);

        box.addParcel(p1);
        box.addParcel(p2);

        Assertions.assertEquals(1, box.getAllParcels().size());
    }
}
