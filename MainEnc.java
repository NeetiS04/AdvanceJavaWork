package Encapsulation;

import java.util.ArrayList;

class Product{
    private int Pid;
    private String ProductName;
    private double Price;
    private int Quality;
    public Product(int Pid, String ProductName, double Price, int Quality) {
        super();
        this.Pid = Pid;
        this.ProductName = ProductName;
        this.Price = Price;
        this.Quality = Quality;
    }
    public int getPid() {
        return Pid;
    }
    public void setPid(int Pid) {
        this.Pid = Pid;
    }
    public String getProductName() {
        return ProductName;
    }
    public void setProductName(String ProductName) {
        this.ProductName = ProductName;
    }
    public double getPrice() {
        return Price;
    }
    public void setPrice(double Price) {
        // this.Price = Price;
    }
    public int getQuality() {
        return Quality;
    }
    public void setQuality(int Quality) {
        this.Quality = Quality;
    }
    

}

public class MainEnc {
    public static void main(String[] args) {
        ArrayList<Product> list = new ArrayList<Product>();
        list.add(new Product(1,"Mobile", 20000,10));
        list.add(new Product(2,"Mobile", 20000,90));
        list.add(new Product(3,"Laptop", 70000,10));
        list.add(new Product(4,"Mobile", 60000,110));
        list.add(new Product(5,"Laptop", 80000,19));
        System.out.println("Product ID\tProduct Name\tPrice\t\tQuantity");
        for(Product p:list){
        String result = String.format("\t%d\t%s\t\t%f\t\t%d " ,p.getPid(), p.getProductName(), p.getPrice(), p.getQuality());
        System.out.println(result);

        }
        // Product p1 = new Product(1,"Mobile", 20000,10);
        // String result = String.format("Pid=%d, PName=%s, Price=%f, Quantity=%d, " ,p1.getPid(), p1.getProductName(), p1.getPrice(), p1.getQuality());
        // System.out.println(result);
    }
}
