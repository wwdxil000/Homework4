public class Main {
    public static void main(String[] args) {
        // 1
        byte age = 22;
        if (age >= 18){
            System.out.println("Если возраст человека равен " + age + ", то он совершеннолетний");
        }
        else{
            System.out.println("Если возраст человека равен " + age + ", он не достиг совершеннолетия, нужно немного подождать");
        }
        age = 12;
        if (age >= 18){
            System.out.println("Если возраст человека равен " + age + ", то он совершеннолетний");
        }
        else{
            System.out.println("Если возраст человека равен " + age + ", он не достиг совершеннолетия, нужно немного подождать");
        }
        // 2
        byte temp = 6;
        if (temp >= 5){
            System.out.println("На улице " + temp + " градусов, можно идти без шапки");
        }
        else{
            System.out.println("На улице " + temp + " градусов, нужно надеть шапку");
        }
        temp = 2;
        if (temp >= 5){
            System.out.println("На улице " + temp + " градусов, можно идти без шапки");
        }
        else{
            System.out.println("На улице " + temp + " градусов, нужно надеть шапку");
        }
        // 3
        byte speed = 55;
        if (speed >= 60){
            System.out.println("Eсли скорость " + speed + " км/ч, то придется заплатить штраф");
        }
        else{
            System.out.println("Eсли скорость " + speed + " км/ч, то можно ездить спокойно");
        }
        speed = 65;
        if (speed >= 60){
            System.out.println("Eсли скорость " + speed + " км/ч, то придется заплатить штраф");
        }
        else{
            System.out.println("Eсли скорость " + speed + " км/ч, то можно ездить спокойно");
        }
        // 4
        byte age4 = 28;
        if (2 <= age4  && age4 <= 6){
            System.out.println("Если возраст человека равен " + age4 + " лет, то ему нужно ходить в детский сад");
        }
        if (7 <= age4 && age4 <= 17){
            System.out.println("Если возраст человека равен " + age4 + " лет, то ему нужно ходить в школу");
        }
        if (18 <= age4 && age4 <= 24){
            System.out.println("Если возраст человека равен " + age4 + " лет, то его место в университете");
        }
        if (24 < age4){
            System.out.println("Если возраст человека равен " + age4 + " лет, то ему пора ходить на работу");
        }
        // 5
        byte age5 = 4;
        if (age5 < 5){
            System.out.println("Если возраст ребенка равен " + age5 + " лет, то ему нельзя кататься на аттракционе");
        }
        if (age5 > 5 && age5 <= 14){
            System.out.println("Если возраст ребенка равен " + age5 + " лет, то можно кататься на аттракционе в сопровождении");
        }
        if (age5 > 14){
            System.out.println("Если возраст ребенка равен " + age5 + " лет, то можно кататься на аттракционе без сопровождения взрослого");
        }
        // 6
        byte your_mesto = 68;
        if (your_mesto <= 102){
            if (your_mesto <= 60){
                System.out.println("Место есть, сидячее");
            }
            else{
                System.out.println("Место есть, стоящее");
            }
        }
        else{
            System.out.println("Мест нет");
        }
        // 7
        int one = 99;
        int two = 16;
        int three = 12;
        if (one > two && one > three){
            System.out.println(one);
        }
        else{
            if (two > one && two > three){
                System.out.println(two);
            }
            else{
                System.out.println(three);
            }
        }
    }
}