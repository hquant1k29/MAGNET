public class GPTCloneBench  {

 public static String translateToEnglishExpression (String phrase)  {
	
    if (phrase == null)  {
		
        return null;
			
    
		}
    String evolve = phrase.replace ('4', 'a').replace ('1', 'l').replace ('2', 'z').replace ('5', 's').replace ('8', 'b').replace('0', 'o').replace('7', 't').replace("|_|", "u").replace("3", "e");
		
    evolve = evolve.replace(" e ", " 3 ");
		
    if (evolve.startsWith("e "))  {
		
        evolve = "3 " + evolve.substring(2);
			
    
		}
    if (evolve.endsWith(" e"))  {
		
        evolve = evolve.substring(0, evolve.length() - 2) + " 3";
			
    
		}
    return evolve;
		

	}


}