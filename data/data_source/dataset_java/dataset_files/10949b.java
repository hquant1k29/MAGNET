public class GPTCloneBench  {

static void stars()  {
	
    final int MAX_WIDTH = 7;
		
    for (int i = 0;
		 i < MAX_WIDTH;
		 i++)  {
		
        int width = (i < 3) ? MAX_WIDTH - i * 2 : (i > 3) ? (i - 3) * 2 + 1 : 1;
			
        String chars = "*".repeat(width);
			
        System.out.println(String.format("%" + ((MAX_WIDTH - width)/2 + width) + "s", chars));
			
    
		}

	}


}