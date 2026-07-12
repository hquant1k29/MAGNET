public class GPTCloneBench  {

 public static void main(String[] args)  {
	
    String str = "my name is khan";
		
    String[] words = str.split("\\s");
		
    StringBuilder capitalizedWord = new StringBuilder();
		
    for (String w : words)  {
		
        String first = String.valueOf(w.charAt(0)).toUpperCase();
			
        String after = w.substring(1);
			
        capitalizedWord.append(first).append(after).append(" ");
			
    
		}
    System.out.println(capitalizedWord);
		

	}


}