public class GPTCloneBench  {

 private static boolean hasDateExpired (int days, java.util.Date savedDate) throws ParseException  {
	
    DateFormat dateFormatLocal = new SimpleDateFormat ("yyyy-MMM-dd HH:mm:ss");
		
    DateFormat dateFormatUtc = new SimpleDateFormat ("yyyy-MMM-dd HH:mm:ss");
		
    dateFormatUtc.setTimeZone (TimeZone.getTimeZone ("UTC"));
		    String dateStringLocal = dateFormatLocal.format(savedDate);
		
    Date dateTimeLocal = dateFormatLocal.parse(dateStringLocal);
		    String dateStringUtc = dateFormatUtc.format (dateTimeLocal);
		
    Date dateTimeUtc = dateFormatUtc.parse(dateStringUtc);
		    long expired = dateTimeLocal.getTime() + (DAY_IN_MS * days);
		
    Date expirationDate = new Date (expired);
		    System.out.println("savedDate \t\t" + savedDate + "\nexpiresDate \t" + expirationDate);
		
    return savedDate.before(expirationDate);
		

	}


}