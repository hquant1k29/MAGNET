public class GPTCloneBench  {

public static Date addBusinessDays(Date date, int days)  {
	
        LocalDateTime localDateTime = LocalDateTime.ofInstant(date.toInstant(), ZoneId.systemDefault());
		
        int addedDays = 0;
		
        while (addedDays < days)  {
		
            localDateTime = localDateTime.plusDays(1);
			
            if (!(localDateTime.getDayOfWeek() == DayOfWeek.SATURDAY || localDateTime.getDayOfWeek() == DayOfWeek.SUNDAY))  {
			
                ++addedDays;
				
            
			}
        
		}
        return Date.from(localDateTime.atZone(ZoneId.systemDefault()).toInstant());
		

	}


}