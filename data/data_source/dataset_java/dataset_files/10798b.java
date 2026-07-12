public class GPTCloneBench  {

 public String getNextMonth (boolean maxDate)  {
	
    LocalDateTime dt = LocalDateTime.of(year, monthNo+1, 1, 0, 0);
		
    if(maxDate) {
		
        dt = dt.withDayOfMonth(dt.getMonth().length(Year.isLeap(dt.getYear())));
			
    
		}else {
		
        dt = dt.withDayOfMonth(day);
			
    
		}
    return dt.format(DateTimeFormatter.ofPattern("yyyy-MM-dd"));
		

	}


}