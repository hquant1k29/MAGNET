public class GPTCloneBench  {

public ZonedDateTime parseToZonedDateTime (String date, String dateFormat)  {
	
    DateTimeFormatter formatter = new DateTimeFormatterBuilder().appendPattern(dateFormat).toFormatter();
		
    return LocalDate.parse(date, formatter).atStartOfDay(ZoneId.systemDefault());
		

	}


}