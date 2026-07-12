public class GPTCloneBench  {

public static void main(String[] args)  {
	
    ArrayList<Integer> array = new ArrayList<>(List.of(1, 2));
		
    ReplaySubject<Integer> subject = ReplaySubject.create();
		
    Observable.merge(Observable.fromIterable(array), subject).subscribe(System.out::println);
		
    IntStream.range(0, 100).forEach(subject::onNext);
		

	}


}