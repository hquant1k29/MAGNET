public class GPTCloneBench  {

    public static void main(String[] args) throws IOException  {
	
        String ch = new BufferedReader(new InputStreamReader(System.in)).readLine();
		
        ch.chars().distinct().forEach(c -> System.out.println((char)c + " " + ch.chars().filter(ch1 -> ch1 == c).count() +" Times"));
		

	}


}