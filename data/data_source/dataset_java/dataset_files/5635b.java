public class GPTCloneBench  {

public static void main (String [] args)  {
	
    CustomClassLoader loader = new CustomClassLoader ();
		
    try  {
		
        Class < ? > c = loader.findClass ("sample.Sample");
			
        Object o = c.newInstance ();
			
    
		} catch (ClassNotFoundException e)  {
		
        System.out.print("Class not Found");
			
    
		} catch (InstantiationException e)  {
		
        System.out.println("Error on instantiation");
			
    
		} catch (IllegalAccessException e)  {
		
        System.out.println("Illegal access detected");
			
    
		}

	}


}