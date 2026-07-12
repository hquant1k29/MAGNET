public class GPTCloneBench  {

public static void main(String [] args)  {
	
    ArrayList<Integer> list = new ArrayList<>(Arrays.asList(1,2));
		
    ReplaySubject<Integer> subject = ReplaySubject.create();
		
    Observable.concat(Observable.fromIterable(list), subject).subscribe(System.out::println);
		
    for (int count = 0;
		 count < 100;
		 count++)  {
		 subject.onNext(count);
			 
		}

	}


}