//TIP Для <b>запуска</b> кода нажмите <shortcut actionId="Run"/> или
// щелкните значок <icon src="AllIcons.Actions.Execute"/> в боковой области.
public class Main {
    public static void main(String[] args) {

        System.out.println("Задача 1");
        int age = 13;
        if (age >= 18) {
            System.out.println("Если возраст человека равен " + age + " ,то он совершеннолетний" + "\n");
        } else {
            System.out.println("Если возраст человека равен " + age + " , то он не достиг совершеннолетия, " +
                    " нужно немного подождать" + "\n");
        }
        System.out.println("Задача 2");
        int temperature = 7;
        if (temperature < 5) {
            System.out.println("На улице " + temperature + " градусов, нужно надеть шапку" + "\n");
        } else {
            System.out.println("На улице " + temperature + " градусов, можно идти без шапки" + "\n");
        }
        System.out.println("Задача 3");
        int speed = 67;
        if (speed > 60) {
            System.out.println("Если скорость " + speed + " , то придется заплатить штраф" + "\n");
        } else {
            System.out.println("Если скорость " + speed + " , то можно ездить спокойно" + "\n");
        }
        System.out.println("Задача 4");
        int years = 27;
        if (years >= 2 && years <= 6) {
            System.out.println("Если возраст человека равен " + years + " , то ему нужно ходить в детский сад" + "\n");
        }
        if (years >= 7 && years <= 17) {
            System.out.println("Если возраст человека равен " + years + " , то ему нужно ходить в школу" + "\n");
        }
        if (years >= 18 && years <= 24) {
            System.out.println("Если возраст человека равен " + years + " , то ему нужно ходить в университет" + "\n");
        }
        if (years > 24) {
            System.out.println("Если возраст человека равен " + years + " , то ему нужно ходить на работу" + "\n");
        }
        System.out.println("Задача 5");
        int childAge = 7;
        if (childAge < 5) {
            System.out.println("Если возраст ребенка равен " + childAge + " , то ему нельзя кататься на аттракционе" + "\n");
        }
        if (childAge >= 5 && childAge <= 14) {
            System.out.println("Если возраст ребенка равен " + childAge +
                    " , то ему можно кататься на аттракционе в сопровождении" + "\n");
        }
        if (childAge > 14) {
            System.out.println("Если возраст ребенка равен " + childAge +
                    " , то ему можно кататься на аттракционе без сопровождении" + "\n");
        }
        System.out.println("Задача 6");
        int numberOfSeats = 65;
        if (numberOfSeats <= 60) {
            System.out.println("В вагоне есть сидячее место" + "\n");
        }
        if (numberOfSeats > 60 && numberOfSeats <= 120) {
            System.out.println("В вагоне есть стоячее место" + "\n");
        } else {
            System.out.println("Вагон полностью забит" + "\n");
        }
        System.out.println("Задача 7");
        int one = 7;
        int two = 5;
        int three = 15;
        if (one > two && one > three) {
            System.out.println("Число " + one + " большее" + "\n");
        }
        if (two > one && two > three) {
            System.out.println("Число " + two + " большее" + "\n");
        } else {
            System.out.println("Число " + three + " большее" + "\n");
        }

    }
}