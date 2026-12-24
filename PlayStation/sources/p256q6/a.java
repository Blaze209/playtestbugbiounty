package p256q6;

import com.facebook.react.bridge.WritableMap;

/* JADX INFO: compiled from: HeadlessJsTaskConfig.java */
/* JADX INFO: loaded from: classes2.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f44994a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final WritableMap f44995b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final long f44996c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final boolean f44997d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final e f44998e;

    public a(String str, WritableMap writableMap, long j10, boolean z10) {
        this(str, writableMap, j10, z10, f.f45014b);
    }

    WritableMap a() {
        return this.f44995b;
    }

    e b() {
        return this.f44998e;
    }

    String c() {
        return this.f44994a;
    }

    long d() {
        return this.f44996c;
    }

    boolean e() {
        return this.f44997d;
    }

    public a(String str, WritableMap writableMap, long j10, boolean z10, e eVar) {
        this.f44994a = str;
        this.f44995b = writableMap;
        this.f44996c = j10;
        this.f44997d = z10;
        this.f44998e = eVar;
    }

    public a(a aVar) {
        this.f44994a = aVar.f44994a;
        this.f44995b = aVar.f44995b.copy();
        this.f44996c = aVar.f44996c;
        this.f44997d = aVar.f44997d;
        e eVar = aVar.f44998e;
        if (eVar != null) {
            this.f44998e = eVar.copy();
        } else {
            this.f44998e = null;
        }
    }
}
