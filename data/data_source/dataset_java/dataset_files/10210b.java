public class GPTCloneBench  {

public Object[] tokenizer(String value, String[] delimeters) {
	
    List<String> list = new ArrayList<>();
		
    for(String s: delimeters) {
		
        ListIterator<String> iterator = list.listIterator();
			
        while(iterator.hasNext()) {
			
            String[] split = iterator.next().split("\\" + s);
				
            iterator.remove();
				
            for(String str: split) {
				
                iterator.add(str);
					
            
				}
        
			}
    
		}
    return list.toArray();
		

	}


}