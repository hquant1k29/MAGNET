public class GPTCloneBench  {

 public static void main (String [] args)  {
	
    List < Integer > initialNumbers = new LinkedList < Integer > ();
		
    initialNumbers.add (1);
		
    initialNumbers.add (2);
		
    Observable < Integer > observableInitial = Observable.from (initialNumbers);
		
    BehaviorSubject < Integer > subject = BehaviorSubject.create ();
		
    Observable < Integer > source = Observable.merge (observableInitial, subject);
		
    source.subscribeOn(AndroidSchedulers.mainThread()).subscribe (System.out :: println, Throwable::printStackTrace);
		
    for (int i = 0;
		
    i < 100;
		 ++ i)  {
		
        subject.onNext (i);
			
    
		}

	}


}