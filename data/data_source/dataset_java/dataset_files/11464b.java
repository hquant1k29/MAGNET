public class GPTCloneBench  {

static void stars()  {
	
    final int MAX_WIDTH = 7;
		
    for (int i = 0;
		 i < MAX_WIDTH;
		 i++)  {
		
        int width = MAX_WIDTH - 2*Math.abs(i - 3);
			
        for (int j = 0;
			 j < (MAX_WIDTH - width) / 2;
			 j++)
            System.out.print(" ");
			
        for (int j = 0;
			 j < width;
			 j++)
            System.out.print("*");
			
        System.out.println();
			
    
		}

	}


}