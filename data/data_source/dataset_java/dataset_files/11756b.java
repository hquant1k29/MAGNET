public class GPTCloneBench  {

//6
private int sum (@NotNull Index main, @NotNull Index second)  {
	
    for (;
		 main.index < array.length && second.sign.test(array[main.index]);
		 main.index++);
		
    if (main.index < array.length) 
        return array [main.index ++];
		
    return Arrays.stream(array, second.index, array.length).filter(second.sign::test).sum();
		

	}


}