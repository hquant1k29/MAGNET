public class GPTCloneBench  {

 public String getNextMonth (boolean maxDate)  {
	
    Calendar cal = Calendar.getInstance();
		
    cal.set(year, monthNo + 1, 1);
		
    if (maxDate)  {
		
        int maxD = cal.getActualMaximum (Calendar.DAY_OF_MONTH);
			
        cal.set (Calendar.DAY_OF_MONTH, maxD);
			
    
		} else  {
		 
        cal.set(Calendar.DAY_OF_MONTH, day);
			
    
		}
    SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
		
    return sdf.format(cal.getTime());
		

	}


}