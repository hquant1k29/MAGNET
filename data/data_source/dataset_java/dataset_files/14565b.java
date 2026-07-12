public class GPTCloneBench  {

    public static void main(String[] args) throws IOException  {
	
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		
        String str = br.readLine();
		
        str.chars().boxed().collect(Collectors.groupingBy(k -> k, Collectors.counting())).forEach((k, v) -> System.out.println((char)k.intValue() + " " + v + " Times"));
		

	}


}