public class GPTCloneBench  {

public String getNextMonth (boolean maxDate)  {
	
    Calendar cal = Calendar.getInstance();
		
    cal.add(Calendar.MONTH, 1);
		
    String dateStr;
		
    if(maxDate)  {
		
        cal.set(Calendar.DAY_OF_MONTH, cal.getActualMaximum(Calendar.DAY_OF_MONTH));
			
        dateStr = new SimpleDateFormat("yyyy-MM-dd").format(cal.getTime());
			
    
		} else  {
		
        dateStr = new SimpleDateFormat("yyyy-MM-dd").format(cal.getTime());
			
    
		}
    return dateStr;
		

	}


}