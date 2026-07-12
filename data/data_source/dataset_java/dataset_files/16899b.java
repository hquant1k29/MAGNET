public class GPTCloneBench  {

public String startOz(String str)  {
	
  return str.regionMatches(0,"oz",0,str.length() >= 2 ? 2 : str.length()) ? "oz" : str.regionMatches(0,"o",0,1) ? "o" : str.regionMatches(1,"z",0,1) ? "z" : "";
		

	}


}