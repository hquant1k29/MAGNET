public class GPTCloneBench  {

public static boolean isDatePast(int days, java.util.Date savedDate) throws ParseException {
	
    LocalDate expireDate = savedDate.toInstant().atZone(ZoneId.systemDefault()).toLocalDate().plusDays(days);
		
    LocalDate now = LocalDate.now();
		
    return now.isAfter(expireDate);
		

	}


}