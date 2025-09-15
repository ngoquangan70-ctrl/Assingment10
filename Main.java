
package Assignmets10;


import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        BookList bl = new BookList();
        Scanner sc = new Scanner(System.in);
        int choice;

        do {
            System.out.println("===== MENU =====");
            System.out.println("1. Them TextBook");
            System.out.println("2. Them ReferenceBook");
            System.out.println("3. Cap nhat sach theo ID");
            System.out.println("4. Xoa sach theo ID");
            System.out.println("5. Tim sach theo ID");
            System.out.println("6. Xuat tat ca sach");
            System.out.println("7. Tim sach gia cao nhat");
            System.out.println("8. Dem so luong tung loai sach");
            System.out.println("0. Thoat");
            System.out.print("Chon: ");
            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1: {
                    System.out.print("Nhap ID: ");
                    String id = sc.nextLine();
                    System.out.print("Nhap tieu de: ");
                    String title = sc.nextLine();
                    System.out.print("Nhap gia goc: ");
                    double price = sc.nextDouble();
                    sc.nextLine();
                    System.out.print("Nhap mon hoc: ");
                    String subject = sc.nextLine();
                    bl.addBook(new TextBook(id, title, price, subject));
                    break;
                }
                case 2: {
                    System.out.print("Nhap ID: ");
                    String id = sc.nextLine();
                    System.out.print("Nhap tieu de: ");
                    String title = sc.nextLine();
                    System.out.print("Nhap gia goc: ");
                    double price = sc.nextDouble();
                    sc.nextLine();
                    System.out.print("Nhap nha xuat ban: ");
                    String publisher = sc.nextLine();
                    bl.addBook(new ReferenceBook(id, title, price, publisher));
                    break;
                }
                case 3:
                    System.out.print("Nhap ID can cap nhat: ");
                    String idUpdate = sc.nextLine();
                    bl.updateBookById(idUpdate);
                    break;
                case 4:
                    System.out.print("Nhap ID can xoa: ");
                    String idDelete = sc.nextLine();
                    bl.deleteBookById(idDelete);
                    break;
                case 5:
                    System.out.print("Nhap ID can tim: ");
                    String idFind = sc.nextLine();
                    Book found = bl.findBookById(idFind);
                    if (found != null) found.displayDetails();
                    else System.out.println("Khong tim thay!");
                    break;
                case 6:
                    bl.displayAllBooks();
                    break;
                case 7:
                    Book max = bl.findMostExpensiveBook();
                    if (max != null) {
                        System.out.println("Sach gia cao nhat:");
                        max.displayDetails();
                    } else System.out.println("Danh sach rong!");
                    break;
                case 8:
                    bl.countBooks();
                    break;
                case 0:
                    System.out.println("Thoat chuong trinh!");
                    break;
                default:
                    System.out.println("Lua chon khong hop le!");
            }

        } while (choice != 0);
    }
}
