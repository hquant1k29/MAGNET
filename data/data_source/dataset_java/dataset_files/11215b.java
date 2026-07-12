public class GPTCloneBench  {

public static void main(String[] args)  {
	
    Scanner stdin = new Scanner(System.in);
		
    while (stdin.hasNextLine())  {
		
        Arrays.stream(stdin.nextLine().split("\\s+"))
                .sorted()
                .collect(Collectors.groupingBy(Function.identity(), Collectors.counting()))
                .forEach((word, count) -> System.out.println("word count:→ " + word + " " + count));
			
    
		}
    stdin.close();
		

	}


}