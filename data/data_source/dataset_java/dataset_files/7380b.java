public class GPTCloneBench  {

static GenericType parse(StreamTokenizer tokenizer) throws IOException  {
	
    String baseName = tokenizer.sval;
		
    List<GenericType> params = new LinkedList<>();
		
    tokenizer.nextToken();
		
    if (tokenizer.ttype == '<')  {
		
        while (tokenizer.ttype != '>')  {
			
            params.add(parse(tokenizer));
				
            if (tokenizer.nextToken() != ',') break;
				
            tokenizer.nextToken();
				
        
			}
        tokenizer.nextToken();
			
    
		}
    return new GenericType(baseName, params);
		

	}


}