public class GPTCloneBench  {

public Object[] tokenizer(String value, String[] delimeters)  {
	
    List<String> list = new ArrayList<>();
		
    for (String s : delimeters)  {
		
        list.addAll(Arrays.asList(StringUtils.split(value, s)));
			
    
		}
    return list.toArray();
		

	}


}