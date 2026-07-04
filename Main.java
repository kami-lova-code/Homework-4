//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {

    public static void main(String[] args) {
        int ageOne = 20;
        if (ageOne >= 18) {
            System.out.println("Если возраст человека равен " + ageOne + ",то он совершеннолетний. ");
        } else if (ageOne<18) {
            System.out.println("Если возраст человека равен " + ageOne + ",то он не достиг совершеннолетия,нужно немного подождать. ");
        }
        int ageTwo = 15;
        if (ageTwo >= 18) {
            System.out.println("Если возраст человека равен " + ageTwo + ",то он совершеннолетний. ");
        } else if (ageTwo < 18) {
            System.out.println("Если возраст человека равен " + ageTwo + ",то он не достиг совершеннолетия,нужно немного подождать. ");
        }


        int temperatureOne = 2;
        if (temperatureOne < 5) {
            System.out.println("На улице " + temperatureOne + " градуса,нужно надеть шапку. ");
        } else if (temperatureOne >= 5) {
            System.out.println("На улице " + temperatureOne + " градусов,можно идти без шапки. ");
        }

        int temperatureTwo = 12;
        if (temperatureTwo < 5) {
            System.out.println("На улице " + temperatureTwo + " градусов,нужно надеть шапку. ");
        } else if (temperatureTwo >= 5) {
            System.out.println("На улице " + temperatureTwo + " градусов,можно идти без шапки. ");
        }


        int speedOne = 85;
        if (speedOne > 60) {
            System.out.println("Если скорость " + speedOne + " км/ч,то придётся заплатить штраф. ");
        } else if (speedOne < 60) {
            System.out.println("Если скорость " + speedOne + ", км/ч,то можно ездить спокойно. ");
        }

        int speedTwo = 50;
        if (speedTwo > 60) {
            System.out.println("Если скорость " + speedTwo + " км/ч,то придётся заплатить штраф . ");
        } else if (speedTwo < 60) {
            System.out.println("Если скорость " + speedTwo + " км/ч,то можно ездить спокойно. ");
        }


        int humanAge1 = 4;
        if (humanAge1 >= 2 && humanAge1 <= 6) {
            System.out.println("Если возраст человека равен " + humanAge1 + ",то ему нужно ходить в детский сад. ");
        }
        if (humanAge1 >= 7 && humanAge1 <= 17) {
            System.out.println("Если возраст человека равен " + humanAge1 + ",то ему нужно ходить в школу. ");
        }
        if (humanAge1 >= 18 && humanAge1 <= 24) {
            System.out.println("Если возраст человека равен " + humanAge1 + ",то ему нужно ходить в университет. ");
        }
        if (humanAge1 > 24) {
            System.out.println("Если возраст человека равен " + humanAge1 + ",то ему пора ходить на работу. ");
        }
        int humanAge2 = 12;
        if (humanAge2 >= 2 && humanAge2 <= 6) {
            System.out.println("Если возраст человека равен " + humanAge2 + ",то ему нужно ходить в детский сад. ");
        }
        if (humanAge2 >= 7 && humanAge2 <= 17) {
            System.out.println("Если возраст человека равен " + humanAge2 + ",то ему нужно ходить в школу. ");
        }
        if (humanAge2 >= 18 && humanAge2 <= 24) {
            System.out.println("Если возраст человека равен " + humanAge2 + ",то ему нужно ходить в университет. ");
        }
        if (humanAge2 > 24) {
            System.out.println("Если возраст человека равен " + humanAge2 + ",то ему пора ходить на работу. ");
        }

        int humanAge3 = 20;
        if (humanAge3 >= 2 && humanAge3 <= 6) {
            System.out.println("Если возраст человека равен " + humanAge3 + ",то ему нужно ходить в детский сад. ");
        }
        if (humanAge3 >= 7 && humanAge3 <= 17) {
            System.out.println("Если возраст человека равен " + humanAge3 + ",то ему нужно ходить в школу.");
        }
        if (humanAge3 >= 18 && humanAge3 <= 24) {
            System.out.println("Если возраст человека равен " + humanAge3 + ",то ему нужно ходить в университет. ");
        }
        if (humanAge3 > 24) {
            System.out.println("Если возраст человека равен " + humanAge3 + ",то ему пора ходить на работу.");
        }

        int humanAge4 = 30;
        if (humanAge4 >= 2 && humanAge4 <= 6) {
            System.out.println("Если возраст человека равен " + humanAge4 + ",то ему нужно ходить в детский сад. ");
        }
        if (humanAge4 >= 7 && humanAge4 <= 17) {
            System.out.println("Если возраст человека равен " + humanAge4 + ", то ему нужно ходить в школу. ");
        }
        if (humanAge4 >= 18 && humanAge4 <= 24) {
            System.out.println("Если возраст человека равен " + humanAge4 + ",то ему нужно ходить в университет. ");
        }
        if (humanAge4 > 24) {
            System.out.println("Если возраст человека равен " + humanAge4 + ",то ему пора ходить на работу. ");
        }

        int firstAge = 3;
        if (firstAge < 5) {
            System.out.println("Если возраст ребёнка равен " + firstAge + ",то ему нельзя кататься на аттракционе. ");
        }
        if (firstAge >= 5 && firstAge <= 14) {
            System.out.println("Если возраст ребёнка равен " + firstAge + ",то ему можно кататься на аттракционе в сопровождении взрослого. ");
        }
        if (firstAge > 14) {
            System.out.println("Если ребёнку больше " + firstAge + ",то ему можно кататься на аттракционе без сопровождения взрослого. ");
        }

        int secondAge = 7;
        if (secondAge < 5) {
            System.out.println("Если возраст ребёнка равен " + secondAge + ",то ему нельзя кататься на аттракционе. ");
        }
        if (secondAge >= 5 && secondAge <= 14) {
            System.out.println("Если возраст ребёнка равен " + secondAge + ",то ему можно кататься на аттракционе в сопровождении взрослого. ");
        }
        if (secondAge > 14) {
            System.out.println("Если ребёнку больше " + secondAge + ",то ему можно кататься на аттракционе без сопровождения взрослого. ");
        }

        int thirdAge = 16;
        if (thirdAge < 5) {
            System.out.println("Если возраст ребёнка равен " + thirdAge + ",то ему нельзя кататься на аттракционе. ");
        }
        if (thirdAge >= 5 && thirdAge <= 14) {
            System.out.println("Если возраст ребёнка равен " + thirdAge + ",то ему можно кататься на аттракционе в сопровождении взрослого. ");
        }
        if (thirdAge > 14) {
            System.out.println("Если возраст ребёнка больше " + thirdAge + ",то ему можно кататься на аттракционе без сопровождения взрослого. ");
        }


        int passengers1 = 45;
        if (passengers1 < 102) {
            System.out.println("В вагоне есть место. ");
            if (passengers1 < 60) {
                System.out.println("Есть сидячее место. ");
            } else {
                System.out.println("Есть стоячее место. ");
            }
        } else {
            System.out.println("Вагон полностью забит");
        }
        int passengers2 = 75;
        if (passengers2 < 102) {
            System.out.println("В вагоне есть место. ");
            if (passengers2 < 60) {
                System.out.println("Есть сидячее место. ");
            } else {
                System.out.println("Есть стоячее место. ");
            }
        } else {
            System.out.println("Вагон полностью забит. ");
        }

        int passengers3 = 102;
        if (passengers3 < 102) {
            System.out.println("В вагоне есть место. ");

            if (passengers3 < 60) {
                System.out.println("Есть сидячее место. ");
            } else {
                System.out.println("Есть стоячее место. ");
            }
        } else {
            System.out.println("Вагон полностью забит. ");
        }

        int one = 1;
        int two = 2;
        int three = 3;
        if (one > two && one > three) {
            System.out.println(one + " - наибольшее число ");
        } else if (two > one && two > three) {
            System.out.println(two + " - наибольшее число ");
        } else {
            System.out.println(three + " - наибольшее число ");
        }

    }

}


































































































































































