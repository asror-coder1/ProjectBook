package asror_uz;

import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        Scanner scannerInt = new Scanner(System.in);
        Scanner scannerString = new Scanner(System.in);
        while (true) {
            System.out.println("""
                    1. Book
                    2. Category
                    3. Order
                    """);

            int item = scannerInt.nextInt();
            switch (item) {
                case 1 -> {

                    System.out.println("""
                            1. CreateBook
                            2. ReadBook
                            3. UpdateBook
                            4. DeleteBook
                            """);


                    int books = scannerInt.nextInt();

                    switch (books) {
                        case 1 -> {
                            System.out.println(" Enter book id :");
                            Long bookid = scannerInt.nextLong();

                            System.out.println(" Enter book name : ");
                            String name = scannerString.nextLine();

                            System.out.println(" Enter book title : ");
                            String title = scannerString.nextLine();

                            System.out.println(" Enter book author : ");
                            String author = scannerString.nextLine();

                            System.out.println(" Enter book price : ");
                            Double price = scannerInt.nextDouble();

                            System.out.println(" Enter book categoryid : ");
                            Long categoryid = scannerInt.nextLong();

                            System.out.println(" Enter book count : ");
                            Long count = scannerInt.nextLong();

                            Book book = new Book(bookid, name, title, author, price, categoryid, count);
                            Database database = new Database();
                            database.createBook(book);
                        }


                        case 2 -> {
                            Database database = new Database();
                            database.readBook();

                        }


                        case 3 -> {
                            System.out.println("Qaysi ID ni yangilaysiz?");
                            long id = scannerInt.nextLong();

                            System.out.println("Yangi name:");
                            String name = scannerString.nextLine();

                            System.out.println("Yangi narx:");
                            Double price = scannerString.nextDouble();

                            System.out.println("Yangi categoryid:");
                            int categoryid = scannerString.nextInt();

                            System.out.println("Yangi count:");
                            Long count = scannerInt.nextLong();

                            System.out.println("Yangi lastname:");
                            String title = scannerString.nextLine();

                            System.out.println("Yangi author:");
                            String author = scannerInt.nextLine();

                            Book book = new Book(id, name, title, author, price, categoryid, count);
                            Database database = new Database();
                            database.updateBook(book);
                        }

                        //        4 - Delete

                        case 4 -> {
                            System.out.println("Qaysi ID ni o‘chirasiz?");
                            long id = scannerInt.nextLong();

                            Database database = new Database();
                            database.deleteBook(id);
                        }

                    }

                }
                case 2 -> {


                    System.out.println("""
                            1. CreateCategory
                            2. ReadCategory
                            3. UpdateCategory
                            4. DeleteCategory
                            """);


                    int category = scannerInt.nextInt();

                    switch (category) {
                        case 1 -> {
                            System.out.println(" Enter category id :");
                            Long categoryid = scannerInt.nextLong();

                            System.out.println(" Enter category name : ");
                            String name = scannerString.nextLine();

                            Category category1 = new Category(categoryid, name);
                            Database database = new Database();
                            database.createCategory(category1);
                        }


                        case 2 -> {
                            Database database = new Database();
                            database.readCategory();

                        }

                        case 3 -> {
                            System.out.println("Qaysi ID ni yangilaysiz?");
                            long id = scannerInt.nextLong();

                            System.out.println("Yangi name:");
                            String name = scannerString.nextLine();

                            Category category1 = new Category(id, name);
                            Database database = new Database();
                            database.updateCategory(category1);
                        }


                        case 4 -> {
                            System.out.println("Qaysi ID ni o‘chirasiz?");
                            long id = scannerInt.nextLong();

                            Database database = new Database();
                            database.deleteCategory(id);
                        }

                    }


                }
                case 3 -> {

                    System.out.println("""
                            1. CreateOrder
                            2. ReadOrder
                            3. UpdateOrder
                            4. DeleteOrder
                            """);

                    int orderMenu = scannerInt.nextInt();

                    switch (orderMenu) {

                        // CREATE
                        case 1 -> {
                            System.out.println("Enter order id:");
                            int id = scannerInt.nextInt();

                            System.out.println("Enter book id:");
                            int bookid = scannerInt.nextInt();

                            System.out.println("Enter total price:");
                            double totalprice = scannerInt.nextDouble();

                            System.out.println("Enter created date (yyyy-mm-dd):");
                            String createddate = scannerString.nextLine();

                            Orders orders = new Orders(id, bookid, totalprice, createddate);
                            Database database = new Database();
                            database.orders(orders);
                        }

                        // READ
                        case 2 -> {
                            Database database = new Database();
                            database.ReadOrders();
                        }

                        // UPDATE
                        case 3 -> {
                            System.out.println("Qaysi ID ni yangilaysiz?");
                            int id = scannerInt.nextInt();

                            System.out.println("Yangi book id:");
                            int bookid = scannerInt.nextInt();

                            System.out.println("Yangi total price:");
                            double totalprice = scannerInt.nextDouble();

                            System.out.println("Yangi created date (yyyy-mm-dd):");
                            String createddate = scannerString.nextLine();

                            Orders orders = new Orders(id, bookid, totalprice, createddate);
                            Database database = new Database();
                            database.updateOrders(orders);
                        }

                        // DELETE
                        case 4 -> {
                            System.out.println("Qaysi ID ni o‘chirasiz?");
                            int id = scannerInt.nextInt();

                            Database database = new Database();
                            database.deleteOrders(id);
                        }
                    }
                }

            }
        }


    }
}