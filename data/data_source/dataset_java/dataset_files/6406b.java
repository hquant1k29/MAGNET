public class GPTCloneBench  {

@Override
protected void onActivityResult(int requestCode, int resultCode, Intent data)  {
	
    super.onActivityResult(requestCode, resultCode, data);
		
    if (requestCode == REQ_CAMERA_IMAGE && resultCode == RESULT_OK)  {
		
        try  {
			
            Bitmap bmp = BitmapFactory.decodeFile(tempPhotoPath);
				
            imagePreview.setImageBitmap(bmp);
				
        
			} catch (Exception ex)  {
			
            ex.printStackTrace();
				
        
			}
    
		}

	}


}