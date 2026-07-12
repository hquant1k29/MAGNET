public class GPTCloneBench  {

 
private void transform2()  {
	
    String call = "transform2 ";
		
    XSSFSheet sheetNew;
		
    HSSFSheet sheetOld;
		
    this.workbookNew.setForceFormulaRecalculation(workbookOld.getForceFormulaRecalculation());
		
    this.workbookNew.setMissingCellPolicy(workbookOld.getMissingCellPolicy());
		
    int numberOfSheets = workbookOld.getNumberOfSheets();
		
    for (int i = 0;
		 i < numberOfSheets;
		 i ++)  {
		
        sheetOld = workbookOld.getSheetAt(i);
			
        sheetNew = workbookNew.createSheet(sheetOld.getSheetName());
			
        this.transform2(sheetOld, sheetNew);
			
    
		}

	}


}