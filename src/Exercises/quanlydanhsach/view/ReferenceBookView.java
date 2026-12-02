package Exercises.quanlydanhsach.view;

import Exercises.quanlydanhsach.entity.ReferenceBook;
import Exercises.quanlydanhsach.service.IReferenceBookService;

import java.util.List;
import java.util.Scanner;

public class ReferenceBookView {

    private final Scanner sc = new Scanner(System.in);
    private final IReferenceBookService ReferenceBookService;

    public ReferenceBookView(IReferenceBookService ReferenceBookService) {
        this.ReferenceBookService = ReferenceBookService;
    }

    public void showMenu() {
        boolean check = true;
        while (check) {
            System.out.println("----QUAN LY SACH THAM KHAO----" +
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
                    List<ReferenceBook> ReferenceBooks = ReferenceBookService.getAll();
                    if (ReferenceBooks.isEmpty()) {
                        System.out.println("Danh sach trong!");
                    } else {
                        for (ReferenceBook referenceBook : ReferenceBooks) {
                            System.out.println(referenceBook);
                        }
                    }
                    break;
                }
                case 2: {
                    ReferenceBook referenceBook = inputReferenceBook();
                    if (ReferenceBookService.add(referenceBook)) {
                        System.out.println("Them thanh cong!");
                    } else {
                        System.out.println("ID da ton tai, them that bai!");
                    }
                    break;
                }
                case 3: {
                    String plate = inputId();
                    ReferenceBook found = ReferenceBookService.findById(plate);
                    if (found == null) {
                        System.out.println("Khong tim thay sach!");
                    } else {
                        System.out.println(found);
                    }
                    break;
                }
                case 4: {
                    String plate = inputId();
                    if (ReferenceBookService.removeById(plate)) {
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

    private ReferenceBook inputReferenceBook() {
        String id = inputId();

        System.out.print("Nhap ten sach: ");
        String name = sc.nextLine().trim();

        int price = inputPositiveInt("Nhap gia ban: ");
        System.out.print("Nhap chu de: ");
        String topic = sc.nextLine().trim();

        System.out.print("Nhap tac gia: ");
        String owner = sc.nextLine().trim();

        return new ReferenceBook(id, name, price, topic, owner);
    }

    private String inputId() {
        String regex = "^STK-\\d{3}$";
        while (true) {
            System.out.print("Nhap id (dinh dang STK-xxx): ");
            String id = sc.nextLine().trim();
            if (id.matches(regex)) {
                return id;
            }
            System.out.println("Sai dinh dang!");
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