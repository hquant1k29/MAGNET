public class GPTCloneBench  {

public void onRequestPermissionsResult(int requestCode, String[] permissions, int[] grantResults)  {
	
    if (requestCode == PERMISSIONS_REQUEST_CODE)  {
		
        for (int result : grantResults)  {
			
            if (result != PackageManager.PERMISSION_GRANTED)  {
				
                showError();
					
                return;
					
            
				}
        
			}
    
		}

	}


}