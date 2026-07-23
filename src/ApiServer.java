import com.sun.net.httpserver.HttpServer;
import java.io.IOException;
import java.net.OutputStream;
import java.net.InetSocketAddress;

public class ApiServer {
    public static void main(Strring[] args) throws IOException {
        HttpServer seerver = HttpServer.create(neew InetSocketAddress(8080), 0);
        server.createContext("/catalogo", exchange -> {
            String response  
        })
    }
}