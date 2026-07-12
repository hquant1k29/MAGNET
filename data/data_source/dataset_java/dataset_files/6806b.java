public class GPTCloneBench  {

public ZonedDateTime parseToZonedDateTime (String dateTime, String dateFormat)  {
	
    DateTimeFormatter formatter = DateTimeFormatter.ofPattern (dateFormat).withLocale(Locale.US);
		
    ZonedDateTime zdt;
		
    try  {
		
        zdt = ZonedDateTime.parse(dateTime, formatter);
			
    
		} catch (DateTimeParseException e)  {
		
        zdt = LocalDateTime.parse(dateTime, formatter).atZone(ZoneId.systemDefault());
			
    
		}
    return zdt;
		

	}


}