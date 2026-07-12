public class GPTCloneBench  {

public static Date addBusinessDays(Date date, int days) {
	
    GregorianCalendar cal = new GregorianCalendar();
		
    cal.setTime(date);
		
 
    for (int i=0;
		 i<days;
		)  {
		
        cal.add(Calendar.DAY_OF_MONTH, 1);
			
        if (cal.get(Calendar.DAY_OF_WEEK) != Calendar.SATURDAY && cal.get(Calendar.DAY_OF_WEEK) != Calendar.SUNDAY)  {
			
            i++;
				
        
			}
    
		}
    return cal.getTime();
		

	}


}