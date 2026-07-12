public class GPTCloneBench  {

public static String shuffle(String text)  {
	
    StringBuilder builder = new StringBuilder(text);
		
    Random rnd = new Random();
		
    for(int i = builder.length() - 1;
		 i >= 0;
		 i --)  {
		
        int index = rnd.nextInt(i + 1);
			
        char temp = builder.charAt(i);
			
        builder.setCharAt(i, builder.charAt(index));
			
        builder.setCharAt(index, temp);
			
    
		}
    return builder.toString();
		

	}


}