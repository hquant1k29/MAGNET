public class GPTCloneBench  {

 public static void main (String[ ] args)  {
	
    for (int i = 1;
		 i < 16;
		 i++)  {
		
        if ((i / 1) % 2 == 1) System.out.print ("A");
			
        if ((i / 2) % 2 == 1) System.out.print ("B");
			
        if ((i / 4) % 2 == 1) System.out.print ("C");
			
        if ((i / 8) % 2 == 1) System.out.print ("D");
			
        System.out.println ("");
				
   
		}

	}


}