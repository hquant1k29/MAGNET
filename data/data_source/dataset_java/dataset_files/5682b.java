public class GPTCloneBench  {

public static Date addBusinessDays (Date date, int days)  {
	
    DateTime result = new DateTime (date);
		
    result = isWeekEnd (result) ? getPreviousBusinessDate (result) : result;
		
    int i = 0;
		
    while (i < days)  {
		
        if (isWeekEnd (result))  {
			
            i--;
				
        
			}
        result = result.plusDays (1);
			
        i++;
			
    
		}
    return result.toDate ();
		

	}


}