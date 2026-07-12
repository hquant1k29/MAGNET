public class GPTCloneBench  {

 public static void main (String [] args)  {
	CustomClassLoader loader = new CustomClassLoader();
		
	Class<?> c = loader.findClass("sample.Sample");
		
	try  {
		
	    Object o = c.newInstance();
			
	
		} catch (ClassNotFoundException e)  {
		
	    e.printStackTrace();
			
	
		} catch (InstantiationException e)  {
		
	    e.printStackTrace();
			
	
		} catch (IllegalAccessException e)  {
		
	   e.printStackTrace();
			
	
		}

	}


}