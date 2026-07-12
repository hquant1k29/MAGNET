public class GPTCloneBench  {

 public Object[] tokenizerV8(String value, String[] delimeters)  {
	
    List<String> list = new ArrayList<>();
		
    Stream.of(delimeters).forEach(delimeter ->  {
		
        list.addAll(Arrays.asList(value.split("\\" + delimeter)));
			
        list.add(delimeter);
			
    
		});
		
    return list.toArray();
		

	}


}