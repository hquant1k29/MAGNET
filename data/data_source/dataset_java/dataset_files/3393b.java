public class GPTCloneBench  {

 private static boolean hasDateExpired (int days, java.util.Date savedDate) throws ParseException  {
	
    SimpleDateFormat localFormat = new SimpleDateFormat ("yyyy-MMM-dd HH:mm:ss");
		
    SimpleDateFormat utcFormat = new SimpleDateFormat ("yyyy-MMM-dd HH:mm:ss");
		
    utcFormat.setTimeZone(TimeZone.getTimeZone ("UTC"));
		    Date dateTimeLocal = localFormat.parse (localFormat.format (savedDate));
		
    Date dateTimeUtc = utcFormat.parse (utcFormat.format (new Date ()));
		    long expireTime = dateTimeLocal.getTime() + (DAY_IN_MS * days);
		
    Date expirationDate = new Date(expireTime);
		    System.out.println ("savedDate \t\t" + savedDate + "\nexpiresDate \t" + expirationDate);
		
    return savedDate.before (expiresDate);
		

	}


}