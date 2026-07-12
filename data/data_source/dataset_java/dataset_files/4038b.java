public class GPTCloneBench  {

public static void main(String[] args)  {
	
    String output = "";
		
    Multiset<String> wordsMultiset = HashMultiset.create();
		
    String[] words = "AAABBBBCC".split("");
		
    wordsMultiset.addAll(Arrays.asList(words));
		
    for (Entry<String> string : wordsMultiset.entrySet())  {
		
        if (!string.toString().isEmpty()) output += string.getCount() + "" + string.toString();
			
    
		}
    System.out.println(output);
		

	} 


}