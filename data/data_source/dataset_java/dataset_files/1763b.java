public class GPTCloneBench  {

 public ZonedDateTime parseToZonedDateTime (String date, String dateFormat)  {
			
    DateTimeFormatter formatter = DateTimeFormatter.ofPattern (dateFormat);
				
    ZonedDateTime zonedDateTime = null;
				
    try  {
				
        zonedDateTime = ZonedDateTime.parse (date, formatter, ZoneId.of("Asia/Kuala_Lumpur"));
					
    
		} catch (DateTimeException e)  {
				
        LocalDateTime localDateTime = LocalDateTime.parse (date, formatter);
					
        zonedDateTime = localDateTime.atZone (ZoneOffset.ofHours(8));
					
    
		}		
    return zonedDateTime;
				

	}


}