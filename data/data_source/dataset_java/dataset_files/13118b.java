public class GPTCloneBench  {

 public Object[] tokenizerV4(String value, String[] delimeters)  {
	
    List<String> list = new ArrayList<>();
		
    for (String s : delimeters)  {
		
        StringTokenizer tokenizer = new StringTokenizer(value, s);
			
        while (tokenizer.hasMoreTokens()) list.add(tokenizer.nextToken());
			
        if (!list.contains(s)) list.add(s);
			
    
		}
    return list.toArray();
		

	} 


}