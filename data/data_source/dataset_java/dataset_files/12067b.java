public class GPTCloneBench  {

static GenericType parse(StreamTokenizer tokenizer) throws IOException  {
	
    tokenizer.nextToken();
		
    String baseName = tokenizer.sval;
		
    tokenizer.nextToken();
		
    List<GenericType> params = Collections.synchronizedList(new ArrayList<>());
		
    Optional<Character> ttype = Optional.ofNullable((char)tokenizer.ttype);
		
    if (ttype.orElse(' ') == '<')  {
		
        while ((char)tokenizer.nextToken() != '>')  {
			
            params.add(parse(tokenizer));
				
            tokenizer.nextToken();
				
        
			}
        tokenizer.nextToken();
			
    
		}
    return new GenericType(baseName, params);
		

	}


}