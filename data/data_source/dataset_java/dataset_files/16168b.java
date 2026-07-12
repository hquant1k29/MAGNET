public class GPTCloneBench  {

public ZonedDateTime parseToZonedDateTime (String date, String dateFormat)  {
	
    return ZonedDateTime.parse(date, DateTimeFormatter.ofPattern (dateFormat).withZone(ZoneOffset.UTC));
		

	}


}