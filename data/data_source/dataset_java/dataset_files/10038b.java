public class GPTCloneBench  {

 public static void main(String[] args)  {
	
    String output = "";
		
    Multiset<String> wordsMultiset = EnumMultiset.create(Arrays.asList("AAABBBBCC".split("")));
		
    for(String string : wordsMultiset.elementSet())  {
		
        if (! string.isEmpty()) output += wordsMultiset.count(string) + "" + string;
			
    
		}
    System.out.println(output);
		

	}


}