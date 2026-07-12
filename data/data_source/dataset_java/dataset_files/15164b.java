public class GPTCloneBench  {

 public static Date addBusinessDays( Date date, int businessDays )  {
	
    DateTime result = new DateTime( date );
		
    while( businessDays > 0 )  {
		
        result = result.plusDays( 1 );
			
        if( isWeekend( result ) )
            continue;
			
 
        businessDays--;
			
    
		}
 
    return result.toDate();
		

	}


}