public class GPTCloneBench  {

public void changed (ObservableValue < ? extends Mission.State > observableValue, Mission.State state, Mission.State newState)  {
	
    if (newState.equals (Mission.State.SUCCEEDED))  {
		
        dialog.show ();
			
        dialog.toFront ();
			
    
		}

	}


}