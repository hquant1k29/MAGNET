public class GPTCloneBench  {

	public static String [] tokenizer (String text, String [] delims)  {
	
    int len = delims.length;
		 
    List<String> stringlist = new ArrayList<String>();
		          for (int i = 0;
		 i < len;
		 i++)  {
		
        int currIndex = text.indexOf(delims[i]);
			            
        if(currIndex>=0)  {
			
           String[] parts = text.split(delims[i]);
				            
           for (String part: parts)  {
				
               stringlist.add(part);
					
               stringlist.add(delims[i]);
					
            
				}
        
			}
    
		}
    return stringlist.toArray(new String[stringlist.size()]);
		

	}


}