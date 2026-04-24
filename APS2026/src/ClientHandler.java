import java.io.*;
import java.net.Socket;
import java.util.ArrayList;

public class ClientHandler implements Runnable{

    public static ArrayList<ClientHandler> clientHandlers = new ArrayList<>();
    private Socket socket;
    private BufferedReader bufferedReader;
    private BufferedWriter bufferedWriter;
    private String usernameInspetor;


    public ClientHandler(Socket socket){

        try{
            this.socket = socket;
           this.bufferedWriter = new BufferedWriter(new OutputStreamWriter(socket.getOutputStream()));
           this.bufferedReader = new BufferedReader(new InputStreamReader(socket.getInputStream()));
           this.usernameInspetor = bufferedReader.readLine();
           clientHandlers.add(this);
           broadcastMessage("SERVIDOR: " + usernameInspetor+ " entrou no chat");


        }catch (IOException e){
            fecharTudo(socket, bufferedReader, bufferedWriter);
        }

    }




    @Override
    public void run() {

        String mensagemInspetor;

        while (socket.isConnected()){
            try{
                mensagemInspetor = bufferedReader.readLine();
                broadcastMessage(mensagemInspetor);

            } catch (IOException e) {
                fecharTudo(socket, bufferedReader, bufferedWriter);
                break;
            }
        }

    }


    public void broadcastMessage(String mensagensParaEnviar){

        for(ClientHandler clientHandler: clientHandlers){
            try{
                if (!clientHandler.usernameInspetor.equals(usernameInspetor)){
                    clientHandler.bufferedWriter.write(mensagensParaEnviar);
                    clientHandler.bufferedWriter.newLine();
                    clientHandler.bufferedWriter.flush();
                }
            }catch (IOException e){
                fecharTudo(socket, bufferedReader, bufferedWriter);
            }
        }


    }

    public void removeClientHandler(){
        clientHandlers.remove(this);
        broadcastMessage("SERVIDOR: " + usernameInspetor+ "saiu do chat");
    }



    public void fecharTudo(Socket socket, BufferedReader bufferedReader, BufferedWriter bufferedWriter){


        removeClientHandler();
        try{
            if(bufferedReader != null){
                bufferedReader.close();
            }

            if(bufferedWriter != null){
                bufferedWriter.close();

            }

            if(socket != null){
                socket.close();
            }
        }catch (IOException e){
            e.printStackTrace();
        }


    }










}
