public class GPTCloneBench  {

public String startOz(String str)  {
	
    return str.matches("^oz.*") ? "oz" : str.matches("^o.*") ? "o" : str.matches("^.[z].*") ? "z" : "";
		

	}


}