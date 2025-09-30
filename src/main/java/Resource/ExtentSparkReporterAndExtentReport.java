package Resource;

import java.io.File;

import java.text.SimpleDateFormat;
import java.util.Date;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

public class ExtentSparkReporterAndExtentReport {
	public static ExtentReports extentReports;

	public static ExtentReports getReportObject() {
		String reportPath = System
				.getProperty("user.dir") + File.separator + "Screenshot" + File.separator + "ToolShopReport.html";

		ExtentSparkReporter sparkReport = new ExtentSparkReporter(reportPath);
		sparkReport.config().setDocumentTitle("ToolShop");
		sparkReport.config().setReportName("ToolShopReport");

		extentReports = new ExtentReports();
		extentReports.attachReporter(sparkReport);
		extentReports.setSystemInfo("Tester", "Karun Yadav");

		String windowSTime = new SimpleDateFormat("YYYY-MM-DD:HH:MM:SS").format(new Date());
		extentReports.setSystemInfo("Execution Time (Windows)", windowSTime);

		return extentReports;
	}
}
