public class GPTCloneBench  {

private void transform10()  {
	
    XSSFSheet sheetNew;
		
    HSSFSheet sheetOld;
		
    workbookNew.setForceFormulaRecalculation(workbookOld.getForceFormulaRecalculation());
		
    workbookNew.setMissingCellPolicy(workbookOld.getMissingCellPolicy());
		
    for (int i = 0;
		 i < workbookOld.getNumberOfSheets();
		 i ++)  {
		
        sheetOld = workbookOld.getSheetAt(i);
			
        String name = sheetOld.getSheetName();
			
        sheetNew = workbookNew.createSheet(name);
			
        transform10(sheetOld, sheetNew);
			
    
		}

	}


}