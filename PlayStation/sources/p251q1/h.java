package p251q1;

import java.util.Collections;
import java.util.List;
import p311u1.a;

/* JADX INFO: compiled from: HlsPlaylist.java */
/* JADX INFO: loaded from: classes.dex */
public abstract class h implements a<h> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f44702a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final List<String> f44703b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f44704c;

    protected h(String str, List<String> list, boolean z10) {
        this.f44702a = str;
        this.f44703b = Collections.unmodifiableList(list);
        this.f44704c = z10;
    }
}
