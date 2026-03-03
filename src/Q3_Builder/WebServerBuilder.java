package Q3_Builder;

public class WebServerBuilder {
    private String host;
    private int port;
    private boolean isSSL = false; 
    private boolean isLogging = false; 
    private int maxThreads = 10; 

    public WebServerBuilder(String host, int port) {
        this.host = host;
        this.port = port;
    }   

    public WebServerBuilder enableSSL(boolean isSSL) {
        this.isSSL = isSSL;
        return this;
    }
    
    public WebServerBuilder enableLogging(boolean isLogging) {
        this.isLogging = isLogging;
        return this;
    }

    public WebServerBuilder setMaxThreads(int maxThreads) {
        this.maxThreads = maxThreads;
        return this;
    }

    public WebServer build() {
        return new WebServer(host, port, isSSL, isLogging, maxThreads);
    }
}
