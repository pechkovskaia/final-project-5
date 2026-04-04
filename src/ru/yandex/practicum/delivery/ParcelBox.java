package ru.yandex.practicum.delivery;
import java.util.ArrayList;
import java.util.List;
public class ParcelBox<T extends Parcel> {

    private List<T> parcels = new ArrayList<>();
    private double maxWeight;
    private double currentWeight = 0;

    public ParcelBox(double maxWeight) {
        this.maxWeight = maxWeight;
    }

    public void addParcel(T parcel) {
        if (currentWeight + parcel.getWeight() > maxWeight) {
            System.out.println("Превышен максимальный вес коробки! Посылка не добавлена.");
            return;
        }

        parcels.add(parcel);
        currentWeight += parcel.getWeight();
    }

    public List<T> getAllParcels() {
        return parcels;
    }
}
