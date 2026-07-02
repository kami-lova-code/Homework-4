//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {

    public static void main(String[] args) {
        int age1 = 18;
        if (age1 >= 18) {
            System.out.println("Если возраст человека " + age1 + ",то он совершеннолетний. ");
        }
        int age2 = 17;
        if (age2 < 18) {
            System.out.println("Если возраст человека " + age2 + ",он не достиг совершеннолетия,нужно немного подождать. ");
        }


        int temperature1 = 1;
        if (temperature1 < 5) {

            System.out.println("На улице " + temperature1 + "\u00B0C,нужно надеть шапку.");
        }
        int temperature2 = 6;
        if (temperature2 > 5) {
            System.out.println("На улице " + temperature2 + "\u00B0C,можно идти без шапки.");
        }


        int speed1 = 70;
        if (speed1 >= 60) {
            System.out.println("Если скорость " + speed1 + ",то придётся заплатить штраф. ");
        }
        int speed2 = 50;
        if (speed2 < 60) {
            System.out.println("Если скорость " + speed2 + ",можно водить спокойно. ");
        }

        int childAge = 5;
        if (childAge >= 2 && childAge <= 6) {
            System.out.println("Если возраст человека равен " + childAge + ",то ему нужно ходить в детский сад. ");
        }
        int pupilAge = 13;
        if (pupilAge >= 7 && pupilAge <= 17) {
            System.out.println("Если возраст человека равен " + pupilAge + ",то ему нужно ходить в школу. ");
        }

        int studentAge = 20;
        if (studentAge >= 18 && studentAge <= 24) {
            System.out.println("Если возраст человека равен " + studentAge + ",то ему место в университете. ");
        }

        int workerAge = 25;
        if (workerAge > 24) {
            System.out.println("Если возраст человека равен " + workerAge + ",то ему нужно ходить на работу. ");
        }

        int babyAge = 3;
        if (babyAge < 5) {
            System.out.println("Если возраст ребёнка равен " + babyAge + ",то ему нельзя кататься на аттракционе. ");
        }

        int kidAge = 7;
        if (kidAge >= 5 && kidAge < 14) {
            System.out.println("Если возраст ребёнка равен " + childAge + ",то ему можно кататься на аттракционе в сопровождении взрослого. ");
        }

        int teenagerAge = 16;
        if (teenagerAge > 14) {
            System.out.println("Если возраст ребёнка равен " + teenagerAge + ",то ему можно кататься на аттракционе без сопровождения взрослого. ");
        }

        int totalPassenger = 100;
        int sittingPassenger = 59;
        int standingPassenger = 41;
        if (totalPassenger < 102) {
            System.out.println("Место есть.  ");
        } else {
            System.out.println("Вагон забит. ");
        }
        if (sittingPassenger < 60) {
            System.out.println("Есть сидячее место. ");
        } else {
            System.out.println("Сидячих мест нет. ");
        }
        if (standingPassenger < 42) {
            System.out.println("Есть стоячее место. ");
        } else {
            System.out.println("Стоячих мест нет. ");
        }
        if (totalPassenger > 100) {
            System.out.println("Есть ещё два места. ");
        } else {
            System.out.println("Вагон полностью забит. ");
        }


        int one = 1;
        int two = 2;
        int three = 3;
        if (one >= two && one >= three) {
            System.out.println(one + "- наибольшее число " );
        } else if (two >= one && two >= three) {
            System.out.println(two + "- наибольшее число ");
        } else {
            System.out.println(three + "- это наибольшое число ");
        }

        }


        }























































































































