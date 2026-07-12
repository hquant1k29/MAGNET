public class GPTCloneBench  {

public static Date addBusinessDays(Date date, int days) {
	
    LocalDate localDate = date.toInstant().atZone(ZoneId.systemDefault()).toLocalDate();
		
    while(days > 0) {
		
        localDate = localDate.plusDays(1);
			
        boolean isWeekEnd = localDate.getDayOfWeek().equals(DayOfWeek.SATURDAY) || localDate.getDayOfWeek().equals(DayOfWeek.SUNDAY);
			
        if(!isWeekEnd) {
			
            --days;
				
        
			}
    
		}
    return java.sql.Date.valueOf(localDate);
		

	}


}