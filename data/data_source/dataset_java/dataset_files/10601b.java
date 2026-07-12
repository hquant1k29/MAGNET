public class GPTCloneBench  {

public String getNextMonth (boolean maxDate)  {
	
    SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
		
    Calendar calendar = Calendar.getInstance();
		
    calendar.add(Calendar.MONTH, 1);
		
    if(maxDate) 
        calendar.set(Calendar.DAY_OF_MONTH, calendar.getActualMaximum(Calendar.DAY_OF_MONTH));
		
    Date nextMonth = calendar.getTime();
		
    return sdf.format(nextMonth);
		

	}


}