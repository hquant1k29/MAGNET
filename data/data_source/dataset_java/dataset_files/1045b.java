public class GPTCloneBench  {

static GenericType parse (StreamTokenizer tokenizer) throws IOException  {
	
    String baseName = tokenizer.sval;
		
    tokenizer.nextToken ();
		
    List < GenericType > params = new ArrayList < > ();
		
    if (tokenizer.ttype == '<')  {
		
        do  {
			
            tokenizer.nextToken ();
				
            params.add (parseBaseType (tokenizer));
				
        
			} while (tokenizer.ttype == ',');
			
        tokenizer.nextToken ();
			
    
		}
    return new GenericType (baseName, params);
		

	}


}