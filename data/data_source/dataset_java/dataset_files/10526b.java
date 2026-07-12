public class GPTCloneBench  {

 public Object[] tokenizerV2(String value, String[] delimeters)  {
	
    Set<String> set = new HashSet<>();
		
    for (String s : delimeters)  {
		
        set.addAll(Arrays.asList(value.split("\\" + s)));
			
        set.add(s);
			
    
		}
    return set.toArray();
		

	}


}