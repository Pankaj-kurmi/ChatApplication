package ChatApplication;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.Socket;

class Client {
    Socket socket;

     BufferedReader br;
    PrintWriter out;
    public Client() {
        try {
            System.out.println("Sending request to server");
            socket = new Socket("127.0.0.1",7777);
            System.out.println("connected to server");

            
          br = new BufferedReader( new InputStreamReader(socket.getInputStream()));
          out = new PrintWriter(socket.getOutputStream());

          startReading();
          startWriting();
        } catch (Exception e) {
            e.getStackTrace();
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
                    System.out.println("server exit the chat.");
                    break;
                }
                System.out.println("Server: " + msg );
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
        System.out.println("Client server ...");
        new Client();
    }
}
