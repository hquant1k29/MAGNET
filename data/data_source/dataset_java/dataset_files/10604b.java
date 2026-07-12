public class GPTCloneBench  {

static void stars()  {
	
    final int MAX_WIDTH = 7;
		
    for (int i = 0;
		 i < 7;
		 ++i)  {
		
        int width = (i < 3) ? MAX_WIDTH - i * 2 : (i > 3) ? (i - 3) * 2 + 1 : 1;
			
        System.out.println(" ".repeat((MAX_WIDTH - width) / 2) + "*".repeat(width) + " ".repeat((MAX_WIDTH - width) / 2));
			
    
		}

	}


}