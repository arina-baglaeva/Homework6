//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        //1 task
        for (int i = 1; i <= 10; i++) {
            System.out.println("i = " + i);
        }
        System.out.println();
        //2 task
        for (int i=10; i >= 1; i--) {
            System.out.println("i = " + i);
        }
        System.out.println();
        //3 task
        for (int i = 0; i < 17; i=i+2) {
            System.out.println("i = " + i);
        }
        System.out.println();
        //4 task
        for (int i=10; i >= -10; i--) {
            System.out.println("i = " + i);
        }
        System.out.println();
        //5 task
        for (int i = 1904; i <=2096; i=i+4) {
            System.out.println(i + " год является високосным.");
        }
        System.out.println();
        //6 task
        for (int i = 7; i <=98; i=i+7) {
            System.out.println("i = " + i);
        }
        System.out.println();
        //7 task
        for (int i = 1; i <600; i=i*2) {
            System.out.println("i = " + i);
        }
        System.out.println();
        //8 task
        int savings =29000;
        for (int i = 1;i<=12; savings +=29000, i++) {
            System.out.println("Месяц " + i+ " , сумма накоплений равна "+ savings+ " рублей");
        }
        System.out.println();
        //9 task
        int total =29000;
        for (int i = 1; i<=12; total +=29000, i++) {
            total = total + total/100;
            System.out.println("Месяц " + i+ " , сумма накоплений равна "+ total+ " рублей");
        }
        System.out.println();
        //10 task
        for (int i = 1, count =2; i <=10; i++, count= 2*i) {
            System.out.println("2 * " + i+" = "+ count);
        }


    }
}