public class GPTCloneBench  {

public void onRequestPermissionsResult (int requestCode,@NonNull
String [] permissions,@NonNull
int [] grantResults)  {
	
    int index = (requestCode>> 16) & 0xffff;
		
    if (index != 0)  {
		
        index --;
			
        String identity = mPendingFragmentActivityResults.get (index);
			
        mPendingFragmentActivityResults.remove (index);
			
        if (identity == null)  {
			
            Log.w (TAG, "Activity result delivered for unknown Fragment.");
				
            return;
				
        
			}
        Fragment fragment = mFragments.findFragmentByIdentity (identity);
			
        if (fragment == null)  {
			
            Log.w (TAG, "Activity result no fragment exists for individual: " + identity);
				
        
			} else  {
			
            fragment.onRequestPermissionsResult (requestCode & 0xffff, permissions, grantResults);
				
        
			}
    
		}

	}


}