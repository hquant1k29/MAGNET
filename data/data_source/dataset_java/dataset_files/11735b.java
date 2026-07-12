public class GPTCloneBench  {

public String getNextMonth (boolean maxDate)  {
	
    java.time.LocalDate currentDate = java.time.LocalDate.now();
		
    java.time.LocalDate nextMonth = currentDate.plusMonths(1);
		
    if(maxDate)
        nextMonth = nextMonth.withDayOfMonth(nextMonth.lengthOfMonth());
		
    return nextMonth.toString();
		

	}


}