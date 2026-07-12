public class GPTCloneBench  {

public static void print(Object... toPrint)  {
	
    for (Object item : toPrint)  {
		
        if (item.getClass().isArray())  {
			
            System.out.println(Arrays.deepToString(new Object[]  {
				item
				}));
				
        
			} else  {
			
            System.out.println(item);
				
        
			}
    
		}

	}


}