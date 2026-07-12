public class GPTCloneBench  {

public Object[] tokenizer(String value, String[] delimeters) {
	
    StringTokenizer stk;
		
    ArrayList<String> list = new ArrayList<String> ();
		
    for(String s : delimeters)  {
		
        stk = new StringTokenizer(value,s);
			 
        while(stk.hasMoreTokens()) {
			
            list.add(stk.nextToken());
				
        
			}
    
		}
    return list.toArray();
		

	}


}