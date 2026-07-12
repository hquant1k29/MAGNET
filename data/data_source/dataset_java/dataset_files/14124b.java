public class GPTCloneBench  {

 
public static boolean isPerfectSquare (long n)  {
	
    if (n < 0)  {
		
        return false;
			
    
		} else  {
		    
        long[] good4979 =  {
			 - 128L, - 127L, - 124L, - 119L, - 112L, - 111L, - 103L, - 95L, - 92L, - 87L, - 79L, - 71L, - 64L, - 63L, -60L, - 55L, - 47L, - 39L, - 31L, - 28L, - 23L, - 15L, - 7L, 0L, 1L, 4L, 9L, 16L, 17L,25L, 33L, 36L, 41L, 49L, 57L, 64L, 65L, 68L, 73L, 81L, 89L, 97L, 100L, 105L, 113L, 121L 
			}; 
        for (int i = 0;
			 i < good4979.length;
			 i++)  {
			 
            if (n == good4979[i])  {
				
                long r = round (Math.sqrt (n));
					
                return r * r == n;
					
            
				}
        
			}
        return false;
			
    
		}

	}


}