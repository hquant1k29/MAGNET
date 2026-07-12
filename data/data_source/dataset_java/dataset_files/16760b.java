public class GPTCloneBench  {

 public String startOz (String str)  {
	
    StringBuffer sb = new StringBuffer();
		
    if (str.startsWith("o")) sb.append("o");
		
    if (str.length()>1 && str.charAt(1) == 'z') sb.append("z");
		
    return sb.toString();
		

	}


}