package ChatApplication;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.ServerSocket;
import java.net.Socket;

class Server {
    //constructor of server class
    ServerSocket  server; // used to stablish conn between server and client side
    Socket socket;
    BufferedReader br;
    PrintWriter out;


    public Server(){
      try{
          server = new ServerSocket(7777);
          System.out.println("server accepted connection");
          System.out.println("waiting ...");
          socket= server.accept();

          br = new BufferedReader( new InputStreamReader(socket.getInputStream()));
          out = new PrintWriter(socket.getOutputStream());

          startReading();
          startWriting();
      }
      catch(Exception e){
        e.getMessage();
      }
    }
    public void startReading(){

        // making of thread to read 
        Runnable r1= ()->{
            System.out.println("Reader Started");
            while (true) {
               try{
                 String msg = br.readLine();
                if (msg.equals("exit")) {
                    System.out.println("client exit the chat.");
                    socket.close();
                    break;
                }
                System.out.println("Client: " + msg );
               }
               catch(Exception e){
                e.getCause();
               }
            }
        };
        new Thread(r1).start();

    }
    public void startWriting(){
        System.out.println("writer started");
        Runnable r2 = ()->{
            while (true) {
            try {
                BufferedReader br1 = new BufferedReader( new InputStreamReader(System.in));
                String content = br1.readLine();
                out.println(content);
                out.flush();
            } catch (Exception e) {
                e.getStackTrace();
            }
        }
     };
        new Thread(r2).start();

    }
    public static void main(String[] args) {
        System.out.println("Server site is stating ...");
        new Server();
    }
}
