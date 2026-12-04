package impresion;

import java.util.Locale;

public class FormatoDinero {
    
    public static String formatear(double valor) {
        return String.format(Locale.ROOT, "$%,.0f", valor).replace(',', '.');
    }
}
