public class GPTCloneBench  {

 static boolean unsignedMultiplyOverflows (final long a, final long b)  {
	
	if (a == 0L || b == 0)
	    return false;
		
	 
	if(a > 0 && b > 0)
	    return (a > (Long.MAX_VALUE/b));
		
	else if(a < 0 && b < 0)
	    return (a < (Long.MIN_VALUE/b));
		
	else
	    return (a > (Long.MAX_VALUE/b) || b > (Long.MAX_VALUE/a));
		

	}


}