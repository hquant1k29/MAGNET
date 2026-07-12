public class GPTCloneBench  {

 public String startOz(String str)  {
	
    /* Check if the string is null or empty before proceeding */
    if(str == null || str.equals("")) 
        return "";
		    String temp = "";
		    if(str.charAt(0) == 'o')
        temp += 'o';
		    if(str.length() > 1 && str.charAt(1) == 'z')
        temp += 'z';
		    return temp;
		

	}


}