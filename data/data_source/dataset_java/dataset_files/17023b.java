public class GPTCloneBench  {

public static String[] tokenizer(String text, String[] delims)  {
	
    for (int i = 0;
		 i < delims.length;
		 i++)  {
		
        text = text.replace(delims[i], " " + delims[i] + " ");
			
    
		}
    return text.split("\\s+");
		

	}


}