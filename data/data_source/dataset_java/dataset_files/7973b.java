public class GPTCloneBench  {

 public static Date addBusinessDays (Date date, int days)  {
	
    DateTime result = new DateTime (date);
		
    for (int i = 0;
		 i < days;
		 i++)  {
		
        result = result.plusDays (1);
			
        if (isWeekEnd (result))  {
			
            result = getPreviousBusinessDate (result);
				
        
			}
    
		}
    return result.toDate ();
		

	}


}