public class GPTCloneBench  {

public String getNextMonth (boolean maxDate)  {
	
    SimpleDateFormat fmt = new SimpleDateFormat("yyyy-MM-dd");
		
    Date date = new Date();
		
    Calendar cal = Calendar.getInstance();
		
    cal.setTime(date);
		
    cal.add(Calendar.MONTH, 1);
		
    if(maxDate)
        cal.set(Calendar.DAY_OF_MONTH, cal.getMaximum(Calendar.DAY_OF_MONTH));
		
    return fmt.format(cal.getTime());
		

	}


}