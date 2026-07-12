public class GPTCloneBench  {

public static void main (String [] args)  {
	
    List < Integer > initialNumbers = new ArrayList < Integer > ();
		
    initialNumbers.add (1);
		
    initialNumbers.add (2);
		
    Observable < Integer > observableInitial = Observable.from (initialNumbers);
		
    ReplaySubject < Integer > subject = ReplaySubject.create ();
		
    Observable < Integer > source = Observable.merge (observableInitial, subject);
		
    source.subscribe (System.out :: println);
		
    for (int i = 0;
		
    i < 100;
		 ++ i)  {
		
        int x = i;
			
        Runnable r = new Runnable()  {
			
            @Override
            public void run()  {
				
                subject.onNext(x);
					
            
				}
        
			};
        new Thread(r).start();
			
    
		}

	}


}