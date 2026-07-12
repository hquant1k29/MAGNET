public class GPTCloneBench  {

 public String startOz (String str)  {
	
    if (str == null || str.length() == 0)
        return "";
		    String output = "";
		    if (str.charAt(0) == 'o')
        output += "o";
		    if (str.length() > 1 && str.charAt(1) == 'z')
        output += "z";
		    return output;
		

	}


}