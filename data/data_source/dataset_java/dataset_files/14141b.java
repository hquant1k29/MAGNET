public class GPTCloneBench  {

public ResponseEntity<?> match(@PathVariable String matchId, @RequestBody String body, HttpServletRequest request, HttpServletResponse response)  {
	
    Product product = service.find(request.getProductId());
		
    
    if (product != null)  {
		
        return ResponseEntity.ok().body(product);
			
    
		} else  {
		
        return ResponseEntity.badRequest().build();
			
    
		}

	}


}