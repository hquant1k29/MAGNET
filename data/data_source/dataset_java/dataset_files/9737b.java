public class GPTCloneBench  {

public String startOz (String str)  {
	
    int len = str.length ();
		
    String result = "";
		
    if (len >= 1 && str.charAt (0) == 'o') result = result + "o";
		
    if (len >= 2 && str.charAt (1) == 'z') result = result + "z";
		
    return result;
		

	}


}