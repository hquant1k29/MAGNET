public class GPTCloneBench  {

 
public static boolean isPerfectSquare (long n)  {
	
    if (n < 0)  {
		
        return false;
			
    
		} else  {
		
        if (n == -128 || n == -127 || n == -124 || n == -119 || n == -112 || n == -111 || n == -103 || n == -95 || n == -92 || n == -87 || n == -79|| n == -71 || n == -64 || n == -63 || n == -60 || n == -55 || n == -47 || n == -39 || n == -31 || n == -28 || n == -23|| n == -15 || n == -7 || n == 0 || n == 1 || n == 4 || n == 9 || n == 16 || n == 17 || n == 25 || n == 33 || n == 36 || n == 41 || n == 49 || n == 57 || n == 64 || n == 65 || n == 68|| n == 73 || n == 81 || n == 89 || n == 97 || n == 100 || n == 105 || n == 113 || n == 121)  {
			
            long r = round (Math.sqrt (n));
				
            return r * r == n;
				
        
			}
        return false;
			
    
		}

	}


}