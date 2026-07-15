//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        // Задача №1
        System.out.println("Задача №1");

        for (int i = 1; i <= 10; i++ ) {
            System.out.println(i);}

        // Задача №2
        System.out.println("Задача №2");

        for ( int f = 10; f >= 1 ; f-- ) {
            System.out.println(f);
        }

        // Задача №3
        System.out.println("Задача №3");
        for (int g = 0; g <= 17; g = g+2 ){
            System.out.println(g);
        }


        // Задача №4
        System.out.println(" Задача №4 ");
        for (int h = 10; h>= -10; h--){
            System.out.println(h);
        }


        // Задача №5
        System.out.println(" Задача №5");
        for (int year = 1904; year <= 2096; year = year + 4  ){
            System.out.println(year + " является високосным");
        }


        //Задача №6
        System.out.println("Задача №6");
        for (int namber = 7; namber <= 98; namber= namber + 7 ){
            System.out.println(namber);
        }


        // Задача №7
        System.out.println(" Задача №7");
        for (int d = 1; d <= 512; d= d*2) {
            System.out.println(d);
        }

        // Задача "8
        System.out.println(" Задача №8");
        int money = 29000;
        int total = 0;
        for (int i = 1; i <= 12; i++ ) {
            total = total + money;
            System.out.println(" Месяц " + i + " сумма накоплений равна " + total + " рублей ");
        }


        // Задача №9
        System.out.println(" Задача №9");
        int money9 = 29000;
        int total9 = 0;
        for (int i = 1; i <= 12; i++ ) {
            total9 = total9 + total9 /100;
            total9 = total9 + money9;
            System.out.println(" Месяц " + i + " сумма накоплений равна " + total9 + " рублей ");
        }


        // Задача №10
        System.out.println("Задача №10");
        int two = 2;
        int result = 0;
        for ( int i = 1; i<= 10; i++) {
            result = two * i;
            System.out.println(two + " * " + i + " = " +result );

        }





    }
}