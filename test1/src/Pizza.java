public class Pizza {
    private String name;
    private int price;
    String customer;
     boolean payed;

    public Pizza(){

    }
    public Pizza(String name, int price, String customer,boolean payed){
        this.name=name;
        this.price =price;
        this.customer=customer;
        this.payed=true;
    }
    public Pizza(String name, int price,boolean payed){
        this.name=name;
        this.price =price;
        this.payed=payed;
        customer="unknown";
    }
    public void toPrepare(){
        System.out.println("Pizza is prepairing");
    }
    public void setName(String name){
        this.name=name;
    }
    public String getName(){
        return this.name;
    }
    public void setPrice(int price){
        this.price=price;
    }
    public int getPrice(){
        return this.price;
    }
}


