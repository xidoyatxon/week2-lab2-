//import java.util.Scanner;
//public class lab2 {
//    public static void main(String[]arg){
//        System.out.print("how many cappuccinos you want? ");
//        Scanner in=new Scanner(System.in);
//        int cappuccino=in.nextInt();
//        System.out.println("how many muffins you wqnt? ");
//        int muffins=in.nextInt();
//
//        double tax=(4.50*cappuccino+3.00*muffins)/100*8;
//        double total=tax+(4.50*cappuccino+3.00*muffins);
//        System.out.println("total: "+total);
//    }
//}

//p2
//import java.util.Scanner;
//public class lab2 {
//    public static void main(){
//        System.out.println("distance: ");
//        Scanner in=new Scanner(System.in);
//        double distance=in.nextDouble();
//
//        double fuel_needed= (distance/100)*8.5;
//        double total=fuel_needed*12.500;
//        System.out.println("your total trip costs: "+total);
//    }
//}

//p3
//import java.util.Scanner;
//public class lab2 {
//    public static void main(){
//        System.out.println("seconds= ");
//        Scanner in=new Scanner(System.in);
//        int seconds =in.nextInt();
//        int hours=seconds/3600;
//        int minutes=(seconds/60)%60;
//        int remain=seconds%60;
//        System.out.println("hours: "+hours);
//        System.out.println("minutes: "+minutes);
//        System.out.println("seconds: "+ remain);
//    }
//}

//p4
//import java.util.Scanner;
//public class lab2{
//    public static void main(){
//        System.out.println("age: ");
//        Scanner in= new Scanner(System.in);
//        int age=in.nextInt();
//        if(age>=0 && age<=12){
//            System.out.println("your ticket costs: $7");
//        }
//        if(age>=13 && age<=17){
//            System.out.println("your ticket costs: $10");
//        }
//        if(age>=18&& age<=64){
//            System.out.println("your ticket costs: $15");
//        }
//        if(age>=65) System.out.println("your ticket costs: $10");
//    }
//}

//p6
//import java.util.Scanner;
//public class lab2{
//    public static void main(){
//        System.out.println("how many kgs your package is? ");
//        Scanner in=new Scanner(System.in);
//        double weight=in.nextDouble();
//        if(weight<2.00) System.out.println("shipping cost is: $5.00");
//        if(weight>=2.00&& weight<10.00) System.out.println("shipping cost is: $10.00");
//        if(weight>10.00){
//            double cost=10.00+((weight-10)*2.00);
//            System.out.println("shipping cost is:$"+cost);
//        }
//    }
//}

//p7
//import java.util.Scanner;
//public class lab2{
//    public static void main(){
//        int pin=1234;
//        for (int i = 1; i <=3; i++) {
//            System.out.println("enter pin: ");
//            Scanner in=new Scanner(System.in) ;
//            int entered=in.nextInt();
//            if(entered==pin) System.out.println("access granted");
//            else  {
//                System.out.println("try again ");
//            }
//            if(i==3) System.out.println("account locked!");
//        }
//    }
//}


//[10
//import java.util.Scanner;
//public class lab2{
//    public static void main(){
//        double balance=1000;
//        System.out.println("enter the number of years: ");
//        Scanner in=new Scanner(System.in);
//        int years=in.nextInt();
//        for (int i = 1; i <=years ; i++) {
//            balance=balance+((balance/100)*5);
//            System.out.println("year "+i+" $"+balance);
//        }
//    }
//}

