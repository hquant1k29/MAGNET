public class GPTCloneBench  {

public static void main(String[] args)  {
	
    ReplaySubject<Integer> subject = ReplaySubject.create();
		
    Observable.fromArray(1,2).mergeWith(subject).subscribe(System.out::println);
		
    Stream.iterate(0, i -> i + 1).limit(100).forEach(subject::onNext);
		

	}


}