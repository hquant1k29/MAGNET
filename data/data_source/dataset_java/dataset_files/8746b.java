public class GPTCloneBench  {

 private static boolean hasDateExpired (int days, java.util.Date savedDate) throws ParseException  {
	
    SimpleDateFormat format = new SimpleDateFormat("yyyy-MMM-dd HH:mm:ss");
		
    Date localDate = format.parse(format.format(savedDate));
		
    Date utcDate = format.parse(format.format(new Date()));
		
    long expiryTime = utcDate.getTime() + (DAY_IN_MS * days);
		
    Date expirationDate = new Date(expiryTime);
		
    System.out.println("savedDate \t\t" + savedDate + "\nexpiresDate \t" + expirationDate);
		
    return savedDate.before(expirationDate);
		

	}


}