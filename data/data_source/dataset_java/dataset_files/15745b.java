public class GPTCloneBench  {

public static String [] tokenizer (String text, String [] delims)  {
	
    for (String delim : delims)  {
		
        text = text.replace(delim, " " + delim + " ");
			
    
		}
    return text.split(" ");
		

	}


}