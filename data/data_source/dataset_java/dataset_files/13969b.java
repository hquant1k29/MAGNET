public class GPTCloneBench  {

public Object[] tokenizerV1(String value, String[] delimeters)  {
	
    List<String> list = new LinkedList<>();
		
    for (String delimeter : delimeters)  {
		
        String[] arr = value.split("\\" + delimeter);
			
        list.addAll(Arrays.asList(arr));
			
        if (!list.contains(delimeter)) list.add(delimeter);
			
    
		}
    return list.toArray(new Object[] {
		
		});
		

	}


}