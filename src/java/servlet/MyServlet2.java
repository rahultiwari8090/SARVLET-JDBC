 //program to creating a servlet by extending GenericServlet class(Generic Servlet)
package servlet;
import javax.servlet.*;
import java.io.*;
public class MyServlet2 extends GenericServlet
{
    
public void service(ServletRequest request, ServletResponse response)
{
 try
 {
PrintWriter out=response.getWriter();
out.println("<html><head><title>Generic Servlet</title><head>");
out.println("<body bgcolor=lightgreen><h1> this is generic Servlet</h1>");
out.println("<h2>Generic Servlet can run on any Protocol</h2>");
out.println("</body></html>");
    }
catch(Exception e)
    {
e.printStackTrace();
    }
}
}

 
  
   

 

