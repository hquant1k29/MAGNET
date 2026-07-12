public class GPTCloneBench  {

public ZonedDateTime parseToZonedDateTime (String date, String dateFormat)  {
	
    DateTimeFormatter formatter = DateTimeFormatter.ofPattern (dateFormat);
		
    ZonedDateTime zonedDateTime = null;
		
    try  {
		
        zonedDateTime = ZonedDateTime.parse (date, formatter);
			
    
		} catch (DateTimeException e)  {
		
        Instant instant = Instant.parse (date, formatter);
			
        zonedDateTime =  instant.atZone (ZoneId.systemDefault ());
			
    
		}
    return zonedDateTime;
		

	}


}