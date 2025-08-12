 //UI for Empolyee 

package crud1;

import java.io.IOException;
import java.io.PrintWriter;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

public class EmpRegistration extends HttpServlet {

     
    public void service (HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException 
    {
        response.setContentType("text/html;charset=UTF-8");
        try (PrintWriter out = response.getWriter()) 
        {
             
            out.println("<!DOCTYPE html>");
            out.println("<html>");
            out.println("<head>");
            out.println("<title>Servlet EmpRegistration</title>");            
            out.println("</head>");
            out.println("<body>");
            out.println("<h1> Employee Registration Page </h1>");
            out.println("<form action=EmpRegConf1>"); 
            out.println("<table width=400 border=1 cellspacing=0 cellspacing=10 bgcolor=lightblue>");
            out.println("<tr><td>Employee code</td><td><input type=number name=code></td></tr>");
            out.println("<tr><td>Employee Name</td><td><input type=text name=name ></td></tr>");
            out.println("<tr><td>Post of Employee</td><td><input type=text name=post ></td></tr>");
            out.println("<tr><td>Address</td><td><input type=text name=addr ></td></tr>");
            out.println("<tr><td>Contact Number</td><td><input type=number name=cont ></td></tr>");
            out.println("<tr><td><input type=submit ></th><th><input type=reset ></td></tr>");
            out.println("</table></form></center></body>");
            out.println("</html>");
        }
    
    catch(Exception e)
    {
        e.printStackTrace();
    }
    }
}