class Product{
    private int productId;
    private String name;
    private double price;
    private int quantity;

    Product(int productId,String name,double price,int quantity){
        this.productId=productId;
        this.name=name;
        this.price=price;
        this.quantity=quantity;
    }
    public int getId(){
        return productId;
    }
    public String getName(){
        return name;
    }
    public double getPrice(){
        return price;
    }
    public int getQuantity(){
        return quantity;
    }
    public void setId(int productId){
        this.productId=productId;
    }
    public void setName(String name){
        this.name=name;
    }
    public void setPrice(double price){
        this.price=price;
    }
    public void setQuantity(int quantity){
        this.quantity=quantity;
    }
}
    
    class ShoppingCart{
        public static void main(String[] args){
            Product p1=new Product(1,"iphone",50000,2);
            Product p2=new Product(2,"shoes",2000,3);
            p1.setQuantity(3);
            System.out.println(p1.getId());
            System.out.println(p1.getName());
            System.out.println(p1.getPrice());
            System.out.println(p1.getQuantity());
            System.out.println("................");

            System.out.println(p2.getId());
            System.out.println(p2.getName());
            System.out.println(p2.getPrice());
            System.out.println(p2.getQuantity());
        }
    }


