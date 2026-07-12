public class GPTCloneBench  {

public static void main (String [] args)  {
	
    int a = 350, b = 3590, c = 35500, min = b, max = a;
		
    Random random = new Random();
		
    for (int i = 0;
		 i < c;
		 i++)  {
		
        int next = a + (int)(Math.random() * b);
			
        if (next < a || next > b) System.err.println ("Number out of Range :" + next);
			
        else System.out.println(next);
			
        min = Math.min(min, next);
			 max = Math.max(max, next);
			
    
		}
    System.out.printf("Gererated %d numbers from %d to %d%n", c, min, max);
		

	}


}