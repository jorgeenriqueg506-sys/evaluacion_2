package util;

public class ValidateUtil {

	public static final String RUC = "\\d{11}";
	
	public static final String TEXTO_30 = "[A-Za-z áéíóúÁÉÍÓÚñÑüÜ]{1,30}";
	
	public static final String TEXTO_40 = "[A-Za-z áéíóúÁÉÍÓÚñÑüÜ]{1,40}";
	
	public static final String DATE_YYYY_MM_DD = "((19|20)\\d\\d)-(0?[1-9]|1[012])-(0?[1-9]|[12][0-9]|3[01])";
	
	public static final String ENTERO_MAS_UN_DIGITO = "\\d+";

}