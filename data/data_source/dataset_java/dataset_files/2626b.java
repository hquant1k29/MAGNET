public class GPTCloneBench  {

 public Object[] tokenizer(String value, String[] delimeters)  {
	
    List<String> list = new ArrayList<String>();
		
    String[] words = value.split("\\s+");
		
    for (String word : words)  {
		
        for (String delimiter : delimeters)  {
			
            if (word.contains(delimiter))  {
				
                String[] strArr = word.split("\\" + delimiter);
					
                for (String str : strArr)  {
					
                    list.add(str);
						
                    if (!list.contains(delimiter))  {
						
                        list.add(delimiter);
							
                    
						}
                
					}
            
				}
        
			}
    
		}
    Object[] newValues = list.toArray();
		
    return newValues;
		

	}


}