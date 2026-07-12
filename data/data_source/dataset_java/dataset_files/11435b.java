public class GPTCloneBench  {

 public String getString()  {
	
    StringBuilder msg = new StringBuilder();
		
    String read = inputGenerator.getMessage();
		
    while (read.toLowerCase().startsWith("hi"))  {
		
        msg.append(" || " + read);
			
        read = inputGenerator.getMessage();
			
    
		}
    return msg.toString();
		

	}


}