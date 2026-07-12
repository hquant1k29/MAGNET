public class GPTCloneBench  {

public static int countLines(String str)  {
	
    if (str == null || str.isEmpty())  {
		
        return 0;
			
    
		}
    return (int)str.chars().filter(ch -> ch == '\n').count() + 1;
		

	}


}