package T1;

import S8.d;
import Z0.H;
import java.nio.ByteBuffer;
import java.nio.charset.CharacterCodingException;
import java.nio.charset.CharsetDecoder;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: IcyDecoder.java */
/* JADX INFO: loaded from: classes.dex */
public final class a extends P1.c {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final Pattern f8481c = Pattern.compile("(.+?)='(.*?)';", 32);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final CharsetDecoder f8482a = d.f7951c.newDecoder();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final CharsetDecoder f8483b = d.f7950b.newDecoder();

    private String c(ByteBuffer byteBuffer) {
        try {
            String string = this.f8482a.decode(byteBuffer).toString();
            this.f8482a.reset();
            byteBuffer.rewind();
            return string;
        } catch (CharacterCodingException unused) {
            this.f8482a.reset();
            byteBuffer.rewind();
            try {
                return this.f8483b.decode(byteBuffer).toString();
            } catch (CharacterCodingException unused2) {
                return null;
            } finally {
                this.f8483b.reset();
                byteBuffer.rewind();
            }
        } catch (Throwable th) {
            this.f8482a.reset();
            byteBuffer.rewind();
            throw th;
        }
    }

    @Override // P1.c
    protected H b(P1.b bVar, ByteBuffer byteBuffer) {
        String strC = c(byteBuffer);
        byte[] bArr = new byte[byteBuffer.limit()];
        byteBuffer.get(bArr);
        String str = null;
        if (strC == null) {
            return new H(new c(bArr, null, null));
        }
        Matcher matcher = f8481c.matcher(strC);
        String str2 = null;
        for (int iEnd = 0; matcher.find(iEnd); iEnd = matcher.end()) {
            String strGroup = matcher.group(1);
            String strGroup2 = matcher.group(2);
            if (strGroup != null) {
                String strE = S8.b.e(strGroup);
                strE.hashCode();
                if (strE.equals("streamurl")) {
                    str2 = strGroup2;
                } else if (strE.equals("streamtitle")) {
                    str = strGroup2;
                }
            }
        }
        return new H(new c(bArr, str, str2));
    }
}
