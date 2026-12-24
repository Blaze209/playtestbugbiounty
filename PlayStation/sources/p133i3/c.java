package p133i3;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import p382yc.a;

/* JADX INFO: compiled from: CachePolicy.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000b\n\u0002\b\u000f\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0019\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\t\u0010\nR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000b\u0010\b\u001a\u0004\b\f\u0010\nj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010¨\u0006\u0011"}, d2 = {"Li3/c;", "", "", "readEnabled", "writeEnabled", "<init>", "(Ljava/lang/String;IZZ)V", "q", "Z", "d", "()Z", "u", "e", "v", "w", "x", "y", "coil-core_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public enum c {
    ENABLED(true, true),
    READ_ONLY(true, false),
    WRITE_ONLY(false, true),
    DISABLED(false, false);


    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private static final /* synthetic */ EnumEntries f36848A = a.a(b());

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    private final boolean readEnabled;

    /* JADX INFO: renamed from: u, reason: collision with root package name and from kotlin metadata */
    private final boolean writeEnabled;

    c(boolean z10, boolean z11) {
        this.readEnabled = z10;
        this.writeEnabled = z11;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final boolean getReadEnabled() {
        return this.readEnabled;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final boolean getWriteEnabled() {
        return this.writeEnabled;
    }
}
