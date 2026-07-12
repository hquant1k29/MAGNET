public class GPTCloneBench  {

private void transform4()  {
	
    String call = "transform4 ";
		
    int totalSheets = this.workbookOld.getNumberOfSheets();
		
    for (int i = 0;
		 i < totalSheets;
		 i++)  {
		
        HSSFSheet sheetOld = this.workbookOld.getSheetAt(i);
			
        XSSFSheet sheetNew = this.workbookNew.createSheet(sheetOld.getSheetName());
			
        this.transform4(sheetOld, sheetNew);
			
    
		}

	}


}