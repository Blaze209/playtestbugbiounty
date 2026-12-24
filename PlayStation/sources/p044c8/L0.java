package p044c8;

import java.io.IOException;

/* JADX INFO: compiled from: com.google.android.gms:play-services-fido@@20.1.0 */
/* JADX INFO: loaded from: classes2.dex */
public final class L0 extends IOException {
    public L0(String str) {
        super(str);
    }

    public L0(String str, Throwable th) {
        super("Error in decoding CborValue from bytes", th);
    }
}
