public class GPTCloneBench  {

 private String join (String [] input, String delimiter)  {
	
    String output = "";
		
    for (String value : input)  {
		
        output += value;
			
        output += delimiter;
			
    
		}
    return output.substring(0,output.length() - delimiter.length());
		

	} 


}