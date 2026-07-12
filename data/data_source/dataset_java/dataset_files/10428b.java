public class GPTCloneBench  {

 public static Date addBusinessDays (Date date, int days)  {
	
    DateTime result = new DateTime (date);
		
    int numDays = 0;
		
    while (numDays < days)  {
		
        if (isWeekEnd (result))  {
			
            result = result.plusDays (1);
				
        
			} else  {
			
            numDays++;
				
            result = result.plusDays (1);
				
        
			}
    
		}
    return result.toDate ();
		

	}


}