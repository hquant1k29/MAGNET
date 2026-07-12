public class GPTCloneBench  {

 public static String [] tokenizer(String text, String [] delims)  {
	
    for (String delim : delims)  {
		
        int index = text.indexOf(delim);
			
        if (index >= 0)  {
			
            String subStr1 = text.substring(0, index);
				
            String subStr2 = text.substring(index + delim.length());
				
            String [] result = new String [2 + tokenizer(subStr2, delims).length];
				
            result [0] = subStr1;
				
            result [1] = delim;
				
            System.arraycopy(tokenizer(subStr2, delims), 0, result, 2, result.length - 2);
				
            return result;
				
        
			}
    
		}
    return new String[] {
		text
		};

	}


}