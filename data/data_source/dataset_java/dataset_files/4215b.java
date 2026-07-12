public class GPTCloneBench  {

 public ZonedDateTime parseToZonedDateTime (String date, String dateFormat)  {
			
    DateTimeFormatter formatter = DateTimeFormatter.ofPattern (dateFormat);
				
    ZonedDateTime zonedDateTime = null;
				
    try  {
				
        zonedDateTime = ZonedDateTime.parse (date, formatter, ZoneId.of("Europe/Berlin"));
			;
					
    
		} catch (DateTimeException e)  {
				
        LocalDateTime localDateTime = LocalDateTime.parse (date, formatter);
					
        zonedDateTime = localDateTime.atZone (ZoneOffset.UTC);
					
    
		}		
    return zonedDateTime;
				

	}


}