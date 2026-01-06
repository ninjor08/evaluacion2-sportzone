package ec.edu.taller.evaluaciondos.util;

import com.lowagie.text.Document;
import com.lowagie.text.Paragraph;
import com.lowagie.text.pdf.PdfPTable;
import com.lowagie.text.pdf.PdfWriter;
import ec.edu.taller.evaluaciondos.model.Reserva;
import org.springframework.stereotype.Service;

import java.io.ByteArrayOutputStream;
import java.util.List;

@Service
public class ReservaPdfService {

    public byte[] generarListado(List<Reserva> reservas) {
        try (ByteArrayOutputStream out = new ByteArrayOutputStream()) {
            Document doc = new Document();
            PdfWriter.getInstance(doc, out);
            doc.open();

            doc.add(new Paragraph("Listado de Reservas"));

            PdfPTable tabla = new PdfPTable(6);
            tabla.addCell("ID");
            tabla.addCell("Descripcion");
            tabla.addCell("Fecha");
            tabla.addCell("Precio");
            tabla.addCell("Usuario");
            tabla.addCell("Instalacion");

            for (Reserva r : reservas) {
                tabla.addCell(String.valueOf(r.getId()));
                tabla.addCell(r.getDescripcion() != null ? r.getDescripcion() : "");
                tabla.addCell(r.getFecha() != null ? r.getFecha().toString() : "");
                tabla.addCell(r.getPrecio() != null ? r.getPrecio().toString() : "");
                tabla.addCell(r.getUsuario() != null ? r.getUsuario().getNombre() : "");
                tabla.addCell(r.getInstalacion() != null ? r.getInstalacion().getDescripcion() : "");
            }

            doc.add(tabla);
            doc.close();

            return out.toByteArray();
        } catch (Exception e) {
            throw new RuntimeException("Error al generar PDF", e);
        }
    }
}


