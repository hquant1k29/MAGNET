public class GPTCloneBench  {

public static void print (Object item)  {
	
    if (item.getClass () == int [].class)  {
		
        System.out.println (Arrays.toString ((int []) item));
			
    
		} else if (item.getClass () == double [].class)  {
		
        System.out.println (Arrays.toString ((double []) item));
			
    
		} else if (item instanceof Object [])  {
		
        System.out.println (Arrays.toString ((Object []) item));
			
    
		} else  {
		
        System.out.println (item);
			
    
		}

	}


}