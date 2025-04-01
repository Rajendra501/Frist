package com.rajendra;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;


import java.io.IOException;
import java.io.PrintWriter;


@SuppressWarnings("serial")
@WebServlet("/reg")
public class RajendraServlet extends HttpServlet {
   @Override
   protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
       response.setContentType("text/html");
       PrintWriter out = response.getWriter();


       String uname = request.getParameter("uname");
       String[] quals = request.getParameterValues("uqual");
       String uqual = "";
       for (String qual: quals) {
           uqual = uqual +qual + "<br>";
       }
       String ugender = request.getParameter("ugender");
       String[] uskills = request.getParameterValues("uskillSet");
       String uskillSet = "";
       for (String uskill: uskills) {
           uskillSet = uskillSet + uskill + "<br>";
       }
       String uprofession = request.getParameter("uprofession");
       String uaddress = request.getParameter("uaddress");


       out.println("<html>");
       out.println("<body>");
       out.println("<h1 style='color: red; text-align: center'>Durga Software Solutions</h1>");
       out.println("<h2 style='color: blue; text-align: center'>User Registration Details</h2>");
       out.println("<table style='margin-left: auto; margin-right: auto;' border='1'>");
       out.println("<tr><td>User Name</td><td>"+uname+"</td></tr>");
       out.println("<tr><td>User Qualifications</td><td>"+uqual+"</td></tr>");
       out.println("<tr><td>User Gender</td><td>"+ugender+"</td></tr>");
       out.println("<tr><td>User Skill Set</td><td>"+uskillSet+"</td></tr>");
       out.println("<tr><td>User Profession</td><td>"+uprofession+"</td></tr>");
       out.println("<tr><td>User Address</td><td>"+uaddress+"</td></tr>");
       out.println("</table>");
       out.println("<h3 style='text-align: center'>");
       out.println("<a href='./registrationform.html'>|User Registration Form|</a>");
       out.println("</h3></body></html>");
   }
}
