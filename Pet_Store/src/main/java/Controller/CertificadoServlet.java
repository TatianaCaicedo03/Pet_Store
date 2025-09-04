package Controller;
import java.io.IOException;
import java.io.OutputStream;

import com.itextpdf.text.BaseColor;
import com.itextpdf.text.Chunk;
import com.itextpdf.text.Document;
import com.itextpdf.text.DocumentException;
import com.itextpdf.text.Element;
import com.itextpdf.text.Font;
import com.itextpdf.text.Image;
import com.itextpdf.text.Paragraph;
import com.itextpdf.text.Phrase;
import com.itextpdf.text.pdf.Barcode128;
import com.itextpdf.text.pdf.PdfContentByte;
import com.itextpdf.text.pdf.PdfPCell;
import com.itextpdf.text.pdf.PdfPTable;
import com.itextpdf.text.pdf.PdfWriter;
import com.itextpdf.text.pdf.draw.LineSeparator;
import com.itextpdf.text.FontFactory;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;


import modelo.Producto;


import java.io.IOException;
import java.io.OutputStream;

import com.itextpdf.text.BaseColor;
import com.itextpdf.text.Document;
import com.itextpdf.text.Element;

import com.itextpdf.text.FontFactory;
import com.itextpdf.text.Image;
import com.itextpdf.text.PageSize;
import com.itextpdf.text.Paragraph;
import com.itextpdf.text.pdf.*;

import ClasesDAO.ProductoDAO;

/**
 * Servlet implementation class CertificadoServlet
 */
@WebServlet("/CertificadoServlet")
public class CertificadoServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public CertificadoServlet() {
        super();
        // TODO Auto-generated constructor stub
    }

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {

		
		String codigoSting = request.getParameter("codigo_barras");

		if (codigoSting == null) {
		    response.getWriter().println("No se recibió código de barras.");
		    return;
		}

		int codigo_barras = Integer.parseInt(codigoSting);

		// Buscar producto en la base de datos
		ProductoDAO dao = new ProductoDAO();
		Producto producto = dao.buscarProducto(codigo_barras);

		if (producto == null) {
		    response.getWriter().println("No se encontró el producto.");
		    return;
		}

		// Configurar respuesta como PDF
		response.setContentType("application/pdf");
		response.setHeader("Content-Disposition", "inline; filename=Certificado_" + codigo_barras + ".pdf");

		try {
		    OutputStream out = response.getOutputStream();
		    Document document = new Document(PageSize.A4, 50, 50, 50, 50);
		    PdfWriter writer = PdfWriter.getInstance(document, out);
		    document.open();

		    // ===========================
		    // LOGO Y TÍTULO
		    // ===========================
		    try {
		        // Cambia la ruta al logo real de tu proyecto
		        Image logo = Image.getInstance(getServletContext().getRealPath("/img/logo1.jpeg"));
		        logo.scaleAbsolute(100, 100);
		        logo.setAlignment(Element.ALIGN_CENTER);
		        document.add(logo);
		    } catch (Exception e) {
		        System.out.println("No se encontró el logo de PetSote.");
		    }

		    Font fontTitulo = FontFactory.getFont(FontFactory.HELVETICA_BOLD, 22, BaseColor.BLACK);
		    Paragraph titulo = new Paragraph("CERTIFICADO DE AUTENTICIDAD", fontTitulo);
		    titulo.setAlignment(Element.ALIGN_CENTER);
		    document.add(titulo);

		    Font fontSubtitulo = FontFactory.getFont(FontFactory.HELVETICA, 14, BaseColor.DARK_GRAY);
		    Paragraph subtitulo = new Paragraph("PetSote - El mundo magico de tus mascotas", fontSubtitulo);
		    subtitulo.setAlignment(Element.ALIGN_CENTER);
		    document.add(subtitulo);

		    // Línea divisoria
		    LineSeparator ls = new LineSeparator();
		    ls.setLineColor(BaseColor.LIGHT_GRAY);
		    document.add(new Chunk(ls));

		    document.add(new Paragraph(" "));
		    document.add(new Paragraph(" "));

		    // ===========================
		    // DATOS DEL PRODUCTO (EN TABLA)
		    // ===========================
		    PdfPTable tabla = new PdfPTable(2);
		    tabla.setWidthPercentage(100);
		    tabla.setSpacingBefore(10f);
		    tabla.setSpacingAfter(10f);

		    Font fontHeader = FontFactory.getFont(FontFactory.HELVETICA_BOLD, 12, BaseColor.WHITE);
		    Font fontCell = FontFactory.getFont(FontFactory.HELVETICA, 12, BaseColor.BLACK);

		    // Estilo para encabezados
		    PdfPCell cellHeader;
		    cellHeader = new PdfPCell(new Phrase("Detalle", fontHeader));
		    cellHeader.setBackgroundColor(new BaseColor(52, 152, 219)); // azul elegante
		    cellHeader.setHorizontalAlignment(Element.ALIGN_CENTER);
		    tabla.addCell(cellHeader);

		    cellHeader = new PdfPCell(new Phrase("Información", fontHeader));
		    cellHeader.setBackgroundColor(new BaseColor(52, 152, 219));
		    cellHeader.setHorizontalAlignment(Element.ALIGN_CENTER);
		    tabla.addCell(cellHeader);

		    // Nombre
		    tabla.addCell(new PdfPCell(new Phrase("Nombre del producto", fontCell)));
		    tabla.addCell(new PdfPCell(new Phrase(producto.getNombre_producto(), fontCell)));

		    // Marca
		    tabla.addCell(new PdfPCell(new Phrase("Marca", fontCell)));
		    tabla.addCell(new PdfPCell(new Phrase(producto.getMarca(), fontCell)));

		    // Código
		    tabla.addCell(new PdfPCell(new Phrase("Código de Barras", fontCell)));
		    tabla.addCell(new PdfPCell(new Phrase(String.valueOf(producto.getCodigo_barras()), fontCell)));

		    // Fecha
		    tabla.addCell(new PdfPCell(new Phrase("Fecha de emisión", fontCell)));
		    tabla.addCell(new PdfPCell(new Phrase(java.time.LocalDate.now().toString(), fontCell)));

		    document.add(tabla);

		    document.add(new Paragraph(" "));

		    // ===========================
		    // TEXTO DE CERTIFICACIÓN
		    // ===========================
		    Font fontTexto = FontFactory.getFont(FontFactory.HELVETICA, 12, BaseColor.BLACK);
		    Paragraph mensaje = new Paragraph(
		        "PetSote certifica que el producto descrito en este documento cumple con los estándares de calidad establecidos "
		        + "por nuestra empresa. Este certificado garantiza la autenticidad del producto y asegura que corresponde al "
		        + "código de barras asignado en nuestro sistema.",
		        fontTexto
		    );
		    mensaje.setAlignment(Element.ALIGN_JUSTIFIED);
		    document.add(mensaje);

		    document.add(new Paragraph(" "));
		    document.add(new Paragraph(" "));

		    // ===========================
		    // CÓDIGO DE BARRAS
		    // ===========================
		    String codString = String.valueOf(producto.getCodigo_barras());
		    PdfContentByte cb = writer.getDirectContent();
		    Barcode128 barcode = new Barcode128();
		    barcode.setCode(codString);
		    barcode.setCodeType(Barcode128.CODE128);
		    Image code128Image = barcode.createImageWithBarcode(cb, null, null);
		    code128Image.scalePercent(150);
		    code128Image.setAlignment(Element.ALIGN_CENTER);
		    document.add(code128Image);

		    document.add(new Paragraph(" "));
		    document.add(new Paragraph(" "));

		    // ===========================
		    // FIRMA
		    // ===========================
		    Font fontFirma = FontFactory.getFont(FontFactory.HELVETICA_BOLD, 12, BaseColor.BLACK);
		    Paragraph firma = new Paragraph("_______________________________________", fontFirma);
		    firma.setAlignment(Element.ALIGN_CENTER);
		    document.add(firma);

		    Paragraph responsable = new Paragraph("Responsable de Certificación - PetSote", fontTexto);
		    responsable.setAlignment(Element.ALIGN_CENTER);
		    document.add(responsable);

		    document.add(new Paragraph(" "));
		    document.add(new Paragraph(" "));

		    // ===========================
		    // PIE DE PÁGINA
		    // ===========================
		    Font fontPie = FontFactory.getFont(FontFactory.HELVETICA_OBLIQUE, 10, BaseColor.GRAY);
		    Paragraph pie = new Paragraph("PetSote © " + java.time.Year.now() + " | Cuidamos lo que más amas 🐶🐱", fontPie);
		    pie.setAlignment(Element.ALIGN_CENTER);
		    document.add(pie);

		    document.close();
		    out.close();

		} catch (Exception e) {
		    e.printStackTrace();
		}

		}

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		doGet(request, response);
	}

}
