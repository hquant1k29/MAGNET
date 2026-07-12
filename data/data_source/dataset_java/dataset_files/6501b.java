public class GPTCloneBench  {

 private static boolean hasDateExpired (int days, java.util.Date savedDate) throws ParseException  {
	
    SimpleDateFormat dateFormatMain = new SimpleDateFormat("yyyy-MMM-dd HH:mm:ss");
		
    Date currentDate = dateFormatMain.parse(dateFormatMain.format(new Date()));
		
    long expiryDate = currentDate.getTime() + (DAY_IN_MS * days);
		
    Date expirationDate = new Date(expiryDate);
		
    System.out.println("savedDate \t\t" + savedDate + "\nexpiresDate \t" + expirationDate);
		
    return savedDate.before(expirationDate);
		

	}


}