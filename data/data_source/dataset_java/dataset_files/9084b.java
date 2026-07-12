public class GPTCloneBench  {

 public static void print (Object...toPrint)  {
	
    for (Object item : toPrint)  {
		
        if (item.getClass () == String [].class)  {
			
            System.out.println (Arrays.toString ((String []) item));
				
        
			} else if (item.getClass () == Float [].class)  {
			
            System.out.println (Arrays.toString ((Float []) item));
				
        
			} else if (item instanceof Object [])  {
			
            System.out.println (Arrays.toString ((Object []) item));
				
        
			} else  {
			
            System.out.println (item);
				
        
			}
    
		}

	}


}