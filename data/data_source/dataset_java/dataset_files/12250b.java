public class GPTCloneBench  {

 public static boolean isAnagram (String first, String second)
 {
	 
    TreeMap<Character, Integer> countsOfFirstWord = new TreeMap<> ();
		
    TreeMap<Character, Integer> countsOfSecondWord = new TreeMap<> ();
		
    first = first.toLowerCase ();
		
    second = second.toLowerCase ();
		
    for (char ch : first.toCharArray ())  {
		
        countsOfFirstWord.put (ch, countsOfFirstWord.getOrDefault (ch, 0) + 1);
			
    
		}
    for (char ch : second.toCharArray ())  {
		
        countsOfSecondWord.put (ch, countsOfSecondWord.getOrDefault (ch, 0) + 1);
			
    
		}
    return countsOfFirstWord.equals (countsOfSecondWord);
		

	}


}