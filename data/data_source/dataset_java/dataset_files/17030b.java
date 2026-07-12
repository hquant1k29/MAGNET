public class GPTCloneBench  {

public static String translateToEnglish(String phrase)  {
	
    if (phrase == null) return null;
		
    String[] characters =  {
		"4", "1", "2", "5", "8", "0", "7", "|_|", "3"
		};
    String[] replacements =  {
		"a", "l", "z", "s", "b", "o", "t", "u", "e"
		};
    for (int i = 0;
		 i < characters.length;
		 i++)  {
		
        phrase = phrase.replace(characters[i], replacements[i]);
			
    
		}
    return phrase.replace(" e ", " 3 ");
		

	}


}