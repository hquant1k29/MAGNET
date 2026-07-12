public class GPTCloneBench  {

public static void print(Object... toPrint)  {
	
    for (Object item : toPrint)  {
		
        if (item instanceof Printable)  {
			
            ((Printable) item).print();
				
        
			} else  {
			
            System.out.println(item);
				
        
			}
    
		}

	}


}