public class GPTCloneBench  {

public static String translateToEnglish(String phrase)  {
	
    if (phrase == null) return null;
		
    return phrase.replaceAll("4", "a").replaceAll("1", "l").replaceAll("2", "z").replaceAll("5", "s").replaceAll("8", "b").replaceAll("0", "o").replaceAll("7", "t").replaceAll("\\|_\\|", "u").replaceAll("3", "e").replaceAll("^e ", "3 ").replaceAll(" e$", " 3");
		

	}


}