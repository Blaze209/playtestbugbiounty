package p133i3;

import V2.n;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* JADX INFO: renamed from: i3.e, reason: from toString */
/* JADX INFO: compiled from: ImageResult.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\r\u0018\u00002\u00020\u0001B!\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tR\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\n\u0010\fR\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\r\u0010\u000fR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0010\u0010\u0012¨\u0006\u0013"}, d2 = {"Li3/e;", "Li3/i;", "LV2/n;", "image", "Li3/f;", "request", "", "throwable", "<init>", "(LV2/n;Li3/f;Ljava/lang/Throwable;)V", "a", "LV2/n;", "()LV2/n;", "b", "Li3/f;", "()Li3/f;", "c", "Ljava/lang/Throwable;", "()Ljava/lang/Throwable;", "coil-core_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class ErrorResult implements i {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
    private final n image;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata and from toString */
    private final ImageRequest request;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata and from toString */
    private final Throwable throwable;

    public ErrorResult(n nVar, ImageRequest imageRequest, Throwable th) {
        this.image = nVar;
        this.request = imageRequest;
        this.throwable = th;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public n getImage() {
        return this.image;
    }

    @Override // p133i3.i
    /* JADX INFO: renamed from: b, reason: from getter */
    public ImageRequest getRequest() {
        return this.request;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final Throwable getThrowable() {
        return this.throwable;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ErrorResult)) {
            return false;
        }
        ErrorResult errorResult = (ErrorResult) obj;
        return l.c(this.image, errorResult.image) && l.c(this.request, errorResult.request) && l.c(this.throwable, errorResult.throwable);
    }

    public int hashCode() {
        n nVar = this.image;
        return ((((nVar == null ? 0 : nVar.hashCode()) * 31) + this.request.hashCode()) * 31) + this.throwable.hashCode();
    }

    public String toString() {
        return "ErrorResult(image=" + this.image + ", request=" + this.request + ", throwable=" + this.throwable + ')';
    }
}
