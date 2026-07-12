public class GPTCloneBench  {

static GenericType parse(StreamTokenizer tokenizer) throws IOException  {
	
    tokenizer.nextToken();
		
    String baseName = tokenizer.sval;
		
    tokenizer.nextToken();
		
    List<GenericType> params = new ArrayList<GenericType>();
		
    if (tokenizer.ttype == '<')  {
		
        while (tokenizer.nextToken() != '>')  {
			
            params.add(parse(tokenizer));
				
            tokenizer.nextToken();
				
        
			}
        tokenizer.nextToken();
			
    
		}
    return new GenericType(baseName, params);
		

	}


}