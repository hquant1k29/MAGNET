public class GPTCloneBench  {

public String getNextMonth (boolean maxDate)  {
	
    SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
		
    Calendar cal= Calendar.getInstance();
		
    cal.add(Calendar.MONTH,1);
		
    cal.set(Calendar.DATE, maxDate ? cal.getActualMaximum(Calendar.DATE): 1);
		
    return sdf.format(cal.getTime());
		

	}


}