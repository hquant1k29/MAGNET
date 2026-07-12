public class GPTCloneBench  {

public static String translateToEnglish(String phrase)  {
	
    if (phrase == null) return null;
		
    String translated = phrase.replace('4','a');
		
    translated = translated.replace('1','l');
		
    translated = translated.replace('2','z');
		
    translated = translated.replace('5','s');
		
    translated = translated.replace('8','b');
		
    translated = translated.replace('0','o');
		
    translated = translated.replace('7','t');
		
    translated = translated.replace("|_|","u");
		
    translated = translated.replace("3","e");
		
    return translated.replace(" e", " 3 ");
		

	}


}