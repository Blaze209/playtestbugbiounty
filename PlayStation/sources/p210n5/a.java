package p210n5;

import F4.d;
import android.net.Uri;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* JADX INFO: compiled from: AnimationFrameCacheKey.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0002\b\t\u0018\u0000 \r2\u00020\u0001:\u0001\nB\u001b\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\n\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0013\u001a\u00020\u00042\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011H\u0096\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0015\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0015\u0010\u0016R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u0017R\u0014\u0010\u0019\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0018¨\u0006\u001a"}, d2 = {"Ln5/a;", "LF4/d;", "", "imageId", "", "deepEquals", "<init>", "(IZ)V", "Landroid/net/Uri;", "uri", "a", "(Landroid/net/Uri;)Z", "", "c", "()Ljava/lang/String;", "b", "()Z", "", "o", "equals", "(Ljava/lang/Object;)Z", "hashCode", "()I", "Z", "Ljava/lang/String;", "animationUriString", "animated-base_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class a implements d {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final boolean deepEquals;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final String animationUriString;

    public a(int i10, boolean z10) {
        this.deepEquals = z10;
        this.animationUriString = "anim://" + i10;
    }

    @Override // F4.d
    public boolean a(Uri uri) {
        l.g(uri, "uri");
        String string = uri.toString();
        l.f(string, "toString(...)");
        return Zd.l.H(string, this.animationUriString, false, 2, null);
    }

    @Override // F4.d
    public boolean b() {
        return false;
    }

    @Override // F4.d
    /* JADX INFO: renamed from: c, reason: from getter */
    public String getAnimationUriString() {
        return this.animationUriString;
    }

    @Override // F4.d
    public boolean equals(Object o10) {
        if (!this.deepEquals) {
            return super.equals(o10);
        }
        if (this == o10) {
            return true;
        }
        if (o10 == null || !l.c(a.class, o10.getClass())) {
            return false;
        }
        return l.c(this.animationUriString, ((a) o10).animationUriString);
    }

    @Override // F4.d
    public int hashCode() {
        return !this.deepEquals ? super.hashCode() : this.animationUriString.hashCode();
    }
}
