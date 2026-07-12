public class GPTCloneBench  {

	public static String [] tokenizer (String text, String [] delims)  {
	 
	String[] tokens = new String[delims.length * 2];
		 
	int counter = 0;
		 
	for (String delim : delims)  {
		
		int i = text.indexOf(delim);
			 
		if (i>=0)  {
			
			String delimText = text.substring(0,i);
				
			tokens[counter++] = delimText;
				
			tokens[counter++] = delim;
				 
			String[] tail = tokenizer(text.substring(i+delim.length()), delims);
				 
			for (int j=0;
				 j<tail.length;
				 j++)  {
				
				tokens[counter++] = tail[j];
					
			
				}
			return tokens;
				
		
			}
	
		}
	return new String[]  {
		text
		};

	}


}