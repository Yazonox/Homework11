
public class Main {


    public static String determineleapYear(short yearIn) {
        //Объявляем метод для определения является ли год високосным (Задача 1)

        byte fourthKoeff = 4;
        byte hundredthKoeff = 100;
        short fourHundredthKoeff = 400;

        int forthYear = yearIn % fourthKoeff;
        int hundredthYear = yearIn % hundredthKoeff;
        int fourHandredthYear = yearIn % fourHundredthKoeff;

        if (fourHandredthYear == 0) {
            return " год -  високосный год";
        } else if (hundredthYear == 0) {
            return " год - не високосный год";
        } else if (forthYear == 0) {
            return " год -  високосный год";
        } else {
            return " год - не високосный год";
        }


    }

    public static String determineTypeApp(byte typeIn, int yearIn) {
        //объявляем метод для определения типа приложения, которое надо установить на телефон (Задача 2)
        int startYear = 2015;
        if (typeIn == 0 && yearIn < startYear) {
            return "Установите облегченную версию приложения для iOS по ссылке";
        } else if (typeIn == 0 && yearIn >= startYear) {
            return "Установите  версию приложения для iOS по ссылке";
        } else if (typeIn == 1 && yearIn < startYear) {
            return "Установите облегченную версию приложения для Android по ссылке";
        } else if (typeIn == 1 && yearIn >= startYear) {
            return "Установите  версию приложения для Android по ссылке";
        } else {
            return "Вы не выбрали версию OC";
        }
    }


    public static String setDeliveryTime(byte distanceIn) {
        //объявляем метод для определения количества дней необходимых для доставки (Задача 3)
        byte firstDistance = 20;
        byte secondDistance = 60;
        byte thirdDistance = 100;
        int day = 1;


        if (distanceIn <= firstDistance) {
            return "Потребуется дней: " + (day);
        } else if (distanceIn > firstDistance && distanceIn <= secondDistance) {
            return "Потребуется дней: " + (day + 1);
        } else if (distanceIn > secondDistance && distanceIn <= thirdDistance) {
            return "Потребуется дней: " + (day + 2);
        } else {
            return "Больше 100 км доставки нет";
        }
    }


    public static void main(String[] args) {

        System.out.println("Домашняя работа 11");


        System.out.println("Задача 1");


        short year = 2025;
        short initialYear = 1584;

        if (year >= initialYear) {
            System.out.println(year + determineleapYear(year));
        } else {
            System.out.println("Выберите год после 1584");
        }


        System.out.println("Задача 2");

        int clientDeviceYear = 2015;
        byte type = 0;

        System.out.println(determineTypeApp(type, clientDeviceYear));


        System.out.println("Задача 3");

        byte deliveryDistance = 95;

        System.out.println(setDeliveryTime(deliveryDistance));

    }


}