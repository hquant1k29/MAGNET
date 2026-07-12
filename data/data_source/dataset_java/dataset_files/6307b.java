public class GPTCloneBench  {

@Override
protected void onActivityResult(int requestCode, int resultCode, Intent data)  {
	
    super.onActivityResult(requestCode, resultCode, data);
		
    if (requestCode == CAMERA_PIC_REQUEST)  {
		
        try  {
			
            Bitmap capturedPhoto = BitmapFactory.decodeFile(cameraDir + "/captured.jpg");
				
            imageView.setImageBitmap(capturedPhoto);
				
        
			} catch (Exception e)  {
			
            e.printStackTrace();
				
        
			}
    
		}

	}


}