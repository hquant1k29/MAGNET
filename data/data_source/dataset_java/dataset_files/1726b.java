public class GPTCloneBench  {

public static String [] tokenizer2 (String text, String [] delims)  {
	 
    for (String delim : delims)  {
		 
        int i = text.indexOf (delim);
			 
        if (i >= 0)  {
			 
            int size = delims.length + 2;
				 
            String [] tail = tokenizer2 (text.substring (i + delim.length ()), delims);
				 
            String [] list = new String [size];
				 
            list [0] = text.substring (0, i);
				 
            list [1] = delim;
				 
            System.arraycopy (tail, 0, list, 2, tail.length);
				 
            return list;
				 
        
			} 
    
		} 
    return new String []  {
		text
		}; 

	}


}