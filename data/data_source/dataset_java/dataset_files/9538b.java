public class GPTCloneBench  {

static GenericType parse(StreamTokenizer tokenizer) throws IOException  {
	
    tokenizer.nextToken();
		
    String baseName = tokenizer.sval;
		
    tokenizer.nextToken();
		
    Stack<GenericType> params = new Stack<GenericType>();
		
    if (tokenizer.ttype == '<')  {
		
        while (tokenizer.nextToken() == ',')  {
			
            params.push(parse(tokenizer));
				
            tokenizer.nextToken();
				
        
			}
        tokenizer.nextToken();
			
    
		}
    return new GenericType(baseName, new ArrayList<>(params));
		

	}


}