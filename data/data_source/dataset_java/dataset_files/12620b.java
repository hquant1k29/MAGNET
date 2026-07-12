public class Main  {

    public static void main(String[] args)  {
	
        int size = 'z' - 'a' + 1;
		
        List<String> words = new ArrayList<>(Math.multiplyExact(size, Math.multiplyExact(size, Math.multiplyExact(size, size))));
		
        for (int i = 0;
		 i < size;
		 i++)  {
		
            for (int j = 0;
			 j < size;
			 j++)  {
			
                for (int k = 0;
				 k < size;
				 k++)  {
				
                    for (int l = 0;
					 l < size;
					 l++)  {
					
                        words.add(String.format("%c%c%c%c", 'a' + i, 'a' + j, 'a' + k, 'a' + l));
						
                    
					}
                
				}
            
			}
        
		}
        System.out.println(words.size());
		
    
	}

}
