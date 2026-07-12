public class GPTCloneBench  {

 static boolean unsignedMultiplyOverflows (final long a, final long b)  {
	
	if (a == 0L || b == 0L)
	    return false;
		
	    
	if (a > 0 && b > 0)  {
		
	    if (Long.MAX_VALUE / a < b)
		return true;
			
	    else 
		return false;
			
	
		}	if (a < 0 && b < 0)  {
		
	    if (Long.MIN_VALUE / a > b)
		return true;
			
	    else 
		return false;
			
	
		}	if (a > 0 && b < 0)  {
		
	    if (Long.MIN_VALUE / b > a)
		return true;
			
	    else 
		return false;
			
	
		}	if (a < 0 && b > 0)  {
		
	    if (Long.MAX_VALUE / b < a)
		return true;
			
	    else 
		return false;
			
	
		}
	}


}