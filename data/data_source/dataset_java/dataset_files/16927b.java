public class GPTCloneBench  {

 public String startOz (String str)  {
	
    return str.substring(0, Math.min(str.length(), 2)).replaceAll("[^oz]", "");
		

	}


}