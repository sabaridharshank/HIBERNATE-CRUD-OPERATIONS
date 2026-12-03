package com.test;

import java.io.IOException;
import java.io.PrintWriter;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.Cookie;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.tomcat.util.http.CookiesWithoutEquals;


public class cookies extends HttpServlet {
// TODO Auto-generated constructor stub
@Override
protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
     	resp.setContentType("text/html");
	   PrintWriter writer = resp.getWriter();
       Cookie cookie = new Cookie("broser", "chrome");
       cookie.setMaxAge(30);
       resp.addCookie(cookie);
       
Cookie cookie2 = new Cookie("name","Sabari");
cookie2.setMaxAge(30);
resp.addCookie(cookie2);
       
       Cookie c1 = new Cookie("role","java_developer");
       c1.setMaxAge(30);
       resp.addCookie(c1);
       
       
       writer.print("<h1>Create cookies</h1>");
}
}
