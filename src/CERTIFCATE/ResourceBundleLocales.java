package CERTIFCATE;

import java.text.MessageFormat;
import java.text.NumberFormat;
import java.util.Locale;
import java.util.ResourceBundle;

public class ResourceBundleLocales {

    public static void main(String[] args) {
        Locale locale = new Locale("en"); // Try with Locale.ENGLISH too
        ResourceBundle bundle = ResourceBundle.getBundle("messages", locale);

        String user = bundle.getString("user");
        System.out.println(user);

        String name = "Alice";
        String greetingPattern = bundle.getString("greeting");
        String greeting = MessageFormat.format(greetingPattern, name);
        System.out.println(greeting);

        double amount = 12345.678;
        String balancePattern = bundle.getString("balance");
        String formattedBalance = MessageFormat.format(balancePattern, formatCurrency(locale, amount));
        System.out.println(formattedBalance);
    }

    private static String formatCurrency(Locale locale, double amount) {
        return NumberFormat.getCurrencyInstance(locale).format(amount);
    }
}
