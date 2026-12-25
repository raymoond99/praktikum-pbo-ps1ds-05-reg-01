<%-- 
    Document   : dashboard
    Created on : 15 Dec 2026, 13.31.12
    Author     : Ray
--%>

<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="java.util.Date" %>
<%
    response.setHeader("Cache-Control", "no-cache, no-store, must-revalidate");
    response.setHeader("Pragma", "no-cache");
    response.setDateHeader("Expires", 0);

    String username = (String) session.getAttribute("username");
    String namaLengkap = (String) session.getAttribute("namaLengkap");

    if (username == null) {
        response.sendRedirect("login.jsp");
        return;
    }
%>
<!DOCTYPE html>
<html>
<head>
    <title>Dashboard Terproteksi</title>
    <style>
        body { font-family: sans-serif; background: #f4f6f8; margin: 0; padding: 40px; }
        .card { background: white; max-width: 560px; margin: auto; padding: 24px; border-radius: 8px; border: 1px solid #ddd; }
        table { width: 100%; border-collapse: collapse; margin-top: 12px; }
        th, td { border: 1px solid #ddd; padding: 8px; text-align: left; font-size: 14px; }
        th { background: #f1f5f9; width: 38%; }
        .btn-logout { display: inline-block; margin-top: 16px; padding: 8px 14px; background: #dc2626; color: white; text-decoration: none; border-radius: 4px; font-size: 14px; }
    </style>
</head>
<body>
    <div class="card">
        <h2 style="margin-top: 0;">Selamat Datang, <%= namaLengkap %>!</h2>
        <p>Anda berhasil masuk menggunakan akun <strong><%= username %></strong>.</p>

        <h4>Metadata Teknis <code>HttpSession</code></h4>
        <table>
            <tr>
                <th>Session ID (JSESSIONID)</th>
                <td><code><%= session.getId() %></code></td>
            </tr>
            <tr>
                <th>Waktu Dibuat</th>
                <td><%= new Date(session.getCreationTime()) %></td>
            </tr>
            <tr>
                <th>Akses Terakhir</th>
                <td><%= new Date(session.getLastAccessedTime()) %></td>
            </tr>
            <tr>
                <th>Max Inactive Interval</th>
                <td><%= session.getMaxInactiveInterval() %> detik</td>
            </tr>
        </table>

        <a class="btn-logout" href="AuthServlet?action=logout">Logout</a>
    </div>
</body>
</html>