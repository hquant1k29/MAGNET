public class GPTCloneBench  {

 public static void main (String [] args)  {
	
    String name = "AnuvratAnuvrat";
		
    char [] letters = name.toCharArray ();
		
    TreeMap < Character, Integer > treeMap = new TreeMap < Character, Integer > ();
		
    for (char letter : letters)  {
		
        treeMap.put (letter, treeMap.getOrDefault(letter,0)+1);
			
    
		}
    treeMap.forEach((k, v) ->  {
		 if (v>1) System.out.println(k + ":" + v);
			 
		});
		

	}


}