public class GPTCloneBench  {

public ZonedDateTime parseToZonedDateTime (String date, String dateFormat)  {
	
    DateTimeFormatter formatter = DateTimeFormatter.ofPattern (dateFormat, Locale.ENGLISH);
		
    return ZonedDateTime.parse(date, formatter);
		

	}


}