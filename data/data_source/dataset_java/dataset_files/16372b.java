public class GPTCloneBench  {

 static boolean unsignedMultiplyOverflows (final long a, final long b)  {
	
	if (a == 0L || b == 0L)
	    return false;
			long doubleA = a * 2;
		
	long doubleB = b * 2;
			if (doubleA > 0 && doubleB > 0)
	    return false;
		
	 
	if (doubleA < 0 && doubleB < 0)
	    return false;
		
	 
	if (doubleA > 0 && doubleB < 0)
	    return a > Long.MAX_VALUE/2 || b > Long.MAX_VALUE/2;
		
	 
	if (doubleA < 0 && doubleB > 0)
	    return a < Long.MIN_VALUE/2 || b < Long.MIN_VALUE/2;
		

	}


}