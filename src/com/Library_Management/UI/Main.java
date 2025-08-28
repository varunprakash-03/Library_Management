package com.Library_Management.UI;

import com.Library_Management.Model.LibraryModel;

import java.util.HashMap;
import java.util.Scanner;

public class Main {
    static HashMap<Integer, LibraryModel> books = new HashMap<>();
    public static void main(String[] args) {


        Scanner scan = new Scanner(System.in);
        while (true) {
            System.out.println("=======Welcome To Library Management=======");
            System.out.println("1.) Add Book\n2.) Search Book\n3.) Issue Book\n4.) Return Book\n5.) Exit");
            int choice = scan.nextInt();
            scan.nextLine();

            switch (choice) {
                case 1 -> AddBook(scan);
                case 2 -> SearchBook(scan);
                case 3 -> IssueBook(scan);
                case 4 -> ReturnBook(scan);
                case 5 -> Exit(scan);


            }

        }

    }

    private static void AddBook(Scanner scan) {

        System.out.println("Enter The Book Type (1=EBook, 2=PrintedBook");
        int type = scan.nextInt();
        scan.nextLine();

        System.out.println("Enter ID");
        int id = scan.nextInt();
        scan.nextLine();
        System.out.println("Enter Title");
        String title = scan.nextLine();
        System.out.println("Enter Author");
        String author = scan.nextLine();

        if (type == 1) {
            System.out.println("Enter The Size Of The EBook");
            double size = scan.nextDouble();
            System.out.println("Enter The Format Of The Ebook");
            String format = scan.nextLine();
            LibraryModel EBook = new LibraryModel.Ebook(id, title, author, size, format);
            if(EBook !=null) {
                books.put(id,EBook);
                System.out.println("Ebook Added SucessFully");
            }

        }


            if (type == 2) {
                System.out.println("Enter The No Of Pages In Book");
                int pages = scan.nextInt();
                System.out.println("Enter The No Of Copies ");
                int copies = scan.nextInt();
                LibraryModel PrintedBook = new LibraryModel.PrintedBook(id, title, author, pages, copies);
                if(PrintedBook !=null)
                {
                    books.put(id,PrintedBook);
                    System.out.println("Printed Book Added Sucessfully");
                }

            }


        }

            public static void SearchBook(Scanner scan)
            {
                System.out.println("Enter The Book Id To Search");
                int idToSearch = scan.nextInt();

                if (books.containsKey(idToSearch)) {
                    books.get(idToSearch).displaydetails();
                }
                else{
                    System.out.println("Book Not Found");
            }
        }

        public static void IssueBook(Scanner scan){
        System.out.println("Enter The Book Id To Issue");
        int id=scan.nextInt();

        if(books.containsKey(id)){
            books.get(id).setIssued(true);
            System.out.println("Book issued Sucessfully");
        }
        else{
            System.out.println("Book Not Found");
        }
    }

    private static void ReturnBook(Scanner scan) {
        System.out.print("Enter Book ID to Return: ");
        int id = scan.nextInt();
        if (books.containsKey(id)) {
            books.get(id).setIssued(false);
            System.out.println("Book returned successfully.");
        } else {
            System.out.println("Book not found.");
        }
    }

    public static void Exit(Scanner scan){
        System.out.println("Press Any Key To Exit");
        int n=scan.nextInt();
    }
}

