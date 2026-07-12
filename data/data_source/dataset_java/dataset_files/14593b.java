public class GPTCloneBench  {

 private static boolean hasDateExpired (int days, java.util.Date savedDate) throws ParseException  {
	
    String patternLocal = "yyyy-MMM-dd HH:mm:ss";
		
    String patternUtc = "yyyy-MMM-dd HH:mm:ss";
		
    SimpleDateFormat localFormat = new SimpleDateFormat(patternLocal);
		
    SimpleDateFormat utcFormat = new SimpleDateFormat(patternUtc);
		
    utcFormat.setTimeZone(TimeZone.getTimeZone("UTC"));
		    Date localDate = localFormat.parse(localFormat.format(savedDate));
		
    Date utcDate = utcFormat.parse(utcFormat.format(new Date()));
		
    long expireLength = DAY_IN_MS * days;
		
    Date expirationDate = new Date(utcDate.getTime() + expireLength);
		
    System.out.println("savedDate \t\t" + savedDate + "\nexpiresDate \t" + expirationDate);
		
    return savedDate.before(expirationDate);
		

	}


}