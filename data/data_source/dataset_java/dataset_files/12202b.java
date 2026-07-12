public class GPTCloneBench  {

 public static Date addBusinessDays( Date date, int businessDays )  {
	
    int daysAdded = 0;
		
    DateTime result = new DateTime( date );
		
    while( daysAdded < businessDays )  {
		
        result = result.plusDays( 1 );
			
        if( isWeekend( result ) )
            continue;
			
 
        daysAdded++;
			
    
		}
 
    return result.toDate();
		

	}


}