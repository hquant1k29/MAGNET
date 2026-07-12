public class GPTCloneBench  {

 private static boolean hasDateExpired (int days, java.util.Date savedDate) throws ParseException  {
	
    String dateFormatUtc = "yyyy-MMM-dd HH:mm:ss";
		
    SimpleDateFormat formatter = new SimpleDateFormat(dateFormatUtc);
		
    formatter.setTimeZone(TimeZone.getTimeZone("UTC"));
		
    Date localDate = formatter.parse(formatter.format(savedDate));
		
    Date utcDate = formatter.parse(formatter.format(new Date()));
		
    long expiryTime = utcDate.getTime() + (DAY_IN_MS * days);
		
    Date expirationDate = new Date(expiryTime);
		
    System.out.println("savedDate \t\t" + savedDate + "\nexpiresDate \t" + expirationDate);
		
    return savedDate.before(expirationDate);
		

	}


}