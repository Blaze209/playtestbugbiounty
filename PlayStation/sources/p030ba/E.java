package p030ba;

import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.Socket;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: ProxyHandshaker.java */
/* JADX INFO: loaded from: classes2.dex */
class E {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f22045a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f22046b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final F f22047c;

    public E(String str, int i10, F f10) {
        this.f22045a = str;
        this.f22046b = i10;
        this.f22047c = f10;
    }

    private void a(StringBuilder sb2) {
        for (Map.Entry<String, List<String>> entry : this.f22047c.a().entrySet()) {
            String key = entry.getKey();
            for (String str : entry.getValue()) {
                if (str == null) {
                    str = "";
                }
                sb2.append(key);
                sb2.append(": ");
                sb2.append(str);
                sb2.append("\r\n");
            }
        }
    }

    private void b(StringBuilder sb2) {
        String strC = this.f22047c.c();
        if (strC == null || strC.length() == 0) {
            return;
        }
        String strD = this.f22047c.d();
        if (strD == null) {
            strD = "";
        }
        String str = String.format("%s:%s", strC, strD);
        sb2.append("Proxy-Authorization: Basic ");
        sb2.append(C1742b.a(str));
        sb2.append("\r\n");
    }

    private String c() {
        String str = String.format("%s:%d", this.f22045a, Integer.valueOf(this.f22046b));
        StringBuilder sb2 = new StringBuilder();
        sb2.append("CONNECT ");
        sb2.append(str);
        sb2.append(" HTTP/1.1");
        sb2.append("\r\n");
        sb2.append("Host: ");
        sb2.append(str);
        sb2.append("\r\n");
        a(sb2);
        b(sb2);
        sb2.append("\r\n");
        return sb2.toString();
    }

    private void f(InputStream inputStream) throws IOException {
        String strO = C1760u.o(inputStream, "UTF-8");
        if (strO == null || strO.length() == 0) {
            throw new IOException("The response from the proxy server does not contain a status line.");
        }
        String[] strArrSplit = strO.split(" +", 3);
        if (strArrSplit.length < 2) {
            throw new IOException("The status line in the response from the proxy server is badly formatted. The status line is: " + strO);
        }
        if ("200".equals(strArrSplit[1])) {
            return;
        }
        throw new IOException("The status code in the response from the proxy server is not '200 Connection established'. The status line is: " + strO);
    }

    private void g(Socket socket) throws IOException {
        InputStream inputStream = socket.getInputStream();
        f(inputStream);
        i(inputStream);
    }

    private void h(Socket socket) throws IOException {
        byte[] bArrD = C1760u.d(c());
        OutputStream outputStream = socket.getOutputStream();
        outputStream.write(bArrD);
        outputStream.flush();
    }

    private void i(InputStream inputStream) throws IOException {
        while (true) {
            int i10 = 0;
            while (true) {
                int i11 = inputStream.read();
                if (i11 == -1) {
                    throw new EOFException("The end of the stream from the proxy server was reached unexpectedly.");
                }
                if (i11 == 10) {
                    if (i10 != 0) {
                        break;
                    } else {
                        return;
                    }
                } else if (i11 != 13) {
                    i10++;
                } else {
                    int i12 = inputStream.read();
                    if (i12 == -1) {
                        throw new EOFException("The end of the stream from the proxy server was reached unexpectedly after a carriage return.");
                    }
                    if (i12 == 10) {
                        if (i10 != 0) {
                            break;
                        } else {
                            return;
                        }
                    }
                    i10 += 2;
                }
            }
        }
    }

    String d() {
        return this.f22045a;
    }

    public void e(Socket socket) throws IOException {
        h(socket);
        g(socket);
    }
}
