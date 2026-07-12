public class GPTCloneBench  {

 public static void main(String[] args)  {
	
    String str = "my name is khan";
		
    String[] words = str.split("\\s");
		
    StringBuilder capitalizedWord = new StringBuilder();
		
    for (String w : words)  {
		
        String first = w.substring(0, 1);
			
        String after = w.substring(1);
			
        capitalizedWord.append(Character.toUpperCase(first.charAt(0))).append(after).append(" ");
			
    
		}
    System.out.println(capitalizedWord);
		

	}


}