package servlet;

import com.itextpdf.text.Document;
import com.itextpdf.text.DocumentException;
import com.itextpdf.text.Element;
import com.itextpdf.text.Font;
import com.itextpdf.text.Paragraph;
import com.itextpdf.text.Phrase;
import com.itextpdf.text.pdf.PdfPCell;
import com.itextpdf.text.pdf.PdfPTable;
import com.itextpdf.text.pdf.PdfWriter;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import models.NumeroPrimo;
import service.PrimoService;
import service.PrimoServiceImplement;

import java.io.IOException;
import java.io.PrintWriter;
import java.util.List;

/**
 * Servlet que procesa el formulario y genera resultados
 * Puede mostrar en HTML o generar PDF según el botón presionado
 */
@WebServlet("/resultados")
public class PrimoFormularioServlet extends HttpServlet {
    
    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        // Capturar los parámetros del formulario
        String inicioStr = req.getParameter("inicio");
        String finStr = req.getParameter("fin");
        String formato = req.getParameter("formato"); // "html" o "pdf"
        
        // Convertir a enteros
        int inicio = Integer.parseInt(inicioStr);
        int fin = Integer.parseInt(finStr);
        
        // Obtener el servicio de primos
        PrimoService service = new PrimoServiceImplement();
        List<NumeroPrimo> primos = service.obtenerPrimos(inicio, fin);
        
        // Verificar qué formato se solicitó
        if ("pdf".equals(formato)) {
            // Generar PDF
            generarPDF(req, resp, inicio, fin, primos);
        } else {
            // Mostrar en HTML
            mostrarHTML(req, resp, inicio, fin, primos);
        }
    }
    
    /**
     * Muestra los resultados en formato HTML
     */
    private void mostrarHTML(HttpServletRequest req, HttpServletResponse resp, 
                            int inicio, int fin, List<NumeroPrimo> primos) throws IOException {
        resp.setContentType("text/html;charset=UTF-8");
        
        try (PrintWriter out = resp.getWriter()) {
            out.println("<!DOCTYPE html>");
            out.println("<html>");
            out.println("<head>");
            out.println("<meta charset='utf-8'>");
            out.println("<title>Resultados - Números Primos</title>");
            out.println("</head>");
            out.println("<body>");
            
            // Título con el rango
            out.println("<h1>Números Primos del " + inicio + " al " + fin + "</h1>");
            
            // Enlace para volver al formulario
            out.println("<p><a href='" + req.getContextPath() + "/'>Volver al formulario</a></p>");
            
            // Tabla con los primos
            out.println("<table border='1'>");
            out.println("<tr>");
            out.println("<th>Número Primo</th>");
            out.println("</tr>");
            
            for (NumeroPrimo primo : primos) {
                out.println("<tr>");
                out.println("<td>" + primo.getNumero() + "</td>");
                out.println("</tr>");
            }
            
            out.println("</table>");
            
            // Mostrar total
            out.println("<p><strong>Total de números primos encontrados: " + primos.size() + "</strong></p>");
            
            out.println("</body>");
            out.println("</html>");
        }
    }
    
    /**
     * Genera un PDF con los resultados
     */
    private void generarPDF(HttpServletRequest req, HttpServletResponse resp,
                           int inicio, int fin, List<NumeroPrimo> primos) throws IOException {
        // Configurar respuesta como PDF
        resp.setContentType("application/pdf");
        resp.setHeader("Content-Disposition", "attachment; filename=primos_" + inicio + "_" + fin + ".pdf");
        
        try {
            // Crear documento PDF
            Document document = new Document();
            PdfWriter.getInstance(document, resp.getOutputStream());
            document.open();
            
            // Título
            Font tituloFont = new Font(Font.FontFamily.HELVETICA, 18, Font.BOLD);
            Paragraph titulo = new Paragraph("Números Primos del " + inicio + " al " + fin, tituloFont);
            titulo.setAlignment(Element.ALIGN_CENTER);
            titulo.setSpacingAfter(20);
            document.add(titulo);
            
            // Crear tabla con 5 columnas
            PdfPTable table = new PdfPTable(5);
            table.setWidthPercentage(80);
            table.setSpacingBefore(10f);
            table.setSpacingAfter(10f);
            
            // Header de la tabla
            Font headerFont = new Font(Font.FontFamily.HELVETICA, 12, Font.BOLD);
            PdfPCell headerCell = new PdfPCell(new Phrase("Números Primos", headerFont));
            headerCell.setColspan(5);
            headerCell.setHorizontalAlignment(Element.ALIGN_CENTER);
            table.addCell(headerCell);
            
            // Agregar los números primos
            for (NumeroPrimo primo : primos) {
                PdfPCell cell = new PdfPCell(new Phrase(String.valueOf(primo.getNumero())));
                cell.setHorizontalAlignment(Element.ALIGN_CENTER);
                table.addCell(cell);
            }
            
            document.add(table);
            
            // Agregar total
            Paragraph total = new Paragraph("\nTotal de números primos: " + primos.size(), 
                    new Font(Font.FontFamily.HELVETICA, 12, Font.BOLD));
            total.setSpacingBefore(20);
            document.add(total);
            
            document.close();
            
        } catch (DocumentException e) {
            throw new IOException("Error al generar PDF", e);
        }
    }
}
