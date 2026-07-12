public class GPTCloneBench  {

public ZonedDateTime parseToZonedDateTime (String date, String dateFormat)  {
	
    DateTimeFormatter formatter = DateTimeFormatter.ofPattern(dateFormat, Locale.UK);
		
    return ZonedDateTime.parse(date, formatter);
		

	}


}