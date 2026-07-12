public class GPTCloneBench  {

public Object[] tokenizer(String value, String[] delimeters) {
	
    List<String> list = new ArrayList<>();
		
    for (String s : delimeters)  {
		
        list.addAll(Splitter.on(s).splitToList(value));
			
    
		}
    return list.toArray();
		

	}


}