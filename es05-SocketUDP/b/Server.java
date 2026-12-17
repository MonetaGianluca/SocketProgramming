import java.io.IOException;
import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.InetAddress;

public class Receiver {

    private static final int RECEIVE_PORT = 1313;

    public static void main(String[] args) throws IOException {
        // Apre un socket UDP sulla porta specificata
        DatagramSocket socket = new DatagramSocket(RECEIVE_PORT);

        // Prepara il pacchetto per la ricezione
        byte[] buf = new byte[1024];
        DatagramPacket packet = new DatagramPacket(buf, buf.length);

        System.out.println("Receiver: starting on port " + RECEIVE_PORT);
        socket.receive(packet);
        String msg = new String(packet.getData(), 0, packet.getLength());
        System.out.println("Receiver, ho ricevuto il seguente messaggio " + msg);

        // Indirizzo e porta del mittente, ricavati dal pacchetto ricevuto
        InetAddress senderAddress = packet.getAddress();
        int senderPort = packet.getPort();

        // Costruisce il messaggio di risposta
        String reply = "Messaggio ricevuto: " + msg;
        byte[] replyData = reply.getBytes();

        // Crea il pacchetto di risposta e lo invia al mittente
        DatagramPacket replyPacket = new DatagramPacket(replyData, replyData.length, senderAddress, senderPort);
        socket.send(replyPacket);
        System.out.println("Receiver: risposta inviata a " + senderAddress + ":" + senderPort);

        // Chiude il socket
        socket.close();
    }
}
