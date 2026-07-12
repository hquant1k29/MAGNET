public class GPTCloneBench  {

public String getNextMonth (boolean maxDate)  {
	
    DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");
		
    LocalDate date = LocalDate.now();
		
    int day = maxDate ? date.plusMonths(1).with(TemporalAdjusters.lastDayOfMonth()).getDayOfMonth(): 1;
		
    LocalDate nextMonthDate = LocalDate.of(date.getYear(), date.getMonth().plus(1), day);
		
    return formatter.format(nextMonthDate);
		

	}


}