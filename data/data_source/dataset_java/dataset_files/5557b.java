public class GPTCloneBench  {

static boolean unsignedMultiplyOverflows (final long a, final long b)  {
	
    if (a == 0 || b == 0)  {
		
        return false;
			
    
		}
    final byte aLastBit = (byte) (a & 1);
		
    final byte bLastBit = (byte) (b & 1);
		
    if (aLastBit == 0)  {
		
        return a * b > Long.MAX_VALUE;
			
    
		} else if (bLastBit == 0)  {
		
        return a * b > Long.MAX_VALUE;
			
    
		} else  {
		
        return (a / 2) * b > (Long.MAX_VALUE - (b / 2));
			
    
		}

	}


}