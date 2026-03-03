package Q3_Builder;

public class WebServerDirector {
    public WebServer buildProductionServer(WebServerBuilder builder) {
        return builder.enableSSL(true)
                      .enableLogging(true)
                      .setMaxThreads(100)
                      .build();
    }

    public WebServer buildTestServer(WebServerBuilder builder) {
        return builder.enableSSL(false)
                      .enableLogging(true)
                      .setMaxThreads(10)
                      .build();
    }
}
