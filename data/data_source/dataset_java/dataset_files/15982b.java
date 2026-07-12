public class GPTCloneBench  {

public String getNextMonth (boolean maxDate)  {
	
    ZonedDateTime zdt = ZonedDateTime.now();
		
    zdt = zdt.plusMonths(1);
		
    if(maxDate)
        zdt = zdt.with(TemporalAdjusters.lastDayOfMonth());
		
    DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");
		
    return zdt.format(formatter);
		

	}


}