public class GPTCloneBench  {

 public static String getEnglishVersion(String phrase)  {
	
    if (phrase == null)  {
		
        return null;
			
    
		}
    String translated = phrase.replace('4', 'a').replace('1', 'l').replace('2', 'z').replace('5', 's').replace('8', 'b').replace('0', 'o').replace('7', 't').replace("|_|", "u").replace("3", "e");
		
    translated = translated.replace(" e ", " 3 ");
		
    if (translated.startsWith("e "))  {
		
        translated = "3 " + translated.substring(2);
			
    
		}
    if (translated.endsWith(" e"))  {
		
        translated = translated.substring(0, translated.length() - 2) + " 3";
			
    
		}
    return translated;
	}


}