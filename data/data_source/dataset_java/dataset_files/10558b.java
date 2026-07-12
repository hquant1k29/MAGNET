public class GPTCloneBench  {

public ZonedDateTime parseToZonedDateTime (String date, String dateFormat)  {
	
    DateTimeFormatter formatter = DateTimeFormatter.ofPattern (dateFormat);
		
    try  {
		
        return ZonedDateTime.parse(date, formatter);
			
    
		} catch (DateTimeParseException e)  {
		
        return ZonedDateTime.parse(date, formatter.withZone(ZoneId.systemDefault()));
			
    
		}

	}


}