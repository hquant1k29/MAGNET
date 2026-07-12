public class GPTCloneBench  {

static void stars()  {
	
    final int MAX_WIDTH = 7;
		
    for (int i = 0, width = MAX_WIDTH;
		 i < MAX_WIDTH;
		 ++i)  {
		
        System.out.print(" ".repeat((MAX_WIDTH - width) / 2) + "*".repeat(width) + "\n");
			
        width = (i < 3) ? width - 2 : (i == 3) ? 1 : width + 2;
			
    
		}

	}


}