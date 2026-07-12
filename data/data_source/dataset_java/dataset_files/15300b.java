public class GPTCloneBench  {

 static boolean unsignedMultiplyOverflows (final long a, final long b)  {
		
	if (a == 0L || b == 0L)  {
		
	    return false;
			
	
		}
	long t = a * b;
		
	if (t < 0L)
	    return true;
		
	return false;
		

	}


}