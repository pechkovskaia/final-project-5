// я загружала изначально свой код на гитхаб, не знаю почему вы его не видите ://
// https://github.com/pechkovskaia/final-project-5

import java.util.List;
import java.util.Scanner;
import java.util.ArrayList;

public class DeliveryApp {

    private static final Scanner scanner = new Scanner(System.in);
    private static List<Parcel> allParcels = new ArrayList<>();
    private static List<Trackable> trackableItems = new ArrayList<>();
    private static ParcelBox<StandardParcel> standardBox = new ParcelBox<>(50);
    private static ParcelBox<FragileParcel> fragileBox = new ParcelBox<>(30);
    private static ParcelBox<PerishableParcel> perishableBox = new ParcelBox<>(40);

    public static void main(String[] args) {
        boolean running = true;
        while (running) {
            showMenu();
            int choice = Integer.parseInt(scanner.nextLine());

            switch (choice) {
                case 1:
                    addParcel();
                    break;
                case 2:
                    sendParcels();
                    break;
                case 3:
                    calculateCosts();
                    break;
                case 4:
                    updateTracking();
                    break;
                case 5:
                    showBoxContents();
                    break;
                case 0:
                    running = false;
                    break;
                default:
                    System.out.println("Неверный выбор.");
            }
        }
    }

    private static void showMenu() {
        System.out.println("Выберите действие:");
        System.out.println("1 — Добавить посылку");
        System.out.println("2 — Отправить все посылки");
        System.out.println("3 — Посчитать стоимость доставки");
        System.out.println("4 - Обновить статус посылки");
        System.out.println("5 — Показать содержимое коробки");
        System.out.println("0 — Завершить");
    }


    // Подсказка: спросите тип посылки и необходимые поля, создайте объект и добавьте в allParcels
    private static void addParcel() {
        System.out.println("Введите, пожалуйста, необходимые данные. Тип посылки: 1 - стандартная, 2 - хрупкая, 3 - скоропортящаяся. ");
        int type = Integer.parseInt(scanner.nextLine());
        System.out.println("Укажите описание вашей посылки: ");
        String description = scanner.nextLine();
        System.out.println("Вес вашей посылки: ");
        int weight = Integer.parseInt(scanner.nextLine());
        System.out.println("Адрес назначения: ");
        String deliveryAddress = scanner.nextLine();
        System.out.println("День отправки: ");
        int sendDay = Integer.parseInt(scanner.nextLine());


        switch (type) {
            case 1:
                StandardParcel sp = new StandardParcel(description, weight, deliveryAddress, sendDay);
                allParcels.add(sp);
                standardBox.addParcel(sp);
                break;

            case 2:
                FragileParcel fp = new FragileParcel(description, weight, deliveryAddress, sendDay);
                allParcels.add(fp);
                fragileBox.addParcel(fp);
                trackableItems.add(fp);
                break;

            case 3:
                System.out.println("Введите срок годности:");
                int timeToLive = Integer.parseInt(scanner.nextLine());

                PerishableParcel pp = new PerishableParcel(description, weight, deliveryAddress, sendDay, timeToLive);
                allParcels.add(pp);
                perishableBox.addParcel(pp);
                break;

            default:
                System.out.println("Нет такого типа");
        }

    }


    // Пройти по allParcels, вызвать packageItem() и deliver()
    private static void sendParcels() {
        for (Parcel p : allParcels) {
            p.packageItem();
            p.deliver();
        }
    }

    // Посчитать общую стоимость всех доставок и вывести на экран
    private static void calculateCosts() {
        double total = 0;

        for (Parcel p : allParcels) {
            total += p.calculateDeliveryCost();
        }

        System.out.println("Общая стоимость всех доставок составила: " + total);
    }

    private static void updateTracking() {
        System.out.println("Введите новое местоположение:");
        String location = scanner.nextLine();

        for (Trackable item : trackableItems) {
            item.reportStatus(location);
        }
    }

    private static void showBoxContents() {
        System.out.println("Выберите коробку: 1 - стандартная, 2 - хрупкая, 3 - скоропортящаяся");
        int choice = Integer.parseInt(scanner.nextLine());

        List<? extends Parcel> parcels;

        switch (choice) {
            case 1:
                parcels = standardBox.getAllParcels();
                break;
            case 2:
                parcels = fragileBox.getAllParcels();
                break;
            case 3:
                parcels = perishableBox.getAllParcels();
                break;
            default:
                System.out.println("Неверный выбор");
                return;
        }

        for (Parcel p : parcels) {
            System.out.println(p);
        }

    }
}