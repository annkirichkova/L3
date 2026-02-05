import java.time.LocalDate;

class Товар {
    private String название;
    private LocalDate датаПроизводства;
    private String производитель;
    private String странаПроисхождения;
    private double цена;
    private boolean забронирован;

    public Товар(String название, LocalDate датаПроизводства, String производитель,
                 String странаПроисхождения, double цена, boolean забронирован) {
        this.название = название;
        this.датаПроизводства = датаПроизводства;
        this.производитель = производитель;
        this.странаПроисхождения = странаПроисхождения;
        this.цена = цена;
        this.забронирован = забронирован;
    }

    public void вывестиИнформацию() {
        System.out.println("Название: " + название);
        System.out.println("Дата производства: " + датаПроизводства);
        System.out.println("Производитель: " + производитель);
        System.out.println("Страна происхождения: " + странаПроисхождения);
        System.out.println("Цена: " + цена + " руб.");
        System.out.println("Забронирован: " + (забронирован ? "Да" : "Нет"));
        System.out.println();
    }
}

public class Main {
    public static void main(String[] args) {

        Товар товар1 = new Товар(
                "Ноутбук Lenovo",
                LocalDate.of(2024, 5, 15),
                "Lenovo",
                "Китай",
                75000.0,
                false
        );

        System.out.println("Создан товар 1:");
        товар1.вывестиИнформацию();

        Товар товар2 = new Товар(
                "Телевизор Samsung",
                LocalDate.of(2024, 3, 10),
                "Samsung",
                "Южная Корея",
                45000.0,
                true
        );

        System.out.println("Создан товар 2:");
        товар2.вывестиИнформацию();

    }
}