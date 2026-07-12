public class GPTCloneBench  {

public String getNextMonth (boolean maxDate)  {
	
    LocalDate date = LocalDate.now();
		
    date = date.plusMonths(1);
		
    if (maxDate)
        date = date.withDayOfMonth(date.lengthOfMonth());
		
    else
        date = date.withDayOfMonth(1);
		
    return date.toString();
		

	}


}