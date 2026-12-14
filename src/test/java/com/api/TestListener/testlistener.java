package com.api.TestListener;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

//import com.api.listeners.TestListener;

public class testlistener  implements ITestListener {
	private static final Logger logger = LogManager.getLogger(testlistener.class);

	public void onTestStart(ITestResult result) {
		logger.info("Test started" + result.getMethod().getMethodName());
		logger.info("Test Description" + result.getMethod().getDescription());
	}

	public void onTestSuccess(ITestResult result) {
		logger.info("Test successful" + result.getMethod());
		logger.info("Test Description" + result.getMethod().getDescription());

	}

	public void onTestFailure(ITestResult result) {
		logger.error("Test Failed" + result.getMethod().getDescription());
		logger.info("Test Description" + result.getMethod().getDescription());

	}

	public void onTestSkipped(ITestResult result) {
		logger.info("Test Skipped" + result.getMethod().getDescription());

		logger.info("Test Description" + result.getMethod().getDescription());
	}

	public void onFinish(ITestContext context) {
		logger.info("Test finished");
	}
}
