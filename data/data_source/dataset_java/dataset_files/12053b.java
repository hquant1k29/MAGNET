public class GPTCloneBench  {

static void stars()  {
	
    final int MAX_WIDTH = 7;
		
    for (int i = 0, width = MAX_WIDTH;
		 i < 7;
		 i++)  {
		
        int spaces = (MAX_WIDTH - width) / 2;
			
        System.out.print(" ".repeat(spaces) + "*".repeat(width) + " ".repeat(spaces));
			
        width = (i < 3) ? width - 2 : (i == 3) ? 1 : width + 2;
			
        System.out.println();
			
    
		}

	}


}