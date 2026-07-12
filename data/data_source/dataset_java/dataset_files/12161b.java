public class GPTCloneBench  {

 public Object[] tokenizer(String value, String[] delimiters)  {
	
    List<String> tokens = new ArrayList<>();
		
    for (int i = 0;
		 i < delimiters.length;
		 i++)  {
		
        if (value.contains(delimiters[i]))  {
			
            for (String token : value.split(String.valueOf(delimiters[i])))  {
				
                tokens.add(token);
					
				if (!tokens.contains(delimiters[i]))  {
					
					tokens.add(delimiters[i]);
						
				
					}
            
				}
        
			}
    
		}
    return tokens.toArray();
		

	}


}