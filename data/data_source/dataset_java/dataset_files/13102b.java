public class GPTCloneBench  {

public static void main(String[] args)  {
	
    Integer[] values =  {
		1, 2
		};
    ReplaySubject<Integer> subject = ReplaySubject.create();
		
    Observable.merge(Observable.fromArray(values), subject).subscribe(System.out::println);
		
    for (int i = 0;
		 i < 100;
		 i++)  {
		 subject.onNext(i);
			 
		}

	}


}