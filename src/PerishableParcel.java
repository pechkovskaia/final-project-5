// скоропортящаяся посылка

public class PerishableParcel extends Parcel {
    int timeToLive;

    private static final double BASE_COST = 3;
    public  PerishableParcel(String description, int weight, String deliveryAddress, int sendDay, int timeToLive) {


        this.description = description;
        this.weight = weight;
        this.deliveryAddress = deliveryAddress;
        this.sendDay = sendDay;
        this.timeToLive = timeToLive;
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

    boolean isExpired(int currentDay) {
        return (currentDay - sendDay) > timeToLive;
            }
    }
