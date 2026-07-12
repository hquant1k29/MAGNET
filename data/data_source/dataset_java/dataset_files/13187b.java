public class Main  {

    public static void main(String[] args)  {
	
        char[] chars = "abcdefghijklmnopqrstuvwxyz".toCharArray();
		
        List<String> strings = new ArrayList<>();
		
        for (char c1 : chars)
            for (char c2 : chars)
                for (char c3 : chars)
                    for (char c4 : chars)
                        strings.add(new String(new char[] {
		c1, c2, c3, c4
		}));
		
        System.out.println(strings.size());
		
    
	}

}
