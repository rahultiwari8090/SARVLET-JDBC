package servlet;
import javax.servlet.*;
import java.io.*;
public class MyServlet4 extends GenericServlet
{
    
public void service(ServletRequest request, ServletResponse response)
{
 try
 {
PrintWriter out=response.getWriter();

out.println("<html><head><title> Register Page</title><head>");
out.println("<body bgcolor=lightyellow><td><tr> <center> <h1>Register Page</h1>");
out.println("<td><tr><label>Frist Name:-</label></tr></td> <input type=text name=name placeholder=Enter the name><br><br>");
out.println("</tr></td></body></html>");
    }
catch(Exception e)
    {
e.printStackTrace();
    }
}
}