public class GPTCloneBench  {

public static Date addBusinessDays(Date date, int days) {
	
    LocalDate localDate = date.toInstant().atZone(ZoneId.systemDefault()).toLocalDate();
		
    while(days > 0)  {
		
        localDate = localDate.plusDays(1);
			
        if(!(localDate.getDayOfWeek() == DayOfWeek.SATURDAY || localDate.getDayOfWeek() == DayOfWeek.SUNDAY))  {
			
            days--;
				
        
			}
    
		}
    return Date.from(localDate.atStartOfDay(ZoneId.systemDefault()).toInstant());
		

	}


}