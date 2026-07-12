public class GPTCloneBench  {

 public String startOz(String str)  {
	
    if (str.length() == 0) return "";
		
    else if (str.length() == 1) return str.equals("o") ? "o" : "";
		
    else return str.substring(0,2).replace("o", "").replace("z", "").length()==0 ? str.substring(0,2): 
    str.charAt(0)=='o' ? "o" : str.charAt(1)=='z' ? "z" : "";
		

	}


}