package Q3_Builder;

public class WebServer {
    private String host;
    private int port;
    private boolean isSSL;
    private boolean isLogging;
    private int maxThreads;

    public WebServer(String host, int port, boolean isSSL, boolean isLogging, int maxThreads) {
        this.host = host;
        this.port = port;
        this.isSSL = isSSL;
        this.isLogging = isLogging;
        this.maxThreads = maxThreads;
    }

    public void printStatus() {
        System.out.println(
            "WebServer [Host=" + host +
            ", Port=" + port +
            ", SSL=" + isSSL +
            ", Logging=" + isLogging +
            ", MaxThreads=" + maxThreads +
            "]"
        );
    }
}
