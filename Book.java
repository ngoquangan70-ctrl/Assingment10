
package Assignmets10;
import java.util.Scanner;

public abstract class Book implements IBook {
    protected String id;
    protected String title;
    protected double basePrice;

    public Book() {}

    public Book(String id, String title, double basePrice) {
        this.id = id;
        this.title = title;
        this.basePrice = basePrice;
    }

    
    public String getId() { return id; }
    public void setId(String id) { this.id = id; }

    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }

    public double getBasePrice() { return basePrice; }
    public void setBasePrice(double basePrice) { this.basePrice = basePrice; }

    @Override
    public void addBook(Book book) {
        
    }

    @Override
    public boolean updateBookById(String id) {
        if (this.id.equals(id)) {
            Scanner sc = new Scanner(System.in);
            System.out.print("Nhap ten moi: ");
            this.title = sc.nextLine();
            System.out.print("Nhap gia moi: ");
            this.basePrice = sc.nextDouble();
            sc.nextLine();
            return true;
        }
        return false;
    }

    @Override
    public void displayDetails() {
        System.out.println("ID: " + id);
        System.out.println("Tieu de: " + title);
        System.out.println("Gia goc: " + basePrice);
    }

    @Override
    public abstract double calculatePrice();
}
