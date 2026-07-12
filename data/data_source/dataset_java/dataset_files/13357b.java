public class GPTCloneBench  {

public static void print(Object... toPrint)  {
	
    Arrays.stream(toPrint)
        .map(item -> item.getClass().isArray() ? Arrays.deepToString((Object[]) item) : item)
        .forEach(System.out::println);
		

	}


}