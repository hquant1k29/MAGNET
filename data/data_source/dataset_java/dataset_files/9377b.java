public class GPTCloneBench  {

public ZonedDateTime parseToZonedDateTime (String date, String dateFormat)  {
	
    SimpleDateFormat format = new SimpleDateFormat(dateFormat);
		
    ZonedDateTime zonedDateTime = null;
		
    try  {
		
        Date parsedDate = format.parse(date);
			
        zonedDateTime = ZonedDateTime.ofInstant(parsedDate.toInstant(), ZoneId.systemDefault());
			
    
		} catch (ParseException e)  {
		
        // handle the exception 
    
		}
    return zonedDateTime;
		

	}


}