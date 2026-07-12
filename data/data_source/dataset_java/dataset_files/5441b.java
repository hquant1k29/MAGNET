public class GPTCloneBench  {

 public static String translateToEnglishLanguage (String phrase)  {
	
    if (phrase == null)  {
		
        return null;
			
    
		}
    String mutate = phrase.replace ('4', 'a').replace ('1', 'l').replace ('2', 'z').replace ('5', 's').replace ('8', 'b').replace('0', 'o').replace('7', 't').replace("|_|", "u").replace("3", "e");
		
    mutate = mutate.replace(" e ", " 3 ");
		
    if (mutate.startsWith("e "))  {
		
        mutate = "3 " + mutate.substring(2);
			
    
		}
    if (mutate.endsWith(" e"))  {
		
        mutate = mutate.substring(0, mutate.length() - 2) + " 3";
			
    
		}
    return mutate;
		

	}


}