package com.api.filters;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import io.restassured.filter.Filter;
import io.restassured.filter.FilterContext;
import io.restassured.response.Response;
import io.restassured.specification.FilterableRequestSpecification;
import io.restassured.specification.FilterableResponseSpecification;

public class loggingfilters implements Filter {
	 private static final Logger logger=LogManager.getLogger(loggingfilters.class);
	 
		public Response filter(FilterableRequestSpecification requestSpec, FilterableResponseSpecification responseSpec,
				FilterContext ctx) {
			logrequest(requestSpec);
			Response response=ctx.next(requestSpec, responseSpec);
			logresponse(response);
			return response;
		}
	   
		public void logrequest(FilterableRequestSpecification requestSpec) {
			logger.info("Base Path"+requestSpec.getBasePath());
			logger.info("Base URI"+requestSpec.getBaseUri());
			logger.info("Content-Type"+requestSpec.getContentType());
		}
		public void logresponse(Response response) {
			logger.info("Response content type"+response.getContentType());
			logger.info("Response headets"+response.getHeaders());
			logger.info("Response body"+response.getBody());
			logger.info(response.getStatusCode());
		}
}
