public class GPTCloneBench  {

public Object[] tokenizer(String value, String[] delimeters)  {
	
    List<String> list = new ArrayList<>();
		
    for(String d : delimeters)  {
		
        Pattern pattern = Pattern.compile(d);
			
        String[] result = pattern.split(value);
			
        list.addAll(Arrays.asList(result));
			
    
		}
    return list.toArray();
		

	}


}