public class GPTCloneBench  {

static void stars()  {
	
    final int MAX_WIDTH = 7;
		
    for (int i = 0;
		 i < MAX_WIDTH;
		 i++)  {
		
        int width = (i < 3) ? MAX_WIDTH - i * 2 : (i > 3) ? (i - 3) * 2 + 1 : 1;
			
        System.out.println(java.util.stream.Stream
            .of(" ".repeat((MAX_WIDTH - width) / 2), "*".repeat(width), " ".repeat((MAX_WIDTH - width) / 2))
            .reduce("", String::concat));
			
    
		}

	}


}