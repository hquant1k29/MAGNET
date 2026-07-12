public class GPTCloneBench  {

public static void main (String [] args)  {
	
    List < Integer > initialNumbers = Arrays.asList (1,2);
		
    Observable < Integer > observableInitial = Observable.from (initialNumbers);
		
    ReplaySubject < Integer > subject = ReplaySubject.create ();
		
    Observable < Integer > source = Observable.merge (observableInitial, subject);
		
    source.subscribe (System.out :: println);
		
    IntStream.range (0, 100)
    .forEach (value ->  {
		
        subject.onNext (value);
			
    
		});
		

	}


}