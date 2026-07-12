public class GPTCloneBench  {

public static void main (String [] args)  {
	
    int a = 150, b = 1500, c = 15000, d = b, e = a, f;
		
    Random randomValue = new Random();
		
    for(int i = 0;
		 i < c;
		 i++) {
		
        f = a + (int)(Math.random() * b);
			
        if (f<a || f>b) System.err.println ("Number Out of Range :" + f);
			
        else System.out.println(f);
			
        d = Math.min(f, d);
			 e = Math.max(f, e);
			
    
		}
    System.out.println("Generated "+ c +" numbers from "+ d +" to "+ e);
		

	}


}