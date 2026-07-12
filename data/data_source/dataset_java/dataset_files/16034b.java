public class Main  {

    public static void main(String[] args)  {
	
        List<String> strings = new ArrayList<>();
		
        for (int i=0;
		 i<Math.pow(26,4);
		 i++)  {
		
            String s = "";
			
            for (int j=0;
			 j<4;
			 j++)
                s = (char)('a'+(i/(int)Math.pow(26,j)%26)) + s;
			
            strings.add(s);
			
        
		}
        System.out.println(strings.size());
		
    
	}

}
