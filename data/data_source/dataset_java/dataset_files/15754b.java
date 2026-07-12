public class GPTCloneBench  {

    public static void main(String[] args) throws IOException  {
	
        String str = new BufferedReader(new InputStreamReader(System.in)).readLine();
		
        str.chars().distinct().mapToObj(c -> "" + (char)c + " " + str.chars().filter(ch -> ch == c).count() + " Times").forEach(System.out::println);
		

	}


}