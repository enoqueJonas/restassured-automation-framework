package com.api.filters;

import io.restassured.filter.Filter;
import io.restassured.filter.FilterContext;
import io.restassured.response.Response;
import io.restassured.specification.FilterableRequestSpecification;
import io.restassured.specification.FilterableResponseSpecification;
import org.apache.logging.log4j.Logger;
import org.apache.logging.log4j.LogManager;

public class LoggingFilter implements Filter {

    private static  final Logger logger = LogManager.getLogger(LoggingFilter.class);

    @Override
    public Response filter(FilterableRequestSpecification filterableRequestSpecification, FilterableResponseSpecification filterableResponseSpecification, FilterContext filterContext) {
        logRequest(filterableRequestSpecification);
        Response response = filterContext.next(filterableRequestSpecification, filterableResponseSpecification);
        logResponse(response);
        return response;
    }

    public void logRequest(FilterableRequestSpecification filterableResponseSpecification){
        logger.info("BASE_URI: "+ filterableResponseSpecification.getURI());
        logger.info("Request Header: "+ filterableResponseSpecification.getHeaders());
        logger.info("Payloag: "+filterableResponseSpecification.getBody());
    }

    public  void logResponse(Response response) {
        logger.info("Status Code: "+ response.getStatusCode());
        logger.info("Response Payload: "+ response.getBody());
        logger.info("Response Headers: "+response.getHeaders());
    }

}
