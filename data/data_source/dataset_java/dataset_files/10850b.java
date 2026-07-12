public class GPTCloneBench  {

public static String translateToEnglish(String phrase)  {
	
    return phrase == null ? null : phrase.replace('4','a').replace('1','l').replace('2','z').replace('5','s').replace('8','b').replace('0','o').replace('7','t').replace("|_|","u").replace("3","e").replace("^e ","3 ").replace(" e$"," 3");
		

	}


}