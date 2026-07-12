public class GPTCloneBench  {

 public static boolean isAnagram (String first, String second)
 {
	 
    ArrayList<Character> firstAlphabet = new ArrayList<> ();
		
    ArrayList<Character> secondAlphabet = new ArrayList<> ();
		
    first = first.toLowerCase ();
		
    second = second.toLowerCase ();
		
    for (char ch : first.toCharArray ())  {
		
       firstAlphabet.add(ch);
			
    
		}
    for (char ch : second.toCharArray ())  {
		
       secondAlphabet.add(ch);
			
    
		}
    Collections.sort(firstAlphabet);
		
    Collections.sort(secondAlphabet);
		
    return firstAlphabet.equals(secondAlphabet);
		

	}


}