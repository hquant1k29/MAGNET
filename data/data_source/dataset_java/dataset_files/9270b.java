public class GPTCloneBench  {

 public static void print (Object...toPrint)  {
	
    for (Object item : toPrint)  {
		
        if (item.getClass () == Short [].class)  {
			
            System.out.println (Arrays.toString ((Short []) item));
				
        
			} else if (item.getClass () == Character [].class)  {
			
            System.out.println (Arrays.toString ((Character []) item));
				
        
			} else if (item instanceof Object [])  {
			
            System.out.println (Arrays.toString ((Object []) item));
				
        
			} else  {
			
            System.out.println (item);
				
        
			}
    
		}

	}


}