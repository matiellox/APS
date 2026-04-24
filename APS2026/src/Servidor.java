import java.io.IOException;
import java.net.ServerSocket;
import java.net.Socket;

public class Servidor {

    private ServerSocket serverSocket;

    public Servidor(ServerSocket serverSocket){
        this.serverSocket = serverSocket;
    }

    public void comeceServidor(){

        try{

            while(!serverSocket.isClosed()){

                Socket socket = serverSocket.accept();

                System.out.println("Um novo inspetor se conectou!");

                ClientHandler clientHandler = new ClientHandler(socket);

                Thread thread = new Thread(clientHandler);
                thread.start();



            }

        } catch (IOException e) {

            e.printStackTrace();

        }

    }



    public void fecharServidor(){

        try{
            if(serverSocket != null){
                serverSocket.close();
            }
        } catch (IOException e) {
            e.printStackTrace();
        }

    }





    public static void main(String[] args) throws IOException {
        ServerSocket serverSocket = new ServerSocket(1234);
        Servidor servidor = new Servidor(serverSocket);
        servidor.comeceServidor();

    }












































}
