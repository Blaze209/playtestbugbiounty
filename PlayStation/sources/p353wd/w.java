package p353wd;

import java.util.List;

/* JADX INFO: compiled from: UninitializedMessageException.java */
/* JADX INFO: loaded from: classes3.dex */
public class w extends RuntimeException {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final List<String> f48373q;

    public w(q qVar) {
        super("Message was missing required fields.  (Lite runtime could not determine which fields were missing).");
        this.f48373q = null;
    }

    public k a() {
        return new k(getMessage());
    }
}
