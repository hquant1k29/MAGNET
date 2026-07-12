public class GPTCloneBench  {

 public String startOz (String str)  {
	
    return (str.length() > 1) ? ((str.charAt(0) == 'o' ? "o" : "") + (str.charAt(1) == 'z' ? "z" : "")) : (str.startsWith("o") ? "o" : "");
		

	}


}