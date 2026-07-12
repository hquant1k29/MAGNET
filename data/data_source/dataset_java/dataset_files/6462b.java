public class GPTCloneBench  {

 public static String [] tokenizer (String text, String [] delims)  {
	
    for (String delim: delims)  {
		
        int index = text.indexOf(delim);
			
        if (index >= 0)  {
			
            String [] tail = tokenizer (text.substring(index + delim.length() ), delims);
				
            String [] list = new String [tail.length +2];
				
            list[0] = text.substring(0 , index);
				
            list[1] = delim;
				
            int counter =2;
				
            while (counter<list.length)  {
				
                list [counter] = tail[counter -2];
					
                counter++;
					
            
				}            return list;
				
        
			}
    
		}
    return new String []  {
		text
		};

	}


}