package com.api.listeners;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.testng.*;

public class TestListener implements ITestListener, ISuiteListener {

    private static final Logger logger = LogManager.getLogger(TestListener.class);

    public void onStart(ISuite suite){
        logger.info("Started Suite: "+suite.getName());
    }

    public void onStart(ITestContext context) {
        logger.info("Test Class Started!!");
    }

    public void onFinish(ITestContext context){
        logger.info("Test Class Finished!!");
        logger.info("Passed: "+context.getPassedTests());
        logger.warn("Skipped: "+context.getSkippedTests());
        logger.error("Failed: "+context.getFailedTests());
    }

    public void onTestStart(ITestResult result){
        logger.info("Started!! "+result.getMethod().getMethodName());
        logger.info("Description!! "+ result.getMethod().getDescription());
    }

    public void onTestSuccess(ITestResult result){
        logger.info("Passed!! "+result.getMethod().getMethodName());
    }

    public void onTestFailure(ITestResult result){
        logger.error("Failed!! "+result.getMethod().getMethodName());
    }

    public void onTestSkipped(ITestResult result){
        logger.info("Skipped!! "+result.getMethod().getMethodName());
    }

    public void onFinish(ISuite suite){
        logger.info("Finished Suite: "+suite.getName());
    }
}
