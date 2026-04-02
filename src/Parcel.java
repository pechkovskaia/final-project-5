abstract  public class Parcel {

    String description;
    int weight;
    String deliveryAddress;
    int sendDay;

    void packageItem() {
        System.out.println("Посылка "  + description + "упакована");
    }

    void  deliver() {
        System.out.println("Посылка " + description + " доставлена по адресу" + deliveryAddress);
    }

    double  calculateDeliveryCost() {
        return weight * getBaseCost();
    }
    abstract double getBaseCost();

    public double getWeight() {
        return weight;
    }
}
