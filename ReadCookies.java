package com.test;

import java.io.IOException;
import java.io.PrintWriter;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.Cookie;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;


public class readcookies extends HttpServlet {
	@Override
	protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		PrintWriter writer = resp.getWriter();
		
		
		Cookie[] cookies = req.getCookies();
		
		if(cookies!=null) {
		for(Cookie c :cookies) {
			String name = c.getName();
			String value =c.getValue();
			
			writer.println(name+":"+value);
		}
		}
		else {
			writer.print("cookies are null cretae aa cookie");
		}
		}
	}
