public class GPTCloneBench  {

 public Object[] tokenizerV10(String value, String[] delimeters)  {
	
    List<String> list = new ArrayList<>();
		
    for (String delimeter : delimeters)  {
		
        Collections.addAll(list, value.split("\\" + delimeter));
			
        if (!list.contains(delimeter)) list.add(delimeter);
			
    
		}
    return list.toArray();
		

	}


}