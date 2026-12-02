package Exercises.quanlydanhsach.controler;

import Exercises.quanlydanhsach.repostory.ReferenceBookRepository;
import Exercises.quanlydanhsach.repostory.TextBookRepository;
import Exercises.quanlydanhsach.service.ReferenceBookService;
import Exercises.quanlydanhsach.service.TextBookService;
import Exercises.quanlydanhsach.view.ReferenceBookView;
import Exercises.quanlydanhsach.view.TextBookView;

import java.util.Scanner;

public class MainBook {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        TextBookView textBookView = new TextBookView(new TextBookService(new TextBookRepository()));
        ReferenceBookView referenceBookView = new ReferenceBookView(new ReferenceBookService(new ReferenceBookRepository()));
        boolean check = true;
        while (check) {
            System.out.println("----QUAN LY SACH----" +
                    "\n1.Quan ly Sach Giao Khoa" +
                    "\n2.Quan ly Sach Tham Khao" +
                    "\n0.Thoat");
            System.out.print("Lua chon: ");
            String input = sc.nextLine().trim();
            switch (input) {
                case "1":
                    textBookView.showMenu();
                    break;
                case "2":
                    referenceBookView.showMenu();
                    break;
                case "0":
                    check = false;
                    break;
                default:
                    System.out.println("Lua chon khong hop le!");
            }
        }
        System.out.println("----KET THUC CHUONG TRINH----");
    }
}

