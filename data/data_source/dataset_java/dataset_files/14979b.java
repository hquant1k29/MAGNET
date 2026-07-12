public class GPTCloneBench  {

 public String startOz(String str)  {
	
    return str.startsWith("oz") ? "oz" : str.startsWith("o") ? "o" : str.length() > 1 && str.charAt(1) == 'z' ? "z" : "";
		

	}


}