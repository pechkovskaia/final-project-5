package ru.yandex.practicum.delivery;
abstract  public class Parcel {

    protected String description;
    protected int weight;
    protected String deliveryAddress;
    protected int sendDay;

        public Parcel(String description, int weight, String deliveryAddress, int sendDay) {
            this.description = description;
            this.weight = weight;
            this.deliveryAddress = deliveryAddress;
            this.sendDay = sendDay;
        }

    void packageItem() {
        System.out.println("Посылка "  + description + "упакована");
    }

    void  deliver() {
        System.out.println("Посылка " + description + " доставлена по адресу" + deliveryAddress);
    }

    public double  calculateDeliveryCost() {
        return weight * getBaseCost();
    }
    abstract double getBaseCost();

    public double getWeight() {
        return weight;
    }
}
