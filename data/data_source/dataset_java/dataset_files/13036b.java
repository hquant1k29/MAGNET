public class GPTCloneBench  {

private void transform5()  {
	
    XSSFSheet sheetNew;
		
    HSSFSheet sheetOld;
		
    workbookNew.setForceFormulaRecalculation(workbookOld.getForceFormulaRecalculation());
		
    workbookNew.setMissingCellPolicy(workbookOld.getMissingCellPolicy());
		
    for (int i = 0;
		 i < workbookOld.getNumberOfSheets();
		 i ++)  {
		
        sheetOld = workbookOld.getSheetAt(i);
			
        sheetNew = workbookNew.createSheet(sheetOld.getSheetName());
			
        transform5(sheetOld, sheetNew);
			
    
		}

	}


}