public class GPTCloneBench  {

 public Object[] tokenizerV7(String value, String[] delimeters)  {
	
    List<String> list = new LinkedList<>();
		
    for (String delimeter : delimeters)  {
		
        list.addAll(Arrays.asList(value.split("\\" + delimeter)));
			
        if (!list.contains(delimeter)) Collections.addAll(list, delimeter);
			
    
		}
    return list.toArray();
		

	}


}