public class GPTCloneBench  {

public static Date addBusinessDays (Date date, int days)  {
	
    DateTime result = new DateTime (date);
		
    if (isWeekEnd (result))  {
		
        result = getPreviousBusinessDate (result);
			
    
		}
    while (days > 0)  {
		
        result = result.plusDays (1);
			
        if (!isWeekEnd (result))  {
			
            days--;
				
        
			}
    
		}
    return result.toDate ();
		

	}


}