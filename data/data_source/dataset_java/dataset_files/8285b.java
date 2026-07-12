public class GPTCloneBench  {

public static void printTable(String[] nations, int[] peoples)  {
	
    int maxLength = 10;
		
    int maxLengthCountry = java.util.stream.Stream.of(nations).mapToInt(String::length).max().orElse(maxLength);
		
    int maxLengthPopulation = java.util.stream.Stream.of(peoples).mapToObj(Integer::toString).mapToInt(String::length).max().orElse(maxLength);
		
    for (int i = 0;
		 i < nations.length;
		 i++)  {
		
        System.out.printf("%-" + maxLengthCountry + "s | %" + maxLengthPopulation + "d\n", nations[i], peoples[i]);
			
    
		}

	}


}