public class GPTCloneBench  {

 
public void run()  {
	
    try  {
		
        Stream.generate(() -> "tac").limit(2).forEach(System.out::println);
			
    
		} catch (Exception e)  {
		
        e.getStackTrace();
			
    
		}

	}


}