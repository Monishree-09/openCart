package utilities;

import com.aventstack.extentreports.*;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;
import testcases.BaseClass;

import java.awt.*;
import java.io.File;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;

public class ExtentReportManager implements ITestListener {

    ExtentSparkReporter sparkReport;
    ExtentReports reports;
    ExtentTest tests;
    public String repName;

    public void onStart(ITestContext context) {

        String timeStamp = new SimpleDateFormat("yyyy.MM.dd.HH.mm.ss").format(new Date());
        repName = "Test_Report_" + timeStamp + ".html";

        sparkReport = new ExtentSparkReporter("./reports/" + repName);

        sparkReport.config().setDocumentTitle("OpenCart Automation Report");
        sparkReport.config().setReportName("OpenCart Functional Testing");
        sparkReport.config().setTheme(Theme.DARK);

        reports = new ExtentReports();
        reports.attachReporter(sparkReport);

        reports.setSystemInfo("Application", "OpenCart");
        reports.setSystemInfo("Module", "Admin");
        reports.setSystemInfo("Sub Module", "Customers");
        reports.setSystemInfo("User Name", System.getProperty("user.name"));
        reports.setSystemInfo("Environment", "QA");

        String os = context.getCurrentXmlTest().getParameter("os");
        reports.setSystemInfo("Operating System", os);

        String browser = context.getCurrentXmlTest().getParameter("browser");
        reports.setSystemInfo("Browser Name", browser);

        List<String> includedGroups = context.getCurrentXmlTest().getIncludedGroups();
        if (!includedGroups.isEmpty()) {
            reports.setSystemInfo("Groups", includedGroups.toString());
        }
    }

    public void onTestSuccess(ITestResult result) {

        tests = reports.createTest(result.getMethod().getMethodName());
        tests.assignCategory(result.getMethod().getGroups());

        tests.log(Status.PASS, result.getName() + " got successfully executed");
    }

    public void onTestFailure(ITestResult result) {

        tests = reports.createTest(result.getMethod().getMethodName());
        tests.assignCategory(result.getMethod().getGroups());

        tests.log(Status.FAIL, result.getThrowable());

        try {
            String imgPath = new BaseClass().CaptureScreen(result.getName());
            tests.addScreenCaptureFromPath(imgPath);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public void onTestSkipped(ITestResult result) {

        tests = reports.createTest(result.getMethod().getMethodName());
        tests.assignCategory(result.getMethod().getGroups());

        tests.log(Status.SKIP, result.getName() + " got skipped");

        if (result.getThrowable() != null) {
            tests.log(Status.INFO, result.getThrowable().getMessage());
        }
    }

    public void onFinish(ITestContext context) {

        reports.flush();

        String pathOfReport = "./reports/" + repName; //

        File reportFile = new File(pathOfReport);

        try {
            Desktop.getDesktop().browse(reportFile.toURI());
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}