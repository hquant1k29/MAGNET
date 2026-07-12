public class GPTCloneBench  {

public ZonedDateTime parseToZonedDateTime (String date, String dateFormat)  {
	
    DateTimeFormatter formatter = DateTimeFormatter.ofPattern (dateFormat);
		
    return LocalDate.parse(date, formatter).atStartOfDay(ZoneId.systemDefault());
		

	}


}