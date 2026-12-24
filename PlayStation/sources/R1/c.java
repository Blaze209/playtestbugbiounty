package R1;

import java.io.ByteArrayOutputStream;
import java.io.DataOutputStream;
import java.io.IOException;

/* JADX INFO: compiled from: EventMessageEncoder.java */
/* JADX INFO: loaded from: classes.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ByteArrayOutputStream f7660a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final DataOutputStream f7661b;

    public c() {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(512);
        this.f7660a = byteArrayOutputStream;
        this.f7661b = new DataOutputStream(byteArrayOutputStream);
    }

    private static void b(DataOutputStream dataOutputStream, String str) throws IOException {
        dataOutputStream.writeBytes(str);
        dataOutputStream.writeByte(0);
    }

    public byte[] a(a aVar) {
        this.f7660a.reset();
        try {
            b(this.f7661b, aVar.f7654q);
            String str = aVar.f7655u;
            if (str == null) {
                str = "";
            }
            b(this.f7661b, str);
            this.f7661b.writeLong(aVar.f7656v);
            this.f7661b.writeLong(aVar.f7657w);
            this.f7661b.write(aVar.f7658x);
            this.f7661b.flush();
            return this.f7660a.toByteArray();
        } catch (IOException e10) {
            throw new RuntimeException(e10);
        }
    }
}
