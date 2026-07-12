public class GPTCloneBench  {

public String getNextMonth (boolean maxDate)  {
	
    Period oneMonth = Period.ofMonths(1);
		
    LocalDate localDate = LocalDate.now().plus(oneMonth);
		
    if(maxDate)
        localDate = localDate.with(TemporalAdjusters.lastDayOfMonth());
		
    return DateTimeFormatter.ofPattern("yyyy-MM-dd").format(localDate);
		

	}


}