package university;

public class Course {
    private String name;
    private int credits;
    private double price;
    private boolean active;

    public Course(){

    }
    public Course(String name,int credits,double price,boolean active){
        this.name = name;
        this.credits = credits;
        this.price = price;
        this.active = active;
    }
    public void setName(String name) {
        this.name = name;
    }
    public String getName() {
        return this.name;
    }
    public void setCredits(int credits) {
        if (credits > 0) {
            this.credits = credits;
        }
    }
    public int getCredits() {
        return this.credits;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public double getPrice() {
        return this.price;
    }
    public void setActive(boolean active) {
        this.active = active;
    }

    public boolean getActive() {
        return this.active;
    }
    public double getPricePerCredit() {
        if (credits > 0) {
            return price / credits;
        }
        return 0;
    }

    public void changePrice(double newPrice) {
        if (newPrice >= 0) {
            this.price = newPrice;
        }
    }



}
