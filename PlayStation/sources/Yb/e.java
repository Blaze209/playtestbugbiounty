package Yb;

import kotlin.Metadata;

/* JADX INFO: compiled from: ViewIdHelpers.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\f\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0005\u0010\u0006R$\u0010\r\u001a\u0004\u0018\u00010\u00018\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0007\u0010\b\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR\u0014\u0010\u000f\u001a\u00020\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\b¨\u0006\u0010"}, d2 = {"LYb/e;", "LYb/f;", "<init>", "()V", "", "a", "()I", "b", "LYb/f;", "getExternalGenerator", "()LYb/f;", "setExternalGenerator", "(LYb/f;)V", "externalGenerator", "c", "defaultGenerator", "react-native-screens_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class e implements f {

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private static f externalGenerator;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final e f11368a = new e();

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private static final f defaultGenerator = new c();

    private e() {
    }

    @Override // Yb.f
    public int a() {
        f fVar = externalGenerator;
        return fVar != null ? fVar.a() : defaultGenerator.a();
    }
}
