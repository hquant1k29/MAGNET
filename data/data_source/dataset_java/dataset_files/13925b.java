public class GPTCloneBench  {

 static boolean unsignedMultiplyOverflows (final long a, final long b)  {
	
	if (a == 0L || b == 0L)
	    return false;
		
	 
	if (a > 0 && b < 0)
	    return (Long.MIN_VALUE / b <= a);
			if (a < 0 && b > 0)
	    return (Long.MAX_VALUE / b <= a);
			if (a > 0 && b > 0)
	    return (a > Long.MAX_VALUE / b);
			if (a < 0 && b < 0)
	    return (a < Long.MIN_VALUE / b);
			return false;
		

	}


}