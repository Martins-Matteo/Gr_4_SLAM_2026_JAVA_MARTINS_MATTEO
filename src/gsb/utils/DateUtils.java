
package gsb.utils;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.ResolverStyle;

/**
 * Conversion des dates entre le format saisi à l'écran (JJ/MM/AAAA)
 * et le format enregistré dans la base (AAAA-MM-JJ).
 */
public class DateUtils {

	private static final DateTimeFormatter ECRAN = DateTimeFormatter.ofPattern("dd/MM/uuuu").withResolverStyle(ResolverStyle.STRICT);
	private static final DateTimeFormatter BASE  = DateTimeFormatter.ofPattern("uuuu-MM-dd").withResolverStyle(ResolverStyle.STRICT);

	private DateUtils() {

	}

	/**
	 * @param uneDate date saisie au format JJ/MM/AAAA
	 * @return la date au format AAAA-MM-JJ, ou null si la saisie n'est pas une date valide
	 */
	public static String versFormatBase(String uneDate) {
		try {
			return LocalDate.parse(uneDate.trim(), ECRAN).format(BASE);
		} catch (Exception e) {
			return null;
		}
	}

	/**
	 * @param uneDate date au format AAAA-MM-JJ
	 * @return la date au format JJ/MM/AAAA, ou la valeur reçue si elle n'est pas convertible
	 */
	public static String versFormatEcran(String uneDate) {
		try {
			return LocalDate.parse(uneDate.trim(), BASE).format(ECRAN);
		} catch (Exception e) {
			return uneDate;
		}
	}

	/**
	 * @param uneDate date au format AAAA-MM-JJ
	 * @return true si la date est postérieure à aujourd'hui
	 */
	public static boolean estDansLeFutur(String uneDate) {
		return LocalDate.parse(uneDate, BASE).isAfter(LocalDate.now());
	}

}
