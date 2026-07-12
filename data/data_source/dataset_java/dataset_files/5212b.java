public class GPTCloneBench  {

 public Object [] tokenizer (String value, String [] delimiter)  {
	
   List < String > items = new ArrayList < String > ();
		
   for (String s : delimiters)  {
		
      if (value.contains(s))  {
			
         String tokens[] = value.split (s);
				
         for (String str : tokens)  {
				
            items.add(str);
					
            if (!items.contains(s))  {
					
               items.add(s);
						
            
					}
         
				}
      
			}
   
		}
   Object newValues[] = items.toArray();
		
   return newValues;
		

	} 


}