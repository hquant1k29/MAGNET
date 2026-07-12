public class GPTCloneBench  {

 public Object[] tokenizerV9(String value, String[] delimeters)  {
	
    List<String> list = new ArrayList<>();
		
    Arrays.stream(delimeters).forEach(s ->  {
		
        list.addAll(List.of(value.split("\\" + s)));
			
        if (!list.contains(s)) list.add(s);
			
    
		});
		
    return list.toArray();
		

	}


}