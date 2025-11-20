import java.io.*;
import java.net.*;
class client
{
    public static void main(String args[]) throws Exception
    {
        Socket soc=new Socket(InetAddress.getLocalHost(),5000);
        OutputStream os=soc.getOutputStream();
        DataOutputStream dos=new DataOutputStream(os);
        BufferedReader br=new BufferedReader(new InputStreamReader(System.in));
        InputStream is=soc.getInputStream();
        DataInputStream dis=new DataInputStream(is);
        while(true)
        {
            System.out.println("Send:");
            dos.writeUTF(br.readLine());
            System.out.println("Recieved :"+dis.readUTF());
        }
    }
}