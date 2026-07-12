public class GPTCloneBench  {

    public static void main(String[] args) throws IOException  {
	
        String ch;
		
        ch = new Scanner(System.in).nextLine();
		
        TreeMap<Character,Integer> map=new TreeMap<>();
		
        for(char c : ch.toCharArray())
            map.put(c,map.getOrDefault(c,0)+1);
		
        map.forEach((c, count) -> System.out.println(c + " " + count + " Times"));
		

	}


}