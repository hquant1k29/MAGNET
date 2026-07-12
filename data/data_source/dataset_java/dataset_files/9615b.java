public class GPTCloneBench  {

public static void main (String [] args)  {
	 
    for (int j = 1;
		
    j < 16;
		 ++ j)  {
		
        if ((j % 4) < 1) System.out.print ("A");
			
        if ((j % 8) < 3) System.out.print ("B");
			
        if ((j % 16) < 7) System.out.print ("C");
			
        if ((j % 32) < 15) System.out.print ("D");
			
        System.out.println ("");
			
    
		}

	}


}