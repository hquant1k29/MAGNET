public class GPTCloneBench  {

public String getName(String value) {
	
        String a="";
		
        String b="";
		
        int len = value.length();
		
        int d = getDivider();
		
        String nameA = len < d ? "" : getProcessorA().getName(value.substring(0,len - d));
		
        String nameB = getProcessorB().getName(len < d ? value : value.substring(len - d));
		
        return combineNames(nameA, nameB);
		

	}


}