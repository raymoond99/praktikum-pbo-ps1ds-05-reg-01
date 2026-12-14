<%-- 
    Document   : tambaheksperimen
    Created on : 13 Dec 2026, 21.09.27
    Author     : Ray
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>Tambah Eksperimen</title>
    </head>
    <body>
        <h2>Form Tambah Eksperimen</h2>

        <%
            if ("invalid".equals(request.getParameter("error"))) {
                out.print("<p style='color:red;'>Error: Nilai akurasi harus berupa angka antara 0 sampai 100!</p>");
            }
        %>

        <form method="post" action="EksperimenServlet">
            Nama Model: <input type="text" name="nama_model" maxlength="50" required /><br /><br />
            Algoritma: <input type="text" name="algoritma" maxlength="30" required /><br /><br />
            Akurasi (%): <input type="text" name="akurasi" placeholder="0 - 100" required /><br /><br />
            <input type="submit" value="Simpan" />
        </form>
        <br />
        <a href="daftareksperimen.jsp">&larr; Kembali ke Daftar Eksperimen</a>
    </body>
</html>
