public class GPTCloneBench  {

 public static String englishTranslation(String phrase)  {
	
    if (phrase == null)  {
		
        return null;
			
    
		}
    String alteration = phrase.replace ('4', 'a').replace ('1', 'l').replace ('2', 'z').replace ('5', 's').replace ('8', 'b').replace('0', 'o').replace('7', 't').replace("|_|", "u").replace("3", "e");
		
    alteration = alteration.replace(" e ", " 3 ");
		
    if (alteration.startsWith("e "))  {
		
        alteration = "3 " + alteration.substring(2);
			
    
		}
    if (alteration.endsWith(" e"))  {
		
        alteration = alteration.substring(0, alteration.length() - 2) + " 3";
			
    
		}
    return alteration;
		

	}


}