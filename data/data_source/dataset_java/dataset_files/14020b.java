public class GPTCloneBench  {

public static void main (String[] args)  {
	
    String[] symbols =  {
		"A", "B", "C", "D"
		};
    for (int i = 1;
		 i < 16;
		 i++)  {
		
        for (int j = 0;
			 j < symbols.length;
			 j++)  {
			
            if ((i & (int) Math.pow(2, j)) > 0) System.out.print(symbols[j]);
				
        
			}
        System.out.println();
			
    
		}

	}


}