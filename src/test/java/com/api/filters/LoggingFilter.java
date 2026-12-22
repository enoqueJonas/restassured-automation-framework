package com.api.filters;

import io.restassured.filter.Filter;
import io.restassured.filter.FilterContext;
import io.restassured.http.Header;
import io.restassured.http.Headers;
import io.restassured.response.Response;
import io.restassured.specification.FilterableRequestSpecification;
import io.restassured.specification.FilterableResponseSpecification;
import org.apache.logging.log4j.Logger;
import org.apache.logging.log4j.LogManager;

import java.util.Locale;
import java.util.Set;

public class LoggingFilter implements Filter {

    private static  final Logger logger = LogManager.getLogger(LoggingFilter.class);

    private static final Set SAFE_HEADERS = Set.of(
            "content-type",
            "accept",
            "content-length"
    );

    @Override
    public Response filter(FilterableRequestSpecification filterableRequestSpecification, FilterableResponseSpecification filterableResponseSpecification, FilterContext filterContext) {
        logRequest(filterableRequestSpecification);
        Response response = filterContext.next(filterableRequestSpecification, filterableResponseSpecification);
        logResponse(response);
        return response;
    }

    public void logRequest(FilterableRequestSpecification filterableResponseSpecification){
        logger.info("BASE_URI: "+ filterableResponseSpecification.getURI());
        Headers allHeaders = filterableResponseSpecification.getHeaders();

        for(Header header : allHeaders){
            if(!SAFE_HEADERS.contains((header.getName().toLowerCase(Locale.ROOT)))){
                continue;
            }
            logger.info(header.getName()+" : "+header.getValue());
        }
    }

    public  void logResponse(Response response) {
        Headers allHeaders = response.getHeaders();
        logger.info("Status Code: "+ response.getStatusCode());
        for(Header header : allHeaders){
            if(!SAFE_HEADERS.contains((header.getName().toLowerCase(Locale.ROOT)))){
                continue;
            }
            logger.info(header.getName()+" : "+header.getValue());
        }
    }

}
