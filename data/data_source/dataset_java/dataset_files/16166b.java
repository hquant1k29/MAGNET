public class GPTCloneBench  {

 public static String shuffle(String text) 
 {
	 
    List<Character> textList = new ArrayList<Character>();
		
    for(char c : text.toCharArray())
        textList.add(c);
		
     
    Collections.shuffle(textList);
		 
     
    StringBuilder sb= new StringBuilder();
		
    for(char c : textList)
        sb.append(c);
		
     
    return sb.toString();
		

	}


}