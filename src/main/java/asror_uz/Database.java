package asror_uz;

import java.sql.*;

public class Database {

    String url = "jdbc:postgresql://localhost:5432/BookShoop";
    String username = "postgres";
    String password = "root";

//  Book CRUD

    public void createBook(Book book) {
        try {
            Connection connection = DriverManager.getConnection(url, username, password);

            Statement statement = connection.createStatement();

            String query =
                    "insert into book(id, name, title, author, price, productid, count) VALUES ("
                            + book.getId() + ", '"
                            + book.getName() + "', '"
                            + book.getTitle() + "', '"
                            + book.getAuthor() + "', "
                            + book.getPrice() + ", "
                            + book.getCategoryid() + ", "
                            + book.getCount()
                            + ");";

            statement.executeUpdate(query);



            statement.execute(query);
            System.out.println(" Saqlandi ! ");

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public void readBook() {
        try {
            Connection connection = DriverManager.getConnection(url, username, password);
            Statement statement = connection.createStatement();

            String query = "select * from book";
            ResultSet resultSet = statement.executeQuery(query);

            while (resultSet.next()) {
                Long bookid = resultSet.getLong(1);
                String name = resultSet.getString(2);
                String title = resultSet.getString(3);
                String author = resultSet.getString(4);
                Double price = resultSet.getDouble(5);
                Long categoryid = resultSet.getLong(6);
                Long count = resultSet.getLong(7);


                Book book = new Book(bookid, name, title, author, price, count, categoryid);
                System.out.println(book);
            }

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public void updateBook(Book book) {
        try {
            Connection connection = DriverManager.getConnection(url, username, password);
            Statement statement = connection.createStatement();

            String query = "update users set book = '" + book.getName() +
                    "', title = '" + book.getTitle() +
                    "', author = " + book.getAuthor() +
                    " where id = " + book.getId();

            int result = statement.executeUpdate(query);

            if (result > 0) {
                System.out.println("Yangilandi!!!");
            } else {
                System.out.println("Bunday ID topilmadi!");
            }

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public void deleteBook(Long id) {
        try {
            Connection connection = DriverManager.getConnection(url, username, password);
            Statement statement = connection.createStatement();

            String query = "delete from book where id = " + id;

            int result = statement.executeUpdate(query);

            if (result > 0) {
                System.out.println("O‘chirildi!!!");
            } else {
                System.out.println("Bunday ID topilmadi!");
            }

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

//  Category CRUD

    public void createCategory(Category category){
        try {
            Connection connection = DriverManager.getConnection(url, username, password);

            Statement statement = connection.createStatement();
            String query =
                    "insert into category(id, name) values ("
                            + category.getId() + ",'" + category.getName() + "'" + ");";


            statement.execute(query);
            System.out.println(" Saqlandi ! ");

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public void readCategory(){
        try {
            Connection connection = DriverManager.getConnection(url, username, password);
            Statement statement = connection.createStatement();

            String query = "select * from category";
            ResultSet resultSet = statement.executeQuery(query);

            while (resultSet.next()) {
                Long categoryid = resultSet.getLong(1);
                String name = resultSet.getString(2);


                Category category = new Category(categoryid, name);
                System.out.println(category);
            }

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public void updateCategory(Category category){
        try {
            Connection connection = DriverManager.getConnection(url, username, password);
            Statement statement = connection.createStatement();

            String query = "update category set id = '" + category.getId() +
                    "', name = '" + category.getName() + "'";

            int result = statement.executeUpdate(query);

            if (result > 0) {
                System.out.println("Yangilandi!!!");
            } else {
                System.out.println("Bunday ID topilmadi!");
            }

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public void deleteCategory(Long id){
        try {
            Connection connection = DriverManager.getConnection(url, username, password);
            Statement statement = connection.createStatement();

            String query = "delete from category where id = " + id;

            int result = statement.executeUpdate(query);

            if (result > 0) {
                System.out.println("O‘chirildi!!!");
            } else {
                System.out.println("Bunday ID topilmadi!");
            }

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

//    Orders CRUD



//    CREATE

    public void orders(Orders orders){
        try {
            Connection connection = DriverManager.getConnection(url , username , password);
            Statement statement = connection.createStatement();

            String query = "insert into orders (id, bookid, totalprice, createddate) VALUES ("
                    + orders.getId() + ", "
                    + orders.getBookid() + ", "
                    + orders.getTotalprice() + ", '"
                    + orders.getCreateddate() + "')";


            statement.execute(query);
            System.out.println(" Saqlandi ! ");

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }



//    Read orders

    public void ReadOrders(){

        try {
            Connection connection = DriverManager.getConnection(url , username , password);
            Statement statement = connection.createStatement();

            String query = "select * from orders";
            ResultSet resultSet = statement.executeQuery(query);

            while (resultSet.next()){
                int orderid = resultSet.getInt(1);
                int orderbookid = resultSet.getInt(2);
                double totalPrice = resultSet.getDouble(3);
                String ordercreated = resultSet.getString(4);


                Orders orders = new Orders(orderid , orderbookid , totalPrice , ordercreated);
                System.out.println(orders);

            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

//    Update

    // Update orders
    public void updateOrders(Orders orders) {
        try {
            Connection connection = DriverManager.getConnection(url, username, password);
            Statement statement = connection.createStatement();

            String query = "update orders set "
                    + "bookid = " + orders.getBookid() + ", "
                    + "totalprice = " + orders.getTotalprice() + ", "
                    + "createddate = '" + orders.getCreateddate() + "' "
                    + "where id = " + orders.getId();

            int result = statement.executeUpdate(query);

            if (result > 0) {
                System.out.println(" Order yangilandi!");
            } else {
                System.out.println(" Bunday ID topilmadi!");
            }

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    // Delete orders
    public void deleteOrders(int id) {
        try {
            Connection connection = DriverManager.getConnection(url, username, password);
            Statement statement = connection.createStatement();

            String query = "delete from orders where id = " + id;

            int result = statement.executeUpdate(query);

            if (result > 0) {
                System.out.println(" Order o‘chirildi!");
            } else {
                System.out.println(" Bunday ID topilmadi!");
            }

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }



}
