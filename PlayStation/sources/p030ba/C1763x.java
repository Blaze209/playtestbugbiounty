package p030ba;

import java.util.List;
import java.util.Map;

/* JADX INFO: renamed from: ba.x, reason: case insensitive filesystem */
/* JADX INFO: compiled from: OpeningHandshakeException.java */
/* JADX INFO: loaded from: classes2.dex */
public class C1763x extends T {

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final M f22286u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private final Map<String, List<String>> f22287v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private final byte[] f22288w;

    C1763x(S s10, String str, M m10, Map<String, List<String>> map) {
        this(s10, str, m10, map, null);
    }

    C1763x(S s10, String str, M m10, Map<String, List<String>> map, byte[] bArr) {
        super(s10, str);
        this.f22286u = m10;
        this.f22287v = map;
        this.f22288w = bArr;
    }
}
