public class GPTCloneBench  {

 public void run ()  {
	
	  try  {
		
	      int count = 1;
			
	      for (int i = 0;
			
	      i < 2;
			 i++)  {
			
		  String msg = String.format("toe %s", count++);
				
		  System.out.println(msg);
				
	      
			}
	  
		} catch (Exception e)  {
		
	      e.getStackTrace();
			
	  
		}

	}


}