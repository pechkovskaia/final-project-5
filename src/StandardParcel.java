public class StandardParcel extends Parcel {

    // почему большие буквы??? откуда они взядись то??
    private static final double BASE_COST = 2;
    public StandardParcel(String description, int weight, String deliveryAddress, int sendDay) {

        this.description = description;
        this.weight = weight;
        this.deliveryAddress = deliveryAddress;
        this.sendDay = sendDay;
    }

    @Override
    double getBaseCost() {
        return BASE_COST;
    }

    @Override
    void packageItem() {
        System.out.println("Ваша посылка " + description + " была упакована");
    }

    @Override
    void deliver() {
        System.out.println("Ваша посылка " + description + " доставлена по указанному адресу: " + deliveryAddress);

    }
}
