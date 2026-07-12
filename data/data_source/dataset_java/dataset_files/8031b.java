public class GPTCloneBench  {

 public static void print (Object...toPrint)  {
	
    for (Object item : toPrint)  {
		
        if (item.getClass () == float [].class)  {
			
            System.out.println (Arrays.toString ((float []) item));
				
        
			} else if (item.getClass () == long [].class)  {
			
            System.out.println (Arrays.toString ((long []) item));
				
        
			} else if (item instanceof Object [])  {
			
            System.out.println (Arrays.toString ((Object []) item));
				
        
			} else  {
			
            System.out.println (item);
				
        
			}
    
		}

	}


}