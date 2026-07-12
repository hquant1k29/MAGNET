public class GPTCloneBench  {

private static boolean hasDateExpired (int days, java.util.Date savedDate) throws ParseException  {
	
    SimpleDateFormat dateFormat = new SimpleDateFormat ("yyyy-MMM-dd HH:mm:ss");
		
    Date dateTimeNow = dateFormat.parse (dateFormat.format (new Date ()));
		
    long expires = dateTimeNow.getTime () + (DAY_IN_MS * days);
		
    Date expiresDate = new Date (expires);
		
    savedDate = dateFormat.parse (dateFormat.format (savedDate));
		
    System.out.println ("savedDate \t\t" + savedDate + "\nexpiresDate \t" + expiresDate);
		
    return savedDate.before (expiresDate);
		

	}


}