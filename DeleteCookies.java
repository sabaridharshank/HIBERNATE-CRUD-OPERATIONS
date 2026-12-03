package com.test;

import java.io.IOException;
import java.io.PrintWriter;
import java.util.Iterator;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.Cookie;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

public class deletecookies extends HttpServlet {
	@Override
	protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		resp.setContentType("text.html");
		PrintWriter writer = resp.getWriter();
		Cookie[] cookies = req.getCookies();
		for(Cookie c:cookies) {
			c.setMaxAge(0);
			resp.addCookie(c);
		}
		writer.print("<h1> DELETE THE COOKIES  SUCCESFULLY </h1>");
	}
	
}
