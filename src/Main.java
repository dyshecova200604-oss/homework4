//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        System.out.println("Задача1");
        int age = 10;
        if (age >= 18) {
            System.out.println("Eсли возраст человека равен" + age + "то он совершеннолетний");
        } else {
            System.out.println("Eсли возраст человека равен" + age + "то он не достиг совершеннолетия");
        }
        System.out.println("Задача2");
        int temperature = 4;
        if (temperature < 5) {
            System.out.println("На улице" + temperature + "градусов,нужно одеть шапку");
        } else {
            System.out.println("На улице" + temperature + "градусов, можно идти без шапки");
        }
        System.out.println("Задача3");
        int speed = 100;
        if (speed > 60) {
            System.out.println("Eсли скорость " + speed + "то, придется заплатить штраф");
        }
        if (speed < 60) {
            System.out.println("Eсли скорость " + speed + "то, можно ездить спокойно");
        }

        System.out.println("Задача4");

        age = 5;
        if (age >= 2 && age <= 6) {
            System.out.println("Если возраст человека равен " + age + "то ему нужно ходить в детский сад");
        }
        if (age >= 7 && age <= 17) {
            System.out.println("Если возраст человека равен " + age + "то ему нужно ходить в школу");
        }
        if (age >= 18 && age <= 24) {
            System.out.println("Если возраст человека равен " + age + "то ему нужно ходить в университет");
        }
        if (age>24){
            System.out.println("Если возраст человека равен " + age + "то ему нужно ходить на работу");
        }


        System.out.println("Задача5");

        age= 7;
        if (age < 5){
            System.out.println("Если возраст ребенка равен"+age+"то ему нельзя кататься на атракционах");
        }
        if (age >= 5 && age < 14){
            System.out.println("Если возраст ребенка равен"+age+"то ему можно кататься на атракционах с сопровождением");
        }
        if (age>=14){
            System.out.println("Если возраст ребенка равен"+age+"то ему можно кататься на атракционах без спровождения врослого");
        }

        System.out.println("Задача6");
        int places = 102;
        int sitPlaces = 60 ;
        int people = 118;
        if (people < sitPlaces){
            System.out.println("В вагоне есть сидячие места");
        }
        if (people >= sitPlaces && people < places){
            System.out.println("В вагоне есть стоячие места");
        }
        if (people >= places){
            System.out.println("В вагоне нет мест");
        }

        System.out.println("Задача7");
        int one = 100;
        int two = 20;
        int three = 30;
        if (one>=two && one>=three){
            System.out.println("Максимальное число в переменной one равно"+one);
        }else{
            if (two>=three) {
                System.out.println("Максимальное число в переменной two равно"+two);
            }else{
                System.out.println("Максимальное число в переменной three равно"+three);
            }
        }

        //TIP Press <shortcut actionId="ShowIntentionActions"/> with your caret at the highlighted text
        // to see how IntelliJ IDEA suggests fixing it.


        {

        }
    }
}