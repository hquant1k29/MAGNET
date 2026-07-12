public class GPTCloneBench  {

 public static void main(String[] args)  {
	
    char[] letters =  {
		'A', 'B', 'C', 'D'
		};
    for (int i = 1;
		 i < 16;
		 ++i)  {
		
        for (int j = 0;
			 j < 16;
			 ++j)  {
			
            if ((i & j) > 0)  {
				
                System.out.print(letters[j % 4]);
					
            
				}
        
			}
        System.out.println("");
			
    
		}

	}


}