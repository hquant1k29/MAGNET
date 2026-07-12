public class GPTCloneBench  {

public static void main(String[] args)  {
	
    Integer[] initialSet =  {
		1,2
		};
    ReplaySubject<Integer> subject = ReplaySubject.create();
		
    Observable.mergeArray(Observable.fromArray(initialSet), subject).subscribe(System.out::println);
		
    IntStream.range(0, 100).forEach(subject::onNext);
		

	}


}