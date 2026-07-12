public class GPTCloneBench  {

public static String startOz (String str)  {
	
    String oz = str.length() >= 2 ? str.substring(0, 2) : "";
		
    switch (oz)  {
		
        case "oz":
            return "oz";
			
        case "o.":
        case ".z":
            return oz.charAt(1) + "";
			
        default:
            return "";
			
    
		}

	}


}