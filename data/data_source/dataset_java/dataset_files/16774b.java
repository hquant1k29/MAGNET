public class GPTCloneBench  {

public ZonedDateTime parseToZonedDateTime (String date, String dateFormat)  {
	
    DateTimeFormatter formatter = DateTimeFormatter.ofPattern(dateFormat, Locale.US);
		
    return LocalDateTime.parse(date, formatter).atZone(ZoneId.systemDefault());
		

	}


}