public class GPTCloneBench  {

public static String translateToEnglish(String phrase)  {
	
    if (phrase == null) return null;
		
    phrase = phrase.replace('4','a');
		
    phrase = phrase.replace('1','l');
		
    phrase = phrase.replace('2','z');
		
    phrase = phrase.replace('5','s');
		
    phrase = phrase.replace('8','b');
		
    phrase = phrase.replace('0','o');
		
    phrase = phrase.replace('7','t');
		
    phrase = phrase.replace("|_|","u");
		
    phrase = phrase.replace("3","e");
		
    return phrase.replace(" e ", " 3 ");
		

	}


}