public class GPTCloneBench  {

public void onRequestPermissionsResult(int requestCode, String[] permissions, int[] grantResults)  {
	
    super.onRequestPermissionsResult(requestCode, permissions, grantResults);
		
    for (int i = 0;
		 i < permissions.length;
		 i++)  {
		
        if (requestCode == MY_CODE_REQUEST)  {
			
            if (grantResults[i] == PackageManager.PERMISSION_GRANTED)  {
				
                // Do something
            
				} else  {
				
                // Do something else
            
				}
        
			}
    
		}

	}


}