package org.example.routes;

import org.apache.camel.builder.RouteBuilder;
import org.apache.camel.model.dataformat.JsonLibrary;

public class ApiRoute extends RouteBuilder {
    @Override
    public void configure() throws Exception {
        onException(Exception.class)
            .log("Error occurred while calling the API: ${exception.message}");

        from("timer:apiTimer?period=60000")
            .to("http://jsonplaceholder.typicode.com/todos/1")
            .unmarshal().json(JsonLibrary.Jackson)
            .process(exchange -> {
                String title = exchange.getIn().getBody(Map.class).get("title").toString();
                exchange.getIn().setBody(title.toUpperCase());
            })
            .log("Transformed title: ${body}");
    }
}