package ayuntamiento.vehiculos.service;

import ayuntamiento.vehiculos.common.PropertiesUtil;
import ayuntamiento.vehiculos.controller.StadisticsController;
import ayuntamiento.vehiculos.model.Vehicle;

import com.itextpdf.io.font.constants.StandardFonts;
import com.itextpdf.kernel.colors.ColorConstants;
import com.itextpdf.kernel.font.PdfFont;
import com.itextpdf.kernel.font.PdfFontFactory;
import com.itextpdf.kernel.pdf.PdfDocument;
import com.itextpdf.kernel.pdf.PdfPage;
import com.itextpdf.kernel.pdf.PdfReader;
import com.itextpdf.kernel.pdf.PdfWriter;
import com.itextpdf.kernel.pdf.canvas.PdfCanvas;

import java.awt.Desktop;
import java.util.List;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;

import java.time.LocalDate;
import java.time.Period;
import java.time.format.DateTimeFormatter;

import com.itextpdf.io.image.ImageData;
import com.itextpdf.io.image.ImageDataFactory;
import com.itextpdf.kernel.geom.PageSize;
import com.itextpdf.kernel.pdf.xobject.PdfImageXObject;
import com.itextpdf.layout.element.Image;

import javax.imageio.ImageIO;
import java.awt.image.BufferedImage;
import java.io.ByteArrayOutputStream;

import javafx.embed.swing.SwingFXUtils;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.SnapshotParameters;
import javafx.scene.image.WritableImage;

/**
 *
 * @author Cristian
 */
public class PDFService {

    private int total;
    private int own;
    private int rent;

    private VehicleService vehicleS;
    private List<Vehicle> vehiclesList;
    private List<Vehicle> firstPageVehicles;
    private List<Vehicle> remainingVehicles;
    private PdfImageXObject xObject;

    private static final String ITV_DATE_FORMAT = PropertiesUtil.getProperty("ITV_DATE_FORMAT");
    private static final DateTimeFormatter itvformatter = DateTimeFormatter.ofPattern(ITV_DATE_FORMAT);

    private static final String DATE_FORMAT = PropertiesUtil.getProperty("DATE_FORMAT");
    private static final DateTimeFormatter dateformatter = DateTimeFormatter.ofPattern(DATE_FORMAT);

    public PDFService() {
        vehicleS = new VehicleService();
    }

    public void printAll() {
        vehiclesList = vehicleS.findAll();
        firstPageVehicles = vehiclesList.stream().limit(22).toList();
        remainingVehicles = vehiclesList.stream().skip(22).toList();

        total = vehiclesList.size();

        vehiclesList.forEach(v -> {
            if ("Propio".equals(v.getModelo())) {
                own++;
            } else {
                rent++;
            }
        });
        print();
    }

    private void print() {

        File templatePDF = null;
        File addTemplate;

        try {
            templatePDF = copyResourceToTempFile("ayuntamiento/vehiculos/template/base.pdf", "plantilla");
            InputStream inputStream = PDFService.class.getClassLoader().getResourceAsStream("ayuntamiento/vehiculos/template/base.pdf");

            if (inputStream == null) {
                throw new FileNotFoundException("Archivo no encontrado");
            }
        } catch (IOException ex) {
            // HAY QUE MANDARLO HACIA ARRIBA
            System.out.println("FALLO 1");
        }

        // Determinar la ruta de descargas dependiendo del sistema operativo
        String userHome = System.getProperty("user.home");
        String downloadsFolder = userHome + File.separator + "Downloads" + File.separator + "Informe-Vehiculos-"
                + LocalDate.now().format(dateformatter) + ".pdf";

        // Crear PdfCanvas para dibujar texto
        try ( // Leer el PDF existente
                PdfDocument pdfDocument = new PdfDocument(
                        new PdfReader(templatePDF),
                        new PdfWriter(downloadsFolder))) {
            PdfPage page = pdfDocument.getPage(1);
            PdfCanvas canvas = new PdfCanvas(page);

            writeDate(canvas);
            writeLabels(canvas);
            writeTable(canvas);

            // Añadir las diferentes páginas 
            addTemplate = copyResourceToTempFile("ayuntamiento/vehiculos/template/add.pdf", "add");

            for (int i = 0; i < remainingVehicles.size(); i += 27) {
                List<Vehicle> pageVehicles = remainingVehicles.subList(
                        i, Math.min(i + 27, remainingVehicles.size())
                );

                try ( // Abrimos la plantilla de página adicional
                        PdfDocument tempAddDoc = new PdfDocument(new PdfReader(addTemplate))) {
                    PdfPage templatePage = tempAddDoc.getPage(1).copyTo(pdfDocument);
                    pdfDocument.addPage(templatePage);
                } catch (Exception ex) {
                    // HAY QUE MANDARLO HACIA ARRIBA
                    System.out.println("FALLO 2." + i + " " + ex.getCause() + " " + ex.getMessage());
                }

                // Obtenemos el canvas de la nueva página añadida
                PdfPage newPage = pdfDocument.getPage(pdfDocument.getNumberOfPages());
                canvas = new PdfCanvas(newPage);
                writeAddTable(canvas, pageVehicles);
            }
        } catch (Exception ex) {
            // HAY QUE MANDARLO HACIA ARRIBA
            System.out.println("FALLO 2 " + ex.getCause() + " " + ex.getMessage());
        }

        // Abrir el PDF generado automáticamente
        File pdfFile = new File(downloadsFolder);
        if (pdfFile.exists()) {
            if (Desktop.isDesktopSupported()) {
                try {
                    Desktop.getDesktop().open(pdfFile);
                } catch (Exception ex) {
                    // HAY QUE MANDARLO HACIA ARRIBA
                    System.out.println("FALLO 4 " + ex.getCause() + " " + ex.getMessage());
                };
            }
        }
    }

    private void writeDate(PdfCanvas canvas) throws IOException {
        canvas.beginText();
        PdfFont font = PdfFontFactory.createFont(StandardFonts.HELVETICA);
        canvas.setFontAndSize(font, 12);
        canvas.setFillColor(ColorConstants.WHITE);

        String date = LocalDate.now().format(DateTimeFormatter.ofPattern("dd/MM/yyyy"));

        float x = 445f;
        float y = 649f;
        canvas.moveText(x, y);
        canvas.showText(date);

        canvas.endText();
    }

    private void writeLabels(PdfCanvas canvas) throws IOException {
        canvas.beginText();

        PdfFont font = PdfFontFactory.createFont(StandardFonts.TIMES_ROMAN);
        canvas.setFontAndSize(font, 10);
        canvas.setFillColor(ColorConstants.BLACK);

        float x = 84f;
        float y = 596f;

        canvas.moveText(x, y);
        canvas.showText(String.valueOf(total));
        canvas.moveText(53f, 0);
        canvas.showText(String.valueOf(own));
        canvas.moveText(62f, 0);
        canvas.showText(String.valueOf(rent));

        canvas.endText();
    }

    private void writeTable(PdfCanvas canvas) throws IOException {
        canvas.beginText();

        PdfFont font = PdfFontFactory.createFont(StandardFonts.TIMES_ROMAN);
        canvas.setFontAndSize(font, 10);
        canvas.setFillColor(ColorConstants.BLACK);

        float x = 81f;
        float y = 547f;

        canvas.moveText(x, y);

        //En descripción se pueden poner diferentes espacios dependiendo de la necesidadc
        firstPageVehicles.forEach(v -> {

            canvas.showText(v.getMatricula());
            canvas.moveText(66f, 0);
            canvas.showText(v.getMarca());
            canvas.moveText(56f, 0);
            canvas.showText(v.getModelo());
            canvas.moveText(50f, 0);
            canvas.showText(getProblemByDate(v.getItvDate(), v.getItvDate()));
            canvas.moveText(168f, 0);
            canvas.showText(v.getItv());
            canvas.moveText(65f, 0);
            canvas.showText(v.getItv());

            canvas.moveText(-405f, -20.65f);
        });

        canvas.endText();
    }

    private void writeAddTable(PdfCanvas canvas, List<Vehicle> pageVehicles) throws IOException {
        canvas.beginText();

        PdfFont font = PdfFontFactory.createFont(StandardFonts.TIMES_ROMAN);
        canvas.setFontAndSize(font, 10);
        canvas.setFillColor(ColorConstants.BLACK);

        float x = 81f;
        float y = 630f;

        canvas.moveText(x, y);

        //En descripción se pueden poner diferentes espacios dependiendo de la necesidadc
        pageVehicles.forEach(v -> {

            canvas.showText(v.getMatricula());
            canvas.moveText(66f, 0);
            canvas.showText(v.getMarca());
            canvas.moveText(56f, 0);
            canvas.showText(v.getModelo());
            canvas.moveText(50f, 0);
            canvas.showText(getProblemByDate(v.getItvDate(), v.getItvDate()));
            canvas.moveText(168f, 0);
            canvas.showText(v.getItv());
            canvas.moveText(65f, 0);
            canvas.showText(v.getItv());

            canvas.moveText(-405f, -20.65f);
        });

        canvas.endText();
    }

    // Copiar plantilla desde resources a archivo temporal
    private File copyResourceToTempFile(String resourcePath, String tempFileName) throws IOException {
        InputStream inputStream = PDFService.class.getClassLoader().getResourceAsStream(resourcePath);
        if (inputStream == null) {
            throw new FileNotFoundException("No se encontró el recurso: " + resourcePath);
        }

        File tempFile = File.createTempFile(tempFileName, ".pdf");
        tempFile.deleteOnExit();

        try (OutputStream out = new FileOutputStream(tempFile)) {
            byte[] buffer = new byte[1024];
            int bytesRead;
            while ((bytesRead = inputStream.read(buffer)) != -1) {
                out.write(buffer, 0, bytesRead);
            }
        }

        return tempFile;
    }

    private String getProblemByDate(LocalDate itv, LocalDate insurance) {
        Period itvPeriod = Period.between(LocalDate.now(), itv);
        Period insurancePeriod = Period.between(LocalDate.now(), insurance);

        int years = itvPeriod.getYears();
        int months = itvPeriod.getMonths();
        int days = itvPeriod.getDays();

        String result = "";

        if (years == 0 && ((months > 1 && months <= 5)
                || (months == 1 && days >= 1))) {
            result = "ITV en " + (months + 1) + " meses";
        } else if (years == 0 && (months < 1
                || (months == 1 && days == 0))) {
            result = "ITV en 1 mes";
        }

        years = insurancePeriod.getYears();
        months = insurancePeriod.getMonths();
        days = insurancePeriod.getDays();

        if (!result.isBlank()) {
            result += " y ";
        } else {
            result += "               ";
        }

        if (years == 0 && ((months > 1 && months <= 5)
                || (months == 1 && days >= 1))) {
            result += "Seguro en " + (months + 1) + " meses";
        } else if (years == 0 && (months < 1
                || (months == 1 && days == 0))) {
            result += "Seguro en 1 mes";
        }

        if (result.isBlank()) {
            result += "               ";
        }

        return result;
    }
}
