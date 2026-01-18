package com.assureIQ.base;

import java.io.FileInputStream;
import java.io.IOException;
import java.net.InetAddress;
import java.text.SimpleDateFormat;
import java.time.Duration;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;
import java.util.Properties;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.edge.EdgeOptions;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.ie.InternetExplorerDriver;
import org.testng.IRetryAnalyzer;
import org.testng.ITestResult;
import org.testng.annotations.*;

import com.assureIQ.utils.MyScreenRecorder;
import com.assureIQ.utils.TestUtil;
import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;

public class TestBase {

//	static final String ZAP_PROXY_ADDRESS = "localhost";
//	static final int ZAP_PROXY_PORT = 8080;
//	static final String ZAP_API_KEY = "5pmpmb86uvv78b8f44qt6656al";
//	private ClientApi api;

	private static int reportNumber = 0;

	protected static ThreadLocal<WebDriver> driverThreadLocal = new ThreadLocal<>();
	public static WebDriver driver;
	public static ExtentReports reports;
	protected ExtentSparkReporter sparkReporter;
	public static ExtentTest test;
	public static Properties prop;

	private String reportPath;
	private SimpleDateFormat dateFormat;
	protected String currentSysUsername = System.getProperty("user.name");
	protected static String packageName = null;

	// Constructor to initialize properties
	public TestBase() {

		String configFilePath = System.getenv("CONFIG_FILE_PATH") + "\\configuration.properties";

		// Validate the path
		if (configFilePath == null || configFilePath.isEmpty()) {
			System.out.println("Environment variable CONFIG_FILE_PATH is not set.");
			return;
		}

		prop = new Properties();
		try (FileInputStream fis = new FileInputStream(configFilePath)) {
			prop.load(fis);
			fis.close();
		} catch (IOException e) {
			System.err.println("Error loading configuration file: " + e.getMessage());
		}

//		try {
//			prop = new Properties();
//			FileInputStream ip = new FileInputStream(
//					System.getProperty("user.dir") + "./configs/configuration.properties");
//			prop.load(ip);
//			ip.close();
//		} catch (FileNotFoundException e) {
//			e.printStackTrace();
//		} catch (IOException e) {
//			e.printStackTrace();
//		}
	}

	@BeforeSuite(alwaysRun = true)
	public void setUp() throws IOException {
		dateFormat = new SimpleDateFormat("yyyy-MM-dd_HH.mm.ss");

//		String proxyServerUrl = ZAP_PROXY_ADDRESS + ":" + ZAP_PROXY_PORT;
//		Proxy proxy = new Proxy();
//		proxy.setHttpProxy(proxyServerUrl);
//		proxy.setSslProxy(proxyServerUrl);

		ChromeOptions options = new ChromeOptions();
//		options.setAcceptInsecureCerts(true);
//		options.setProxy(proxy);

		if (prop.getProperty("OQName").equalsIgnoreCase("Process_Manager")) {
			reportNumber++;
			reportPath = System.getProperty("user.dir") + "./TestReports/" + reportNumber + "_"
					+ prop.getProperty("ProductCode") + "_" + prop.getProperty("OQName") + "_"
					+ prop.getProperty("OperationalQualification") + "_" + this.getClass().getSimpleName()
					+ prop.getProperty("TestAutomation") + prop.getProperty("browser") + "_"
					+ dateFormat.format(new Date()) + ".html";
		}

		packageName = getClass().getPackageName();

		// Initialize ExtentReports
		sparkReporter = new ExtentSparkReporter(reportPath);
		String imagepath = System.getProperty("user.dir") + "./Screenshots";
		reports = new ExtentReports();
		reports.setMediaResolverPath(new String[] { imagepath });
		sparkReporter.loadXMLConfig(System.getenv("CONFIG_FILE_PATH") + "\\spark-config.xml");
		reports.attachReporter(sparkReporter);
		sparkReporter.config().setTheme(Theme.STANDARD);
		sparkReporter.config().setTimeStampFormat("dd-MM-yyyy hh:mm:ss");

		InetAddress address = InetAddress.getLocalHost();
		reports.setSystemInfo("Automation Tester", currentSysUsername);
		reports.setSystemInfo("Operating System", System.getProperty("os.name"));
		reports.setSystemInfo("Host Name", address.getHostName());
		reports.setSystemInfo("IP Address", address.getHostAddress());

		// Initialize WebDriver
//		initializeDriver();
		String browserName = prop.getProperty("browser").toLowerCase();
		Map<String, Object> prefs = new HashMap<>();
		prefs.put("credentials_enable_service", false);
		prefs.put("profile.password_manager_enabled", false);

		switch (browserName) {
		case "chrome":

			options.setExperimentalOption("excludeSwitches", new String[] { "enable-automation" });
			options.setExperimentalOption("prefs", prefs);
			driverThreadLocal.set(new ChromeDriver(options));
			break;
		case "firefox":
			driverThreadLocal.set(new FirefoxDriver());
			break;
		case "edge":
			EdgeOptions edgeOptions = new EdgeOptions();
			edgeOptions.setCapability("prefs", prefs);
			driverThreadLocal.set(new EdgeDriver(edgeOptions));
			break;
		case "internetexplorer":
			driverThreadLocal.set(new InternetExplorerDriver());
			break;
		default:
			throw new RuntimeException("Browser is not supported");
		}
		driver = driverThreadLocal.get();
		driver.manage().window().maximize();
		driver.manage().deleteAllCookies();
		driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(TestUtil.PAGE_LOAD_TIMEOUT));
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(TestUtil.IMPLICIT_WAIT));

		if (prop.getProperty("screenRecording").equalsIgnoreCase("YES")) {
			MyScreenRecorder.startRecording(this.getClass().getSimpleName());
		}

//		api = new ClientApi(ZAP_PROXY_ADDRESS, ZAP_PROXY_PORT, ZAP_API_KEY);
	}

	@AfterClass(alwaysRun = true)
	public void tearDown() {
		MyScreenRecorder.stopRecording();

		if (driverThreadLocal.get() != null) {
			driverThreadLocal.get().quit();
			driverThreadLocal.remove();
		}

		if (reports != null) {
			reports.flush();
		}

//		if (api != null) {
//			String title = "Product EPIQ 3.1.0 assure-iq OWASP ZAP Security Test Report";
//			String template = "traditional-html";
//			String description = "This is assure-iq ZAP Security Test";
//			String reportfilename = "assure-iq-ZAP-report.html";
//			String targetFolder = System.getProperty("user.dir") + "_" + dateFormat.format(new Date());
//			System.out.println("Current working directory in Selenium : " + targetFolder);
//
//			try {
//				ApiResponse response = api.reports.generate(title, template, null, description, null, null, null, null,
//						null, null, reportfilename, null, targetFolder);
//				System.out.println("ZAP Report: " + response.toString());
//			} catch (ClientApiException e) {
//				e.printStackTrace();
//			}
//		}
	}

	public class RetryAnalyzer implements IRetryAnalyzer {
		private int retryCount = 0;
		private static final int maxRetryCount = 3;

		@Override
		public boolean retry(ITestResult result) {
			if (retryCount < maxRetryCount) {
				retryCount++;
				System.out.println("Retrying test " + result.getName() + " for the " + retryCount + " time.");
				return true;
			}
			return false;
		}
	}

	public void reportConfiguration(String reportName, String productName, String productVersion, String productCode,
			String applicationURL) {
		sparkReporter.config().setReportName("Operational Qualification Execution - " + prop.getProperty(reportName));
		reports.setSystemInfo("Product Name", prop.getProperty(productName));
		reports.setSystemInfo("Version", prop.getProperty(productVersion));
		reports.setSystemInfo("Product Code", prop.getProperty(productCode));
		reports.setSystemInfo("Application URL", prop.getProperty(applicationURL));
	}
}
