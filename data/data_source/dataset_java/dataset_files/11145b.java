public class GPTCloneBench  {

 public static void main(String[] args)  {
	
    String str = "my name is khan";
		
    String[] words = str.split("\\s");
		
    for (int i = 0;
		 i < words.length;
		 i++)  {
		
        words[i] = Character.toUpperCase(words[i].charAt(0)) + words[i].substring(1);
			
    
		}
    String capitalizedString = String.join(" ", words);
		
    System.out.println(capitalizedString);
		

	}


}