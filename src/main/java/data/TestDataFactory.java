package data;

public class TestDataFactory {

    public static UserData getDefaultUser() {
        UserData u = new UserData();

        String unique = String.valueOf(System.currentTimeMillis() % 100000);

        u.name = "Jan";
        u.lastName = "Kowalski";
        u.email = "jan.kowalski+" + unique + "@example.com";
        u.password = "Passw0rd!";

        u.birthDay = 6;
        u.birthMonth = 10;
        u.birthYear = 1990;

        u.address = "Polna 5";
        u.country = "Canada";
        u.state = "Ontario";
        u.city = "Toronto";
        u.zipcode = "00-123";
        u.mobile = "123456789";

        return u;
    }
}
