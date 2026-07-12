public class GPTCloneBench  {

public static void main(String[] args)  {
	
    List<Integer> numList = new ArrayList<>(List.of(1,2));
		
    ReplaySubject<Integer> subject = ReplaySubject.create();
		
    Observable.merge(Observable.fromIterable(numList), subject).subscribe(System.out::println);
		
    Stream.iterate(0, n -> n + 1).limit(100).forEach(subject::onNext);
		

	}


}