package lh.juicecompany.database.query.mysql;

public class MySqlSelect {

    public static String getRandomProductName() {
        return "SELECT name FROM products ORDER BY RAND() LIMIT 1;";
    }

    public static String getRandomProductPrice() {
        return "SELECT price FROM products ORDER BY RAND() LIMIT 1;";
    }

    public static String getProductPriceByName(String productName) {
        return "ELECT price FROM `products` WHERE name = '" + productName + "';";
    }

}
