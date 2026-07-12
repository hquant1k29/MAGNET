public class GPTCloneBench  {

static void stars()  {
	
    final int MAX_WIDTH = 7;
		
    for(int i = MAX_WIDTH - 1;
		 i >= 0;
		 --i)  {
		
        int width = (i > 3) ? MAX_WIDTH - i * 2 : (i < 3) ? (i - 3) * 2 + 1 : 1;
			
        for (int j = MAX_WIDTH;
			 j > (MAX_WIDTH - width) / 2;
			 --j)
            System.out.print(" ");
			
        for (int j = MAX_WIDTH;
			 j > width;
			 --j)
            System.out.print("*");
			
        for (int j = MAX_WIDTH;
			 j > (MAX_WIDTH - width) / 2;
			 --j)
            System.out.print(" ");
			
        System.out.println();
			
    
		}

	}


}