public class GPTCloneBench  {

 public static Date addBusinessDays (Date date, int days)  {
	
    DateTime result = new DateTime (date);
		
    int numOfDays = 0;
		
    while (numOfDays < days)  {
		
        if (isWeekEnd (result))  {
			
            result = getPreviousBusinessDate (result);
				
            continue;
				
        
			}
        numOfDays++;
			
        result = result.plusDays (1);
			
    
		}
    return result.toDate ();
		

	}


}