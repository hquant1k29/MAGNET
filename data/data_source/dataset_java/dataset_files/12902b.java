public class GPTCloneBench  {

 private static boolean hasDateExpired (int days, java.util.Date savedDate) throws ParseException  {
	
    String patternUtc = "yyyy-MMM-dd HH:mm:ss";
		
    SimpleDateFormat format = new SimpleDateFormat(patternUtc);
		
    Date localDate = format.parse(format.format(savedDate));
		
    Date utcDate = format.parse(format.format(new Date()));
		
    long expireLength = dayInMs * days;
		
    Date expirationDate = new Date(utcDate.getTime() + expireLength);
		
    System.out.println("savedDate \t\t" + savedDate + "\nexpiresDate \t" + expirationDate);
		
    return savedDate.before(expirationDate);
		 

	}


}