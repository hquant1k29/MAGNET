public class GPTCloneBench  {

public void printSquare(int min, int max)  {
	
    for (Integer i = min;
		 i <= max;
		 i++)  {
		
        System.out.println(
                Stream.concat(
                        i.toString().chars().boxed().skip(min).limit(max - min + 1), 
                        i.toString().chars().boxed().skip(max + 1).limit(i - max)
                ).map(Character::getNumericValue)
                     .collect(StringBuilder::new, StringBuilder::append, StringBuilder::append)
                     .toString()
        );
			
    
		}

	}


}