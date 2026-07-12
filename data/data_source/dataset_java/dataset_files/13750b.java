public class GPTCloneBench  {

public static String [] tokenizer (String text, String [] delims)  {
	
    StringTokenizer strT = new StringTokenizer(text, String.join("", delims));
		
    List<String> words = new ArrayList<>();
		
    while (strT.hasMoreTokens())  {
		
        words.add(strT.nextToken());
			
    
		}
    return words.toArray(new String[0]);
		

	}


}