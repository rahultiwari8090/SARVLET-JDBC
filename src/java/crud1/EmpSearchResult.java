 

package crud1;

import java.io.IOException;
import java.io.PrintWriter;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import DB.*;
 
public class EmpSearchResult extends HttpServlet {

  
   
    public void service (HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        response.setContentType("text/html;charset=UTF-8");
        try (PrintWriter out = response.getWriter()) {
            
                String code=request.getParameter("code");
                DBConnection db=new DBConnection();
                db.stmt=db.con.createStatement();
                db.rst=db.stmt.executeQuery("select* from emp_info where ecode='"+code+"'");
                if (db.rst.next())
                {
                    out.println("<html><head><title>Employee Search</title></head>");
                    out.println("<body><center>");
                    out.println("<form action=UpdateDelete>");
                    out.println("<table width=400 border=1 bgcolor=lightyellow cellspacing=0 cellpadding=10>");
                     out.println("<tr><td>Employee Code</td><td><input type=number value="+db.rst.getString(1)+" name=code></td></tr>");
                     out.println("<tr><td>Employee Name</td> <td><input type=text value="+db.rst.getString(2)+" name=name></td></tr>");
                     out.println("<tr><td>Employee Post</td><td><input type=text value="+db.rst.getString(3)+" name=post></td></tr>");
                     out.println("<tr><td>Employee Address</td><td><input type=text value="+db.rst.getString(4)+" name=addr></td></tr>");
                     out.println("<tr><td>Employee contact</td><td><input type=number value="+db.rst.getString(5)+" name=cont></td></tr>");
                     out.println("<tr><td><input type=submit value=Update name=opr></td><td><input type=submit value=Delete name=opr></td></tr>");
                    
                }
            }
        catch(Exception e)
        {
         e.printStackTrace();
        }
    }

     
}