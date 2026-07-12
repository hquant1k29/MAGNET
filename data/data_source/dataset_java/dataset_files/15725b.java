public class Main  {

    public static void main(String[] args)  {
	
        List<String> strings = new ArrayList<>();
		
        for (char c1 = 'a';
		 c1 <= 'z';
		 c1++)
            for (char c2 = 'a';
		 c2 <= 'z';
		 c2++)
                for (char c3 = 'a';
		 c3 <= 'z';
		 c3++)
                    for (char c4 = 'a';
		 c4 <= 'z';
		 c4++)
                        strings.add(String.valueOf(new char[] {
		c1, c2, c3, c4
		}));
		
        System.out.println(strings.size());
		
    
	}

}
