public class GPTCloneBench  {

public void onRequestPermissionsResult(int requestCode, String[] permissions, int[] grantResults)  {
	
    super.onRequestPermissionsResult(requestCode, permissions, grantResults);
		
    if (requestCode == MY_PERMISSIONS_REQUEST_READ_EXTERNAL_STORAGE)  {
		
        if (grantResults.length > 0 && grantResults[0] == PackageManager.PERMISSION_GRANTED)  {
			
            readExternalStorage();
				
        
			}
    
		}

	}


}