public class GPTCloneBench  {

 public static void main(String[] args)  {
	
    int[] x = new int[] {
		1, 2, 4, 8
		};
    for (int i = 1;
		 i < 16;
		 i++) {
		
        String output = "";
			
        for (int j = 0;
			 j < x.length;
			 j++) {
			
            if ((i & x[j]) > 0) {
				
                if (j == 0) output+="A";
					
                else if (j == 1) output+="B";
					
                else if (j == 2) output+="C";
					
                else output+="D";
					
            
				}
        
			}
        System.out.println(output);
			
    
		}

	}


}