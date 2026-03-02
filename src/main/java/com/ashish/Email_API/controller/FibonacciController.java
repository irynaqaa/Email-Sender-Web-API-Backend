package com.ashish.Email_API.controller;

import com.ashish.Email_API.service.FibonacciService;
import javax.ws.rs.*;
import javax.ws.rs.core.Response;

@Path("/fibonacci")
public class FibonacciController {
    private final FibonacciService fibonacciService;

    public FibonacciController(FibonacciService fibonacciService) {
        this.fibonacciService = fibonacciService;
    }

    @GET
    public Response calculateFibonacci(@QueryParam("position") Integer position) {
        if (position < 1) {
            return Response.status(400).entity("Position must be greater than or equal to 1").build();
        }
        Integer result = fibonacciService.calculateFibonacci(position);
        return Response.ok(result).build();
    }

    @POST
    @Consumes("application/json")
    @Produces("application/json")
    public Response calculateFibonacci(PositionRequest request) {
        Integer position = request.getPosition();
        if (position < 1) {
            return Response.status(400).entity(new ErrorResponse(0, "Position must be greater than or equal to 1")).build();
        }
        Integer result = fibonacciService.calculateFibonacci(position);
        return Response.ok(new ResultResponse(result)).build();
    }

    public static class PositionRequest {
        private Integer position;

        public Integer getPosition() {
            return position;
        }

        public void setPosition(Integer position) {
            this.position = position;
        }
    }

    public static class ResultResponse {
        private Integer result;

        public ResultResponse(Integer result) {
            this.result = result;
        }

        public Integer getResult() {
            return result;
        }
    }

    public static class ErrorResponse {
        private Integer result;
        private String message;

        public ErrorResponse(Integer result, String message) {
            this.result = result;
            this.message = message;
        }

        public Integer getResult() {
            return result;
        }

        public String getMessage() {
            return message;
        }
    }
}