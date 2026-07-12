public class Main  {

    public static void main(String[] args)  {
	
        int size = (int) Math.pow('z' - 'a' + 1, 4);
		
        List<String> words = new ArrayList<>(size);
		        for (int i = 0;
		 i < size;
		 i++)  {
		
            char[] word = new char[4];
			
            int value = i;
			
            for (int j = 3;
			 j >= 0;
			 j--)  {
			
                word[j] = (char) ('a' + value % 26);
				
                value /= 26;
				
            
			}
            words.add(new String(word));
			
        
		}
        System.out.println(words.size());
		
    
	}

}
