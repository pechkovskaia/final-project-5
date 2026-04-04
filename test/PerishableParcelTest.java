

import ru.yandex.practicum.delivery.*;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class PerishableParcelTest
{

    @Test
    void testNotExpired() {
        PerishableParcel parcel = new PerishableParcel("Еда", 2, "Москва", 1, 5);

        Assertions.assertFalse(parcel.isExpired(5)); // прошло 4 дня, нормально
    }

    @Test
    void testExpired() {
        PerishableParcel parcel = new PerishableParcel("Еда", 2, "Москва", 1, 5);

        Assertions.assertTrue(parcel.isExpired(7)); // прошло 6 дней, просрочка
    }

    @Test
    void testBoundary() {
        PerishableParcel parcel = new PerishableParcel("Еда", 2, "Москва", 1, 5);

        Assertions.assertFalse(parcel.isExpired(6)); // 5 дней те должно быть ок все
    }
}
