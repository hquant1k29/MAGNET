public class GPTCloneBench  {

 public void run ()  {
	
	  try  {
		
	      int counter = 0;
			
	      while (counter < 2)  {
			
		  String msg = String.format("toe number %s", counter+1);
				
		  System.out.println(msg);
				
		  counter++;
				
	      
			}
	  
		} catch (Exception e)  {
		
	      e.getStackTrace();
			
	  
		}

	}


}