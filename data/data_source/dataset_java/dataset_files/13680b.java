public class GPTCloneBench  {

  static void stars()  {
		final int MAX_WIDTH = 7;
		
		
	for (int i = 0;
		 i < MAX_WIDTH;
		 i++)  {
		
		
		// Set the width
		int width;
			
		if (i < 3)  {
			
			width = MAX_WIDTH - (2 * i);
				
		
			} else if (i > 3)  {
			
			width = (2 * (i - 3)) + 1;
				
		
			} else  {
			
			width = 1;
				
		
			}
		
		// Print the stars
		for (int j = 0;
			 j < (MAX_WIDTH - width) / 2;
			 j++)  {
			
			System.out.print(" ");
				
		
			}
		for (int j = 0;
			 j < width;
			 j++)  {
			
			System.out.print("*");
				
		
			}
		for (int j = 0;
			 j < (MAX_WIDTH - width) / 2;
			 j++)  {
			
			System.out.print(" ");
				
		
			}
		
		// Print the new line
		System.out.println();
			
	
		}
	

	}


}