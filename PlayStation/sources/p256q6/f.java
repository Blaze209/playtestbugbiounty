package p256q6;

import kotlin.Metadata;

/* JADX INFO: compiled from: NoRetryPolicy.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0006\b\u0000\u0018\u0000 \u00052\u00020\u0001:\u0001\u0005B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\n\u001a\u00020\u0001H\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\f\u001a\u00020\u0001H\u0016¢\u0006\u0004\b\f\u0010\u000b¨\u0006\r"}, d2 = {"Lq6/f;", "Lq6/e;", "<init>", "()V", "", "a", "()Z", "", "b", "()I", "c", "()Lq6/e;", "copy", "ReactAndroid_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class f implements e {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final f f45014b = new f();

    private f() {
    }

    @Override // p256q6.e
    public boolean a() {
        return false;
    }

    @Override // p256q6.e
    public int b() {
        throw new IllegalStateException("Should not retrieve delay as canRetry is: " + a());
    }

    @Override // p256q6.e
    public e c() {
        throw new IllegalStateException("Should not update as canRetry is: " + a());
    }

    @Override // p256q6.e
    public e copy() {
        return this;
    }
}
