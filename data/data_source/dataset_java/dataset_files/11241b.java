public class Main  {

    public static void main(String[] args)  {
	
        List<String> characters = new ArrayList<>();
		
        for(char ch = 'a';
		 ch <= 'z';
		 ++ch)
            characters.add(String.valueOf(ch));
		
        List<String> strings = new ArrayList<>();
		
        for (String c1 : characters)
            for (String c2 : characters)
                for (String c3 : characters)
                    for (String c4 : characters)
                        strings.add(c1 + c2 + c3 + c4);
		
        System.out.println(strings.size());
		
    
	}

}
