
package Assignmets10;


    public class TextBook extends Book {
    private String subject;

    public TextBook() {}

    public TextBook(String id, String title, double basePrice, String subject) {
        super(id, title, basePrice);
        this.subject = subject;
    }

    public String getSubject() { return subject; }
    public void setSubject(String subject) { this.subject = subject; }

    @Override
    public void displayDetails() {
        super.displayDetails();
        System.out.println("Mon hoc: " + subject);
        System.out.println("Gia ban: " + calculatePrice());
    }

    @Override
    public double calculatePrice() {
        return basePrice * 1.1; // +10%
    }
}


