public class GPTCloneBench  {

 public Object[] tokenizerV6(String value, String[] delimeters)  {
	
    List<String> list = new Stack<>();
		
    for (String delimeter : delimeters)  {
		
        list.addAll(Arrays.asList(value.split("\\" + delimeter)));
			
        list.add(delimeter);
			
    
		}
    return list.toArray();
		

	}


}