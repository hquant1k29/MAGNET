public class GPTCloneBench  {

 
public static boolean isPerfectSquare (long n)  {
	
    if (n < 0)  {
		
        return false;
			
    
		} else  {
		
        short[] good3109 =  {
			 - 128, - 127, - 124, - 119, - 112, - 111, - 103, - 95, - 92, - 87, - 79, - 71, - 64, - 63, -60, - 55, - 47, - 39, - 31, - 28, - 23, - 15, - 7, 0, 1, 4, 9, 16, 17,25, 33, 36, 41, 49, 57, 64, 65, 68, 73, 81, 89, 97, 100, 105, 113, 121 
			}; 
        for (int i = 0;
			 i < good3109.length;
			 i++)  {
			 
            if (n == good3109[i])  {
				
                long r = round (Math.sqrt (n));
					
                return r * r == n;
					
            
				}
        
			}
        return false;
			
    
		}

	}


}