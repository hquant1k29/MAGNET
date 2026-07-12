public class GPTCloneBench  {

 public String getNextMonth (boolean maxDate)  {
	
	String date = "";
		
    Calendar cal = Calendar.getInstance();
		
    cal.set(year, monthNo, 1);
		
    cal.add(Calendar.MONTH, 1);
		
    if (maxDate)  {
		
		cal.set(Calendar.DAY_OF_MONTH, cal.getActualMaximum (Calendar.DAY_OF_MONTH));
			
		date = cal.get(Calendar.YEAR) + "-" + (cal.get(Calendar.MONTH) + 1) + "-" + cal.get(Calendar.DAY_OF_MONTH);
			
	
		} else  {
		
		cal.set(Calendar.DAY_OF_MONTH, day);
			
		date = cal.get(Calendar.YEAR) + "-" + (cal.get(Calendar.MONTH) + 1) + "-" + cal.get(Calendar.DAY_OF_MONTH);
			
	
		}
	cal = null;
		
	return date;
		

	}


}