package Q3_Builder;

public class Main {
    public static void main(String[] args) {

        WebServerDirector director = new WebServerDirector();
        WebServerBuilder prodBuilder = new WebServerBuilder("prod.myapp.com", 443);
        WebServer prodServer = director.buildProductionServer(prodBuilder);
        prodServer.printStatus();

        WebServerBuilder customBuilder = new WebServerBuilder("localhost", 8080);
        WebServer customServer = customBuilder.enableLogging(true)
                .setMaxThreads(42)
                .build(); 
        customServer.printStatus();
    }
}
