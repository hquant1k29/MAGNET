public class GPTCloneBench  {

 public static String englishify (String phrase)  {
	
    if (phrase == null)  {
		
        return null;
			
    
		}
    String replace = phrase.replace('4', 'a').replace('1', 'l').replace('2', 'z').replace('5', 's').replace('8', 'b').replace('0', 'o').replace('7', 't').replace("|_|", "u").replace("3", "e");
		
    replace = replace.replace (" e ", " 3 ");
		
    if (replace.startsWith("e "))  {
		
        replace = "3 " + replace.substring(2);
			
    
		}
    if (replace.endsWith(" e"))  {
		
        replace = replace.substring(0, replace.length() - 2) + " 3";
			
    
		}
    return replace;
		

	}


}