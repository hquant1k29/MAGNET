public class GPTCloneBench  {

 public static final int gcd(int a, int b)  {
	
        if (a == Integer.MIN_VALUE)  {
		
            if (b == Integer.MIN_VALUE) throw new IllegalArgumentException("gcd() is greater than Integer.MAX_VALUE");
			
            int x = Math.abs(b);
			
            while (x % 2 == 0)
                x /= 2;
			
            return x;
			
        
		}
        if (b == Integer.MIN_VALUE)  {
		
            int x = Math.abs(a);
			
            while (x % 2 == 0)
                x /= 2;
			
            return x;
			
        
		}
        a = Math.abs(a);
		
        b = Math.abs(b);
		
        while (b != 0)  {
		  
            int t = b;
			  
            b = a % b;
			  
            a = t;
			  
        
		}  
        return a;
		  

	}


}