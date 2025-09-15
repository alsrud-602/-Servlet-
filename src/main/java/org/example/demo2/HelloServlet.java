package org.example.demo2;

import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.PrintWriter;

@WebServlet("*.do")
public class HelloServlet extends HttpServlet {

    public void doGet(HttpServletRequest request, HttpServletResponse response) throws IOException {
        System.out.println("doGet called");
    }

    public void doPost(HttpServletRequest request, HttpServletResponse response) throws IOException {
        System.out.println("doPost called");

        BufferedReader br = request.getReader();


        String data = br.readLine();
        System.out.println("read buffer data");
        System.out.println(data);

        String uri = request.getRequestURI();
        String userAgent = request.getHeader("User-Agent");
        String contentType = request.getHeader("Content-Type");
        System.out.println(uri);
        System.out.println(userAgent);
        System.out.println(contentType);

        response.setContentType("application/json");
        PrintWriter out = response.getWriter();
        out.println("<h1>");
        out.println("good");
        out.println("</h1>");
        out.flush();
    }

}