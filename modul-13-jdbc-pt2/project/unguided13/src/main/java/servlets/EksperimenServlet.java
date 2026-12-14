package servlets;

import classes.JDBC;
import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet(name = "EksperimenServlet", urlPatterns = {"/EksperimenServlet"})
public class EksperimenServlet extends HttpServlet {

    protected void processRequest(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        response.setContentType("text/html;charset=UTF-8");

        String menu = request.getParameter("m");
        String id = request.getParameter("id");
        String namaModel = request.getParameter("nama_model");
        String algoritma = request.getParameter("algoritma");
        String akurasiStr = request.getParameter("akurasi");

        // Validasi nilai akurasi: wajib angka antara 0 sampai 100
        double akurasi;
        try {
            if (akurasiStr == null || akurasiStr.trim().isEmpty()) {
                throw new NumberFormatException("Akurasi kosong");
            }
            akurasi = Double.parseDouble(akurasiStr.trim());
            if (akurasi < 0 || akurasi > 100) {
                throw new NumberFormatException("Akurasi di luar rentang 0-100");
            }
        } catch (NumberFormatException e) {
            if ("upd".equals(menu)) {
                response.sendRedirect("editeksperimen.jsp?id=" + id + "&error=invalid");
            } else {
                response.sendRedirect("tambaheksperimen.jsp?error=invalid");
            }
            return;
        }

        JDBC db = new JDBC();
        if (db.isConnected) {
            if ("upd".equals(menu)) {
                db.runQuery("UPDATE eksperimen SET nama_model = '" + namaModel
                        + "', algoritma = '" + algoritma
                        + "', akurasi = " + akurasi
                        + " WHERE id = '" + id + "'");
            } else {
                db.runQuery("INSERT INTO eksperimen (nama_model, algoritma, akurasi) VALUES ('"
                        + namaModel + "', '" + algoritma + "', " + akurasi + ")");
            }
            db.disconnect();
        }

        response.sendRedirect("daftareksperimen.jsp");
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        processRequest(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        processRequest(request, response);
    }
}