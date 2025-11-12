class pizza1{
    private String size;
    private int cheeseToppings;
    private int pepperonitoppings;
    private int hamToppings;

    public pizza1(String size, int cheeseToppings, int pepperonitoppings, int hamToppings) {
        this.size = size;
        this.cheeseToppings = cheeseToppings;
        this.pepperonitoppings = pepperonitoppings;
        this.hamToppings = hamToppings;
    }

    public String getSize() {
        return size;
    }
    public void setSize(String size) {
        this.size = size;
    }
    public int getCheeseToppings() {
        return cheeseToppings;
    }
    public void setCheeseToppings(int cheeseToppings) {
        this.cheeseToppings = cheeseToppings;
    }
    public int getPepperonitoppings() {
        return pepperonitoppings;
    }
    public void setPepperonitoppings(int pepperonitoppings) {
        this.pepperonitoppings = pepperonitoppings;
    }
    public int getHamToppings() {
        return hamToppings;
    }
    public void setHamToppings(int hamToppings) {
        this.hamToppings = hamToppings;
    }
    
public double calcCost(){
    int totalTopping=cheeseToppings+pepperonitoppings+hamToppings;
    double cost=0;
    switch(size){
        case "small":cost = 10+2*totalTopping;break;
        case "medium":cost = 12+2*totalTopping;break;
        case "large":cost = 14+2*totalTopping;break;
    }
    return cost;
}

 public String getDescription(){
        return "Size:"+size+"\nNumber of cheese toppings: "+cheeseToppings+"\nNumber of pepperoni toppings:"+pepperonitoppings+"\nNumber of ham toppings:"+hamToppings+"\nCost:$"+calcCost();
    }
}

class PizzaOrder{
    private pizza1 pizza11;
    private pizza1 pizza12;
    private pizza1 pizza13;
    public void setPizza11(pizza1 pizza11) {
        this.pizza11 = pizza11;
    }
    public void setPizza12(pizza1 pizza12) {
        this.pizza12 = pizza12;
    }
    public void setPizza13(pizza1 pizza13) {
        this.pizza13 = pizza13;
    }

    public double calcTotal(){
        double totalCost=0;
        if(pizza11!=null){
            totalCost+=pizza11.calcCost();
        }
        if(pizza12!=null){
            totalCost+=pizza12.calcCost();
        }
        if(pizza13!=null){
            totalCost+=pizza13.calcCost();
        }
        return totalCost;
    }
}
public class Pizza {
    
}
