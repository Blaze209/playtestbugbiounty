package p075e7;

import com.github.penfeizhou.animation.io.Reader;
import java.io.IOException;
import org.aomedia.avif.android.AvifDecoder;
import p091f7.a;

/* JADX INFO: compiled from: AVIFParser.java */
/* JADX INFO: loaded from: classes2.dex */
public class c {
    public static boolean a(Reader reader) {
        try {
            return AvifDecoder.isAvifImage((reader instanceof a ? (a) reader : new a(reader)).a());
        } catch (IOException unused) {
            return false;
        }
    }
}
