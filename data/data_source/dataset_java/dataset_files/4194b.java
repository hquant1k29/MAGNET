public class GPTCloneBench  {

public ZonedDateTime parseToZonedDateTime (String date, String dateFormat)  {
	
    DateTimeFormatter formatter = DateTimeFormatter.ofPattern (dateFormat);
		
    ZonedDateTime zonedDateTime = null;
		
    try  {
		
        zonedDateTime = ZonedDateTime.parse (date, formatter);
			
    
		} catch (DateTimeException e)  {
		
        LocalDate localDate = LocalDate.parse (date, formatter);
			
        zonedDateTime = localDate.atStartOfDay (ZoneId.systemDefault ());
			
    
		}
    return zonedDateTime;
		

	}


}