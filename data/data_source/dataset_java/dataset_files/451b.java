public class GPTCloneBench  {

 static GenericType parse(StreamTokenizer tokenizer) throws IOException  {
	
    String baseName = tokenizer.sval;
		
    tokenizer.nextToken();
		
    Queue<GenericType> params = new LinkedList<>();
		
    if(tokenizer.ttype == '<')  {
		
        do  {
			
            tokenizer.nextToken();
				
            params.add(parse(tokenizer));
				
        
			} while (tokenizer.ttype == ',');
			
        tokenizer.nextToken();
			
    
		}
    return new GenericType(baseName, params);
		

	}


}