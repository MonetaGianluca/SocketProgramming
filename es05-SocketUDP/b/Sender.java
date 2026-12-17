import java.io.IOException;
import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.InetAddress;
import java.util.Scanner;

public class Sender {

    private static final String SERVER_HOST = "localhost";
    private static final int SERVER_PORT = 1313;

    public static void main(String[] args) throws IOException {
        // Apre un socket UDP su una porta libera scelta dal sistema
        DatagramSocket socket = new DatagramSocket();

        // Indirizzo del server
        InetAddress serverAddress = InetAddress.getByName(SERVER_HOST);

        // Messaggio da inviare
        String msg = new Scanner(System.in).nextLine();
        byte[] data = msg.getBytes();

        // Crea il pacchetto e lo invia al server
        DatagramPacket packet = new DatagramPacket(data, data.length, serverAddress, SERVER_PORT);
        socket.send(packet);
        System.out.println("messaggio inviato:" + msg);

        // Prepara il pacchetto per ricevere la risposta
        byte[] buf = new byte[1024];
        DatagramPacket replyPacket = new DatagramPacket(buf, buf.length);

        // Attende la risposta
        socket.receive(replyPacket);
        String reply = new String(replyPacket.getData(), 0, replyPacket.getLength());
        System.out.println("risposta ricevuta:" + reply);

        // Chiude il socket
        socket.close();
    }
}
