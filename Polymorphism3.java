
class Pizza{
   
    private String size;
    private int cheeseToppings;
    private int pepperoniToppings;
    private int hamToppings;

    Pizza(String size,int cheeseToppings,int pepperoniToppings,int hamToppings){
        this.size=size;
        this.cheeseToppings=cheeseToppings;
        this.pepperoniToppings=pepperoniToppings;
        this.hamToppings=hamToppings;
    }
    public String getSize(){
        return size;
    }
    public void setSize(String size){
        this.size=size;
    }
    public int getCheeseToppings(){
        return cheeseToppings;
    }
    public void setCheeseToppings(int cheeseToppings){
        this.cheeseToppings=cheeseToppings;
    }
    public int getPepperoniToppings(){
        return pepperoniToppings;
    }
    public void setPepperoniTopping(int pepperoniToppings){
        this.pepperoniToppings=pepperoniToppings;
    }
    public int getHamToppings(){
        return hamToppings;
    }
    public void setHamToppings(int hamToppings){
        this.hamToppings=hamToppings;
    }

    public double calcCost(){
        int totalTopping = cheeseToppings+pepperoniToppings+hamToppings;
        double cost = 0;
        switch(size){
            case "small": cost=10+2*(totalTopping);break;
            case "medium": cost=12+2*(totalTopping);break;
            case "large": cost=14+2*(totalTopping);break;
        }
        return cost;
    }

    public String getDescription(){
        return "Size:"+size+"\nNumber of cheese toppings: "+cheeseToppings+"\nNumber of pepperoni toppings:"+pepperoniToppings+"\nNumber of ham toppings:"+hamToppings+"\nCost:$"+calcCost();
    }
}
    class PizzaOrder{
        private Pizza pizza1;
        private Pizza pizza2;
        private Pizza pizza3;

        public void setPizza1(Pizza pizza1){
            this.pizza1=pizza1;
        }
        public void setPizza2(Pizza pizza2){
            this.pizza2=pizza2;
        }
        public void setPizza3(Pizza pizza3){
            this.pizza3=pizza3;
        }
    public double calcTotal(){
        double totalCost=0;
        if(pizza1!=null){
            totalCost+=pizza1.calcCost();
        }
        if(pizza2!=null){
            totalCost+=pizza2.calcCost();
        }
        if(pizza3!=null){
            totalCost+=pizza3.calcCost();
        }
        return totalCost;
    }
}

public class Polymorphism3 {
    public static void main(String[] args) {
        Pizza pizza1=new Pizza("large",1,2,3);
        Pizza pizza2=new Pizza("small",1,2,3);
        Pizza pizza3=new Pizza("medium",1,2,3);
        System.out.println(pizza1.getDescription());
        System.out.println(pizza2.getDescription());
        System.out.println(pizza3.getDescription());

        PizzaOrder order = new PizzaOrder();
        order.setPizza1(pizza1);
        order.setPizza2(pizza2);
        order.setPizza3(pizza3);
        System.out.println("\nTotal cost:$"+order.calcTotal());
    }
}
