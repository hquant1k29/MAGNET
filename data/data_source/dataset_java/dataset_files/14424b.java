public class GPTCloneBench  {

public void dispatchEvent (Event event)  {
	
    assert(event != null) : "Event object is null!";
		
    CancellableEvent cancellableEvent = eventCheck(event);
		
    eventIterator(event, true, cancellableEvent);
		
    eventIterator(event, false, cancellableEvent);
		

	}


}