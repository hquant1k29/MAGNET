public class GPTCloneBench  {

  public static void main(String[] args)  {
	
    char[] letters =  {
		'A', 'B', 'C', 'D'
		};
    for (int i = 0;
		 i < 16;
		 ++i)  {
		
        for (int j = 0;
			 j < 4;
			 ++j)  {
			
            if ((i & 1 << j) > 0)  {
				
                System.out.print(letters[j]);
					
            
				}
        
			}
        System.out.println("");
			
    
		}

	}


}