public class GPTCloneBench  {

public static String[] tokenizer(String text, String[] delims)  {
	
    List<String> resultList = new ArrayList<>();
		
    int i = 0;
		
    for (String delim : delims)  {
		
        while ((i = text.indexOf(delim)) != -1)  {
			
            resultList.add(text.substring(0, i));
				
            resultList.add(delim);
				
            text = text.substring(i + delim.length());
				
        
			}
    
		}
    resultList.add(text);
		
    return resultList.toArray(new String[0]);
		

	}


}