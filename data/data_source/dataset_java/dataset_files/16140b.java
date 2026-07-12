public class GPTCloneBench  {

 public Object[] tokenizerV5(String value, String[] delimeters)  {
	
    List<String> list = new CopyOnWriteArrayList<>();
		
    for (String delimeter : delimeters)  {
		
        list.addAll(Arrays.asList(value.split("\\" + delimeter)));
			
        list.add(delimeter);
			
    
		}
    return list.toArray();
		

	}


}