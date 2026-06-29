/*
 * package com.smartbusiness.dashboard.javafx.controller;
 * 
 * import javafx.fxml.FXML; import javafx.scene.control.TextArea; import
 * javafx.stage.FileChooser; import javafx.stage.Stage;
 * 
 * import org.springframework.stereotype.Controller;
 * 
 * import java.io.File; import java.io.FileOutputStream;
 * 
 * import com.itextpdf.text.Document; import com.itextpdf.text.Paragraph; import
 * com.itextpdf.text.pdf.PdfWriter;
 * 
 * import org.apache.poi.xssf.usermodel.XSSFWorkbook; import
 * org.apache.poi.xssf.usermodel.XSSFSheet;
 * 
 * @Controller public class ReportsViewController {
 * 
 * @FXML private TextArea reportArea; private String reportData = ""; //
 * ========================= // EMPLOYEE REPORT // =========================
 * 
 * @FXML public void employee() { reportData = """ EMPLOYEE REPORT
 * 
 * 
 * ID : 1 NAME : John DEPARTMENT: IT SALARY : 50000
 * 
 * 
 * ID : 2 NAME : David DEPARTMENT: HR SALARY : 60000
 * 
 * """; reportArea.setText(reportData); } // ========================= // SALES
 * REPORT // =========================
 * 
 * @FXML public void sales() { reportData = """ SALES REPORT
 * 
 * 
 * MONTH : JANUARY AMOUNT: 300000
 * 
 * 
 * MONTH : FEBRUARY AMOUNT: 500000
 * 
 * 
 * TOTAL SALES : 800000
 * 
 * """; reportArea.setText(reportData); } // ========================= //
 * INVENTORY REPORT // =========================
 * 
 * @FXML public void inventory() { reportData = """ INVENTORY REPORT
 * 
 * 
 * PRODUCT : Laptop STOCK : 20
 * 
 * 
 * PRODUCT : Mobile STOCK : 50
 * 
 * 
 * PRODUCT : Keyboard STOCK : 100
 * 
 * """; reportArea.setText(reportData); } // ========================= //
 * CUSTOMER REPORT // =========================
 * 
 * @FXML public void customer() { reportData = """ CUSTOMER REPORT
 * 
 * 
 * ID : 1 NAME : Alex CITY : Hyderabad
 * 
 * 
 * ID : 2 NAME : Peter CITY : Chennai
 * 
 * """; reportArea.setText(reportData); } // ========================= // PDF
 * DOWNLOAD // =========================
 * 
 * @FXML public void exportPDF() { try { if (reportData == null ||
 * reportData.trim().isEmpty()) {
 * reportArea.setText("Please select report first"); return; } FileChooser
 * chooser = new FileChooser(); chooser.setTitle("Save PDF");
 * chooser.getExtensionFilters().add(new
 * FileChooser.ExtensionFilter("PDF Files", "*.pdf")); File file =
 * chooser.showSaveDialog(new Stage()); if (file != null) { Document document =
 * new Document(); PdfWriter.getInstance(document, new FileOutputStream(file));
 * document.open(); document.add(new Paragraph(reportData)); document.close();
 * reportArea.setText("PDF Downloaded Successfully\n\n" +
 * file.getAbsolutePath()); } } catch (Exception e) { e.printStackTrace(); } }
 * // ========================= // EXCEL DOWNLOAD // =========================
 * 
 * @FXML public void exportExcel() { try { if (reportData == null ||
 * reportData.trim().isEmpty()) {
 * reportArea.setText("Please select report first"); return; } FileChooser
 * chooser = new FileChooser(); chooser.setTitle("Save Excel");
 * chooser.getExtensionFilters().add(new
 * FileChooser.ExtensionFilter("Excel Files", "*.xlsx")); File file =
 * chooser.showSaveDialog(new Stage()); if (file != null) { XSSFWorkbook
 * workbook = new XSSFWorkbook(); XSSFSheet sheet =
 * workbook.createSheet("Reports"); String[] lines = reportData.split("\n"); int
 * row = 0; for (String line : lines) {
 * sheet.createRow(row++).createCell(0).setCellValue(line); } FileOutputStream
 * output = new FileOutputStream(file); workbook.write(output); output.close();
 * workbook.close(); reportArea.setText("Excel Downloaded Successfully\n\n" +
 * file.getAbsolutePath()); } } catch (Exception e) { e.printStackTrace(); } } }
 */
/*
 * package com.smartbusiness.dashboard.javafx.controller;
 * 
 * import javafx.fxml.FXML; import javafx.scene.control.TextArea; import
 * javafx.stage.FileChooser; import javafx.stage.Stage;
 * 
 * import org.springframework.stereotype.Controller;
 * 
 * import java.io.File; import java.io.FileOutputStream; import java.net.URI;
 * 
 * import java.net.http.HttpClient; import java.net.http.HttpRequest; import
 * java.net.http.HttpResponse;
 * 
 * import com.itextpdf.text.Document; import com.itextpdf.text.Paragraph; import
 * com.itextpdf.text.pdf.PdfWriter;
 * 
 * import org.apache.poi.xssf.usermodel.XSSFWorkbook; import
 * org.apache.poi.xssf.usermodel.XSSFSheet;
 * 
 * @Controller public class ReportsViewController {
 * 
 * @FXML private TextArea reportArea; private String reportData = "";
 * 
 * private void loadReport(String type) { try { HttpClient client =
 * HttpClient.newHttpClient(); HttpRequest request =
 * HttpRequest.newBuilder().uri(URI.create("http://localhost:8080/api/reports/"
 * + type)) .GET().build(); HttpResponse<String> response = client.send(request,
 * HttpResponse.BodyHandlers.ofString()); reportData = response.body();
 * reportArea.setText(reportData); } catch (Exception e) { e.printStackTrace();
 * } }
 * 
 * @FXML public void employee() { loadReport("employee"); }
 * 
 * @FXML public void customer() { loadReport("customer"); }
 * 
 * @FXML public void inventory() { loadReport("inventory"); }
 * 
 * @FXML public void sales() { loadReport("sales"); } // PDF EXPORT
 * 
 * @FXML public void exportPDF() { try { if (reportData.isEmpty()) {
 * reportArea.setText("Select report first"); return; } FileChooser chooser =
 * new FileChooser(); chooser.setTitle("Save PDF");
 * chooser.getExtensionFilters().add(new FileChooser.ExtensionFilter("PDF",
 * "*.pdf")); File file = chooser.showSaveDialog(new Stage()); if (file != null)
 * { Document document = new Document(); PdfWriter.getInstance(document, new
 * FileOutputStream(file)); document.open(); document.add(new
 * Paragraph(reportData)); document.close();
 * reportArea.setText("PDF Downloaded\n" + file.getAbsolutePath()); } } catch
 * (Exception e) { e.printStackTrace(); } } // EXCEL EXPORT
 * 
 * @FXML public void exportExcel() { try { if (reportData.isEmpty()) {
 * reportArea.setText("Select report first"); return; } FileChooser chooser =
 * new FileChooser(); chooser.setTitle("Save Excel");
 * chooser.getExtensionFilters().add(new FileChooser.ExtensionFilter("Excel",
 * "*.xlsx")); File file = chooser.showSaveDialog(new Stage()); if (file !=
 * null) { XSSFWorkbook workbook = new XSSFWorkbook(); XSSFSheet sheet =
 * workbook.createSheet("Reports"); String[] data = reportData.split(","); int
 * row = 0; for (String value : data) {
 * sheet.createRow(row++).createCell(0).setCellValue(value); } FileOutputStream
 * out = new FileOutputStream(file); workbook.write(out); out.close();
 * workbook.close(); reportArea.setText("Excel Downloaded\n" +
 * file.getAbsolutePath()); } } catch (Exception e) { e.printStackTrace(); } } }
 */
package com.smartbusiness.dashboard.javafx.controller;

import javafx.fxml.FXML;
import javafx.scene.control.TextArea;
import javafx.stage.FileChooser;
import javafx.stage.Stage;

import org.springframework.stereotype.Controller;

import java.io.*;
import java.net.HttpURLConnection;
import java.net.URL;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;

import com.itextpdf.text.Document;
import com.itextpdf.text.Paragraph;
import com.itextpdf.text.pdf.PdfWriter;

import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Row;

@Controller
public class ReportsViewController {
	@FXML
	private TextArea reportArea;
	private String reportData = "";
	private final String API = "http://localhost:8080/api/reports/";
	// =========================
	// LOAD EMPLOYEE REPORT
	// =========================

	@FXML
	public void employee() {
		loadReport("employee");
	}
	// =========================
	// LOAD CUSTOMER REPORT
	// =========================

	@FXML
	public void customer() {
		loadReport("customer");
	}
	// =========================
	// LOAD SALES REPORT
	// =========================

	@FXML
	public void sales() {
		loadReport("sales");
	}
	// =========================
	// LOAD INVENTORY REPORT
	// =========================

	@FXML
	public void inventory() {
		loadReport("inventory");
	}

	private void loadReport(String type) {
		try {
			URL url = new URL(API + type);
			HttpURLConnection con = (HttpURLConnection) url.openConnection();
			con.setRequestMethod("GET");
			BufferedReader br = new BufferedReader(new InputStreamReader(con.getInputStream()));
			StringBuilder json = new StringBuilder();
			String line;
			while ((line = br.readLine()) != null) {
				json.append(line);
			}
			br.close();
			ObjectMapper mapper = new ObjectMapper();
			JsonNode array = mapper.readTree(json.toString());
			StringBuilder output = new StringBuilder();
			output.append(type.toUpperCase()).append(" REPORT\n\n");
			for (JsonNode node : array) {
				output.append(node.toString()).append("\n\n");
			}
			reportData = output.toString();
			reportArea.setText(reportData);
		} catch (Exception e) {
			e.printStackTrace();
		}
	}
	// =========================
	// EXPORT PDF
	// =========================

	@FXML
	public void exportPDF() {
		try {
			FileChooser chooser = new FileChooser();
			chooser.setTitle("Save PDF");
			chooser.getExtensionFilters().add(new FileChooser.ExtensionFilter("PDF", "*.pdf"));
			File file = chooser.showSaveDialog(new Stage());
			if (file != null) {
				Document document = new Document();
				PdfWriter.getInstance(document, new FileOutputStream(file));
				document.open();
				document.add(new Paragraph(reportData));
				document.close();
				reportArea.setText("PDF Export Completed");
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
	}
	// =========================
	// EXPORT EXCEL
	// =========================

	@FXML
	public void exportExcel() {
		try {
			FileChooser chooser = new FileChooser();
			chooser.setTitle("Save Excel");
			chooser.getExtensionFilters().add(new FileChooser.ExtensionFilter("Excel", "*.xlsx"));
			File file = chooser.showSaveDialog(new Stage());
			if (file != null) {
				XSSFWorkbook workbook = new XSSFWorkbook();
				Sheet sheet = workbook.createSheet("Report");
				String[] rows = reportData.split("\n");
				int index = 0;
				for (String value : rows) {
					Row row = sheet.createRow(index++);
					row.createCell(0).setCellValue(value);
				}
				FileOutputStream out = new FileOutputStream(file);
				workbook.write(out);
				workbook.close();
				out.close();
				reportArea.setText("Excel Export Completed");
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
	}
}