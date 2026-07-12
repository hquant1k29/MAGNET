public class GPTCloneBench  {

public static void main (String [] args)  {
	
    String str = "my name is khan";
		
    String words [] = str.split (" ");
		
    StringBuilder capitalizedWord = new StringBuilder ();
		
    for (String w : words)  {
		
        String first = w.substring (0, 1);
			
        String f_after = w.substring (1);
			
        capitalizedWord.append (Character.toUpperCase (first.charAt (0)) + f_after + " ");
			
    
		}
    System.out.println (capitalizedWord);
		

	}


}