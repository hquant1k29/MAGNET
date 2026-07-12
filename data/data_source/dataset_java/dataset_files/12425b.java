public class GPTCloneBench  {

 public static final int gcd(int a, int b)  {
	
    
    if (a == Integer.MIN_VALUE)  {
		
        if (b == Integer.MIN_VALUE) throw new IllegalArgumentException ("gcd() is greater than Integer.MAX_VALUE");
			
        return (1 << Integer.numberOfTrailingZeros (Math.abs (b)));
			
    
		}
    if (b == Integer.MIN_VALUE) return 1 << Integer.numberOfTrailingZeros (Math.abs (a));
		
    a = Math.abs (a);
		
    b = Math.abs (b);
		    if (a == 0 || b == 0) return a+b;
		    int gcd = 1;
		
    for(int i=2;
		 i<=Math.min(a,b);
		i++)  {
		
        if(a%i==0 && b%i==0) gcd = i;
			
    
		}
    return gcd;
		

	}


}