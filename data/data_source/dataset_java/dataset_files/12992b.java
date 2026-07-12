public class Main  {

    public static void main(String[] args)  {
	
        List<Character> AlphabetList = IntStream.rangeClosed('a', 'z')
                                        .mapToObj(Alphabets -> (char) Alphabets)
                                        .collect(Collectors.toList());
		
        List<String> finalList = new ArrayList<>();
		        AlphabetList.forEach(a -> AlphabetList.forEach(b -> AlphabetList.forEach(c -> AlphabetList.forEach(d -> finalList.add("" + a + b + c + d)))));
		
        System.out.println(finalList.size());
		
    
	}

}
