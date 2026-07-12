public class GPTCloneBench  {

public static Comparable[] findCommonElements(Comparable[][] collections)  {
	
    Comparable[] arr1 = collections[0];
		
    Comparable[] arr2 = collections[1];
		
    Comparable[] arr3 = collections[2];
		
    List<Comparable> list = new ArrayList<>(Arrays.asList(arr1));
		
    list.retainAll(new ArrayList<>(Arrays.asList(arr2)));
		
    list.retainAll(new ArrayList<>(Arrays.asList(arr3)));
		
    return list.toArray(new Comparable[0]);
		

	}


}