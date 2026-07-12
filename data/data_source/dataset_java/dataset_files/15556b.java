public class GPTCloneBench  {

 static boolean unsignedMultiplyOverflows (final long a, final long b)  {
	
	if (a == 0L || b == 0L)  {
		
	    return false;
			
	
		}
	 
	if (a > 0 && b > 0 && a <= Long.MAX_VALUE / b)  {
		
	    return false;
			
	
		}
	 
	if (a < 0 && b < 0 && a >= Long.MIN_VALUE / b)  {
		
	    return false;
			
	
		}
	 
	if (a > 0 && b < 0 && a >= Long.MIN_VALUE / b)  {
		
	    return false;
			
	
		}
	 
	if (a < 0 && b > 0 && a <= Long.MAX_VALUE / b)  {
		
	    return false;
			
	
		}
	return true;
		

	}


}