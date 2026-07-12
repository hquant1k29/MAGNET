public class GPTCloneBench  {

 public static String translateEnglish(String phrase)  {
	
    if (phrase == null)  {
		
        return null;
			
    
		}
    String modify = phrase.replace ('4', 'a').replace ('1', 'l').replace ('2', 'z').replace ('5', 's').replace ('8', 'b').replace('0', 'o').replace('7', 't').replace("|_|", "u").replace("3", "e");
		
    modify = modify.replace(" e ", " 3 ");
		
    if (modify.startsWith("e "))  {
		
        modify = "3 " + modify.substring(2);
			
    
		}
    if (modify.endsWith(" e"))  {
		
        modify = modify.substring(0, modify.length() - 2) + " 3";
			
    
		}
    return modify;
		

	}


}