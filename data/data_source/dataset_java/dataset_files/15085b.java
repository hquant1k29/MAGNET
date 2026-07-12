public class GPTCloneBench  {

  public static Date addBusinessDays (Date date, int days)  {
	
    Calendar cal = Calendar.getInstance ();
		
    cal.setTime (date);
		
    int num = 0;
		
    while (num<days)  {
		
        cal.add (Calendar.DATE,1);
			
        if(cal.get (Calendar.DAY_OF_WEEK) != Calendar.SATURDAY && cal.get (Calendar.DAY_OF_WEEK) != Calendar.SUNDAY)  {
			
           num ++;
				
        
			}
    
		}
    return cal.getTime ();
		

	}


}