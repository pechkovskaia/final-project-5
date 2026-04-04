// хрупкая посылка
package ru.yandex.practicum.delivery;
public class FragileParcel extends Parcel implements Trackable{
    private static final double BASE_COST = 4;
    public FragileParcel(String description, int weight, String deliveryAddress, int sendDay) {
        super(description, weight, deliveryAddress, sendDay);
    }

    @Override
    double getBaseCost() {
        return BASE_COST;
    }

    @Override
    void packageItem() {
        super.packageItem();
        System.out.println("Посылка " + description + " обёрнута в защитную плёнку");
    }

    @Override
    public void reportStatus(String newLocation) {
        System.out.println("Хрупкая посылка " + description + "изменила местоположение на " + newLocation);
    }
}
