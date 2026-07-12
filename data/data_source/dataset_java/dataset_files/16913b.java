public class GPTCloneBench  {

 public Object[] tokenizer(String value, String[] delimiters)  {
	
    List<String> tokens = new ArrayList<>();
		
    String[] items = value.split(String.join(",", delimiters));
		
    for (String item : items)  {
		
        String[] subitems = item.split(",");
			
        for (String subitem : subitems)  {
			
            tokens.add(subitem);
				
        
			}
    
		}
    return tokens.toArray();
		

	}


}