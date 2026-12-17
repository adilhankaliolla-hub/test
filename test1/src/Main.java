import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
       Scanner scanner = new Scanner(System.in);
       Pizza pizzaNursultan = new Pizza();
       pizzaNursultan.setName("Peperoni");
       pizzaNursultan.setPrice(2500);
        pizzaNursultan.customer="Nursultan";
        pizzaNursultan.payed=true;



       System.out.println(pizzaNursultan.getName());
       System.out.println(pizzaNursultan.getPrice());
        System.out.println(pizzaNursultan.customer);
        System.out.println(pizzaNursultan.payed);

       System.out.println("===");

       Pizza pizzaTilekshi= new Pizza("Ariva",3090,"Tilekshi",true);
        System.out.println(pizzaTilekshi.getName());
        System.out.println(pizzaTilekshi.getPrice());
        System.out.println(pizzaTilekshi.customer);
        System.out.println(pizzaTilekshi.payed);
        pizzaTilekshi.toPrepare();
        System.out.println("===");

        Pizza pizzaNurali = new Pizza("4Cheese",2100,false);
        System.out.println(pizzaNurali.getName());
        System.out.println(pizzaNurali.getPrice());
        System.out.println(pizzaNurali.customer);
        System.out.println(pizzaNurali.payed);
    }
}