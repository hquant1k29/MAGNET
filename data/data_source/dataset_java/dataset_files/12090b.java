public class GPTCloneBench  {

 public Object[] tokenizer(String value, String[] delimiters)  {
	
    List<String> tokens = new ArrayList<>();
		
    char[] valueArray = value.toCharArray();
		
    StringBuilder builder = new StringBuilder();
		
    for (int i = 0;
		 i < valueArray.length;
		 i++)  {
		
        if (Arrays.asList(delimiters).contains(String.valueOf(valueArray[i])))  {
			
            tokens.add(builder.toString());
				
            tokens.add(String.valueOf(valueArray[i]));
				
            builder = new StringBuilder();
				
        
			} else  {
			
            builder.append(valueArray[i]);
				
        
			}
    
		}
    tokens.add(builder.toString());
		
    return tokens.toArray();
		

	}


}