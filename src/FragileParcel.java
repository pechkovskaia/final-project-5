// хрупкая посылка

public class FragileParcel extends Parcel implements Trackable{

    private static final double BASE_COST = 4;
    public FragileParcel(String description, int weight, String deliveryAddress, int sendDay) {

        //это че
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
        System.out.println("Посылка " + description + " обёрнута в защитную плёнку");
    }

    @Override
    void deliver() {
            System.out.println("Ваша посылка " + description + " доставлена по указанному адресу: " + deliveryAddress);
        }


    @Override
    public void reportStatus(String newLocation) {
        System.out.println("Хрупкая посылка " + description + "изменила местоположение на " + newLocation);
    }
}
