public class GPTCloneBench  {

static void stars()  {
	
    final int MAX_WIDTH = 7;
		
    for (int i = 0;
		 i < MAX_WIDTH;
		 i++)  {
		
        StringBuilder sb = new StringBuilder();
			
        int width = (i < 3) ? MAX_WIDTH - i * 2 : (i > 3) ? (i - 3) * 2 + 1 : 1;
			
        for (int j = 0;
			 j < (MAX_WIDTH - width) / 2;
			 j++)
            sb.append(" ");
			
        for (int j = 0;
			 j < width;
			 j++)
            sb.append("*");
			
        for (int j = 0;
			 j < (MAX_WIDTH - width) / 2;
			 j++)
            sb.append(" ");
			
        System.out.println(sb.toString());
			
    
		}

	}


}