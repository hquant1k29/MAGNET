public class GPTCloneBench  {

static GenericType parse(StreamTokenizer tokenizer) throws IOException  {
	
    String baseName = tokenizer.sval;
		
    tokenizer.nextToken();
		
    Set<GenericType> params = new HashSet<>();
		
    if (tokenizer.ttype == '<') {
		
        while((tokenizer.nextToken() == ',') || (tokenizer.ttype != '>'))  {
			
            params.add(parse(tokenizer));
				 
        
			}
        tokenizer.nextToken();
			
    
		}
    return new GenericType(baseName, new ArrayList<>(params));
		

	}


}