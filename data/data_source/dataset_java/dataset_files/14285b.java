public class GPTCloneBench  {

 public String getString()  {
	
    StringBuilder msg = new StringBuilder();
		
    String read = inputGenerator.getMessage();
		
    while (read.toLowerCase().startsWith("hi"))  {
		
        msg.append("\t" + read);
			
        read = inputGenerator.getMessage();
			
    
		}
    return msg.toString();
		

	}


}