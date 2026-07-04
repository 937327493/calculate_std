
import java.io.BufferedInputStream;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.FileReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.OutputStream;
import java.io.Reader;
import java.net.HttpURLConnection;
import java.net.URL;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.Scanner;


public class Test {

    private static long numApproxElements = 100000;
    private static double fpp = 0.08;
    private static int numHashFunctions;
    private static long bitmapLength;


    public static void main(String[] args) throws IOException, ClassNotFoundException, CloneNotSupportedException {
        /**
         * 什么是零拷贝？
         * 从硬盘加载数据-》磁盘缓冲区-》操作系统IO缓冲区-》应用程序 -》操作系统IO缓冲区-》磁盘
         * 经历四次CPU拷贝，四次用户态和内核态的转换
         * 在使用Channel通道技术后，可以将磁盘与操作系统缓冲区的拷贝放到DMA中，CPU变为两次拷贝
         *
         * 在使用DirectBuffer或MappedBuffer后可以直接使用本地内存，省略了CPU拷贝，成为零拷贝。
         */

        StringBuilder stringBuilder = new StringBuilder("123");

        // 文件节点流 字节流 字符流 缓冲流 对象流 转换流
        File file1 = new File(".\\wzw.txt");
        System.out.println(file1.exists());
        file1.createNewFile();
        InputStream file = new FileInputStream(file1);
        byte[] c = new byte[1024];
        file.read(c);
        System.out.println(new String(c, "utf8"));

        Path wzw1 = Paths.get(".\\wzw1.txt");
        File file2 = wzw1.toFile();
        System.out.println(file2.exists());
        file2.createNewFile();
        InputStream in = new FileInputStream(file2);
        Reader rd = new FileReader(file2);
        BufferedReader reader = new BufferedReader(rd);
        BufferedInputStream bufferedInputStream = new BufferedInputStream(in);

        OutputStream out = new FileOutputStream(file2);
        ObjectOutputStream objectOutputStream = new ObjectOutputStream(out);
        ObjectInputStream objectInputStream = new ObjectInputStream(in);
        objectOutputStream.writeObject(new String());
        objectInputStream.readObject();

        /**
         * Http的链接，最古老的HttpClient
         */
        URL url = new URL("http://www.baidu.com");
        HttpURLConnection urlC = (HttpURLConnection) url.openConnection();
        urlC.connect();
        urlC.getInputStream();

        /**
         * Tcp和Udp
         */

        A a = new A();
        A copy = a.copy();
        System.out.println(a.a == copy.a);

        System.out.println(Math.ceil(1.5));

//        InetAddress byName = InetAddress.getByName("www.baidu.com");
//        ServerSocket ss = new ServerSocket(8080, 8888, byName);
//        ss.bind(new InetSocketAddress(InetAddress.getByName(""), 8848));
//        ServerSocketChannel channel = ss.getChannel();
//        Socket socket = ss.accept();
//
//        Socket so = new Socket(InetAddress.getByName(""), 8001, InetAddress.getByName(""), 6565);
//        SocketChannel channel1 = socket.getChannel();
//
//        DatagramSocket data = new DatagramSocket(8888, InetAddress.getByName(""));
//        DatagramPacket pk = new DatagramPacket("".getBytes("utf8"), 0, 1024,  InetAddress.getByName(""), 2221);
//        data.send(pk);
        push();

        Scanner scanner = new Scanner(System.in);
        String s = scanner.nextLine();

    }


    public static void push() {

        bitmapLength = (long) (-numApproxElements * Math.log(fpp) / (Math.log(2) * Math.log(2)));
        System.out.println(bitmapLength);
        numHashFunctions = Math.max(1, (int) Math.round((double) bitmapLength / numApproxElements * Math.log(2)));
        System.out.println(numHashFunctions);
    }
}
