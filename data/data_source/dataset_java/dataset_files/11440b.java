public class GPTCloneBench  {

public Object[] tokenizer (String value, String[] delimeters, int index)  {
	
    if(index >= delimeters.length)
        return new Object[] {
		value
		};    String[] split = value.split("\\" + delimeters[index]);
		    List<Object> list = new ArrayList<>();
		
    for(String s : split) {
		
        Collections.addAll(list, tokenizer(s, delimeters, index + 1));
			
    
		}    return list.toArray();
		

	}


}