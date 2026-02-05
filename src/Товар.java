import java.util.ArrayList;

class Product {
    private String name;
    private String productionDate;
    private String manufacturer;
    private String countryOfOrigin;
    private double price;
    private boolean isReserved;

    public Product(String name, String productionDate, String manufacturer, String countryOfOrigin, double price, boolean isReserved) {
        this.name = name;
        this.productionDate = productionDate;
        this.manufacturer = manufacturer;
        this.countryOfOrigin = countryOfOrigin;
        this.price = price;
        this.isReserved = isReserved;
    }

    public void displayInfo() {
        System.out.println("Название: " + name);
        System.out.println("Дата производства: " + productionDate);
        System.out.println("Производитель: " + manufacturer);
        System.out.println("Страна происхождения: " + countryOfOrigin);
        System.out.println("Цена: " + price);
        System.out.println("Забронирован: " + (isReserved ? "Да" : "Нет"));
        System.out.println("---------------------------");
    }
}

class Park {
    private ArrayList<Attraction> attractions;

    public Park() {
        attractions = new ArrayList<>();
    }

    public void addAttraction(String name, String workTime, double cost) {
        attractions.add(new Attraction(name, workTime, cost));
    }

    public void displayAttractions() {
        for (Attraction attraction : attractions) {
            attraction.displayInfo();
        }
    }

    class Attraction {
        private String name;
        private String workTime;
        private double cost;

        public Attraction(String name, String workTime, double cost) {
            this.name = name;
            this.workTime = workTime;
            this.cost = cost;
        }

        public void displayInfo() {
            System.out.println("Аттракцион: " + name);
            System.out.println("Время работы: " + workTime);
            System.out.println("Стоимость: " + cost);
            System.out.println("---------------------------");
        }
    }
}

public class Main {
    public static void main(String[] args) {
        Product[] productsArray = new Product[5];

        productsArray[0] = new Product("Samsung S25 Ultra", "01.02.2025",
                "Samsung Corp.", "Korea", 5599, true);
        productsArray[1] = new Product("iPhone 16 Pro", "15.01.2025",
                "Apple Inc.", "USA", 6499, false);
        productsArray[2] = new Product("Xiaomi 14", "10.12.2024",
                "Xiaomi Corp.", "China", 2999, true);
        productsArray[3] = new Product("Nokia 3310", "01.01.2000",
                "Nokia Corp.", "Finland", 199, false);
        productsArray[4] = new Product("Google Pixel 8", "20.10.2024",
                "Google LLC", "USA", 3999, true);

        for (Product product : productsArray) {
            product.displayInfo();
        }

        Park park = new Park();
        park.addAttraction("Американские горки", "10:00-22:00", 150.0);
        park.addAttraction("Колесо обозрения", "09:00-23:00", 100.0);
        park.addAttraction("Комната страха", "12:00-20:00", 120.0);

        park.displayAttractions();
    }
}