public class GPTCloneBench  {

public static void main(String[] args)  {
	
    ReplaySubject<Integer> subject = ReplaySubject.create();
		
    IntStream.rangeClosed(1,2).boxed().collect(Collectors.collectingAndThen(Collectors.toList(), Observable::fromIterable))
            .mergeWith(subject).subscribe(System.out::println);
		
    IntStream.range(0,100).forEach(subject::onNext);
		

	}


}