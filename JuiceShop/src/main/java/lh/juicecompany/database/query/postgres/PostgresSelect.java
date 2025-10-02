package lh.juicecompany.database.query.postgres;

public class PostgresSelect {

    public static String getFemaleFirstName() {
        return "SELECT first_name FROM female_first_name ORDER BY RANDOM() FETCH FIRST ROWS ONLY;";
    }

    public static String getFemaleLastName() {
        return "SELECT last_name FROM female_last_name ORDER BY RANDOM() FETCH FIRST ROWS ONLY;";
    }

    public static String getMaleFirstName() {
        return "SELECT first_name FROM male_first_name ORDER BY RANDOM() FETCH FIRST ROWS ONLY;";
    }

    public static String getMaleLastName() {
        return "SELECT last_name FROM male_last_name ORDER BY RANDOM() FETCH FIRST ROWS ONLY;";
    }
}
