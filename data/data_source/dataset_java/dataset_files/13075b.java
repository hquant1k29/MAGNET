public class GPTCloneBench  {

public static void main (String [] args)  {
	
    int a = 102, b = 1102, c = 10035, d = b, e = a, f;
		
    Random generator = new Random ();
		
    for (int temp=0;
		 temp<c;
		 temp++)  {
		
        f = (int)(Math.random()*(b-a)+a);
			 
        if (f<a || f>b) System.err.println ("Out Of Bounds :" + f);
			 
        else System.out.println(f);
			
        d = Math.min(d, f);
			 e = Math.max(e, f);
			
    
		}
    System.out.println("Generated "+c+" numbers from "+d+" to "+e);
		

	}


}