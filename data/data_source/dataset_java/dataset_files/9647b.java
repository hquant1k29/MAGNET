public class GPTCloneBench  {

public String startOz (String str)  {
	
    if (str.length () == 0)  {
		
        return "";
			
    
		}
    return ((str.length () > 1 && str.charAt (0) == 'o' && str.charAt (1) == 'z') ? "oz" : (str.charAt (0) == 'o' ? "o" : (str.charAt (1) == 'z' ? "z" : "")));
		

	}


}