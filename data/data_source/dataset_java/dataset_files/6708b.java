public class GPTCloneBench  {

 public void doFilter (ServletRequest arg0, ServletResponse response, FilterChain chain) throws IOException, ServletException  {
	
    System.out.println("Checking Client ID in filter");
		
    HttpServletRequest request = (HttpServletRequest) arg0;
		
    String clientId = request.getHeader("clientId");
		
    if (!clientId.trim().equals(""))  {
		
        chain.doFilter(request, response);
			
    
		} else  {
		
        System.err.println("Client ID missing.");
			
    
		}

	}


}