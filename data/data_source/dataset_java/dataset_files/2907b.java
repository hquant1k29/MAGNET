public class GPTCloneBench  {

public static Date addBusinessDays (Date date, int days)  {
	
    DateTime result = new DateTime (date);
		
    result = isWeekEnd (result) ? getPreviousBusinessDate (result) : result;
		
    for (int i = 0;
		
    i < days;
		 i ++)  {
		
        if (isWeekEnd (result))  {
			
            i--;
				
        
			}
        result = result.plusWeeks (1);
			
        i++;
			
    
		}
    return result.toDate ();
		

	}


}