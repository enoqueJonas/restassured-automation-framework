package com.api.listeners;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.testng.*;

public class TestListener implements ITestListener, ISuiteListener {

    private static final Logger logger = LogManager.getLogger(TestListener.class);

    @Override
    public void onStart(ISuite suite){
        logger.info("Started Suite: "+suite.getName());
    }

    @Override
    public void onStart(ITestContext context) {
        logger.info("Test Element Started!!");
    }

    @Override
    public void onFinish(ITestContext context){
        logger.info("Test Element Finished!!");
        logger.info("Passed: "+context.getPassedTests().size());
        logger.warn("Skipped: "+context.getSkippedTests().size());
        logger.error("Failed: "+context.getFailedTests().size());
    }

    @Override
    public void onTestStart(ITestResult result){
        logger.info("Started!! "+result.getMethod().getMethodName());
        logger.info("Description!! "+ result.getMethod().getDescription());
    }

    @Override
    public void onTestSuccess(ITestResult result){
        logger.info("Passed!! "+result.getMethod().getMethodName());
    }

    @Override
    public void onTestFailure(ITestResult result){
        logger.info("Failed!! "+result.getMethod().getMethodName());
    }

    @Override
    public void onTestSkipped(ITestResult result){
        logger.info("Skipped!! "+result.getMethod().getMethodName());
    }

    @Override
    public void onFinish(ISuite suite){
        logger.info("Finished Suite: "+suite.getName());
    }
}
