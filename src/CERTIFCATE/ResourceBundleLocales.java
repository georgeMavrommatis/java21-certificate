package CERTIFCATE;

import java.text.MessageFormat;
import java.text.NumberFormat;
import java.util.Locale;
import java.util.ResourceBundle;

public class ResourceBundleLocales {

    public static void main(String[] args) {
        Locale.setDefault(Locale.US);

        Locale l1 = new Locale.Builder()
                .setLanguage("en")
                .build();
        ResourceBundle bundle = ResourceBundle.getBundle("messages", l1);
        ResourceBundle bundle2 = ResourceBundle.getBundle("messages");

        String user = bundle.getString("user");
        System.out.println("user: " + user);
        System.out.println("pass: " + bundle2.getString("pass"));

        String name = "Alice";
        String greetingPattern = bundle.getString("greeting");
        String greeting = MessageFormat.format(greetingPattern, name);
        System.out.println(greeting);

        double amount = 12345.678;
        String balancePattern = bundle.getString("balance");
        String formattedBalance = MessageFormat.format(balancePattern, formatCurrency(l1, amount));
        System.out.println(formattedBalance);
    }

    private static String formatCurrency(Locale locale, double amount) {
        return NumberFormat.getCurrencyInstance(locale).format(amount);
    }
}
