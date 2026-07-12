public class GPTCloneBench  {

private void transform9()  {
	
    XSSFSheet sheetNew;
		
    HSSFSheet sheetOld;
		
    workbookNew.setForceFormulaRecalculation(workbookOld.getForceFormulaRecalculation());
		
    workbookNew.setMissingCellPolicy(workbookOld.getMissingCellPolicy());
		
    int numberOfSheets = workbookOld.getNumberOfSheets();
		
    for (int i = 0;
		 i < numberOfSheets;
		 i ++)  {
		
        sheetOld = workbookOld.getSheetAt(i);
			
        String sheetName = sheetOld.getSheetName();
			
        sheetNew = workbookNew.createSheet(sheetName);
			
        transform9(sheetOld, sheetNew);
			
    
		}

	}


}