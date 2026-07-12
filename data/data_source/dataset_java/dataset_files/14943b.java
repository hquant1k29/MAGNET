public class GPTCloneBench  {

public static void main (String [] args)  {
	
    List<Integer> originalNumbers = Arrays.asList(1, 2);
		
    Observable<Integer> from = Observable.fromIterable(originalNumbers);
		
    Subject<Integer> subject = ReplaySubject.create();
		
    Observable.merge(from, subject).subscribe(System.out::println);
		
    IntStream.range(0, 100).forEach(subject::onNext);
		

	}


}