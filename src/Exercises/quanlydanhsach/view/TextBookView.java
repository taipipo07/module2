package Exercises.quanlydanhsach.view;

import Exercises.quanlydanhsach.entity.TextBook;
import Exercises.quanlydanhsach.service.ITextBookService;

import java.util.List;
import java.util.Scanner;

public class TextBookView {

    private final Scanner sc = new Scanner(System.in);
    private final ITextBookService TextBookService;

    public TextBookView(ITextBookService TextBookService) {
        this.TextBookService = TextBookService;
    }
    public void showMenu() {
        boolean check = true;
        while (check) {
            System.out.println("----QUAN LY SACH GIAO KHOA----" +
                    "\n1.Danh Sach" +
                    "\n2.Them Moi" +
                    "\n3.Tim Sach" +
                    "\n4.Xoa" +
                    "\n5.Thoat");
            System.out.print("Lua chon: ");

            int choice;
            try {
                choice = Integer.parseInt(sc.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Vui long nhap so!");
                continue;
            }
            switch (choice) {
                case 1: {
                    List<TextBook> TextBooks = TextBookService.getAll();
                    if (TextBooks.isEmpty()) {
                        System.out.println("Danh sach trong!");
                    } else {
                        for (TextBook textBook : TextBooks) {
                            System.out.println(textBook);
                        }
                    }
                    break;
                }
                case 2: {
                    TextBook textBook = inputTextBook();
                    if (TextBookService.add(textBook)) {
                        System.out.println("Them thanh cong!");
                    } else {
                        System.out.println("ID da ton tai, them that bai!");
                    }
                    break;
                }
                case 3: {
                    String plate = inputId();
                    TextBook found = TextBookService.findById(plate);
                    if (found == null) {
                        System.out.println("Khong tim thay sach!");
                    } else {
                        System.out.println(found);
                    }
                    break;
                }
                case 4: {
                    String plate = inputId();
                    if (TextBookService.removeById(plate)) {
                        System.out.println("Xoa thanh cong!");
                    } else {
                        System.out.println("Khong tim thay sach de xoa!");
                    }
                    break;
                }
                case 5:
                    check = false;
                    break;
                default:
                    System.out.println("Lua chon khong hop le!");
            }
        }
        System.out.println("----KET THUC----");
    }

    private TextBook inputTextBook() {
        String id = inputId();

        System.out.print("Nhap ten sach: ");
        String name = sc.nextLine().trim();

        int price = inputPositiveInt("Nhap gia ban: ");

        System.out.print("Nhap mon hoc: ");
        String subject = sc.nextLine().trim();

        int level = inputInt("Nhap khoi: ");

        return new TextBook(id, name, price, subject,level);
    }

    private String inputId() {
        String regex = "^SGK-\\d{3}$";
        while (true) {
            System.out.print("Nhap id (dinh dang SGK-xxx): ");
            String id = sc.nextLine().trim();
            if (id.matches(regex)) {
                return id;
            }
            System.out.println("Sai dinh dang!");
        }
    }
    private int inputInt(String flag1) {
        while (true) {
            try {
                System.out.print(flag1);
                return Integer.parseInt(sc.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Vui long nhap so nguyen hop le!");
            }
        }
    }
    private int inputPositiveInt(String flag2) {
        while (true) {
            try {
                System.out.print(flag2);
                int value = Integer.parseInt(sc.nextLine().trim());
                if (value > 0) {
                    return value;
                }
                System.out.println("Gia ban phai lon hon 0. Vui long nhap lai!");
            } catch (NumberFormatException e) {
                System.out.println("Vui long nhap so nguyen hop le!");
            }
        }
    }
}