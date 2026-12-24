package Y8;

import M7.C0860j;

/* JADX INFO: compiled from: com.google.android.gms:play-services-basement@@18.3.0 */
/* JADX INFO: loaded from: classes2.dex */
public class k extends Exception {
    @Deprecated
    protected k() {
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k(String str) {
        super(str);
        C0860j.g(str, "Detail message must not be empty");
    }
}
