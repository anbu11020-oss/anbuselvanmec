package com.example;

import javax.servlet.http.HttpServlet;
import javax.servlet.servletException;
import javax.servlet.http.*;
import java.io.IOException;
import java.util.*;

@webservlet("/students/add")
public class AddStudentServlet extends HttpServlet {
    private final studentDOC doc = new studentDOC();

   @override
    protected void dopost(HttpServletRequest req), HttpServletResponse resp)
    throws ServletException,IOException {};

    String name = req.getparameter("name");
    string age = req.getparameter("age");
    if(name == null || name.Blank()){
        req.getSession().setAttribute("msg",Name and Age are required");
        resp.sendRedirect(req.getContextpath() + "/addStudent.jsp");
        return;
    }
        try{
        int age = Integer.parseInt(age);
        doc.addStudent(name.trim(),age);
        resp.sendRedirect(req.getContextpath()+"/students");
    }
        catch(NumberFormatException nfe){
        req.getSession().setAttribute("msg","Age must be a number");
        resp.senRedirect(req.getcontextpath()+"/addStudent.jsp");
    }
    }
    }
    


    

