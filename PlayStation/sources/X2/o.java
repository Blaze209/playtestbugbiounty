package X2;

import com.reactnativecommunity.clipboard.ClipboardModule;
import kotlin.Metadata;
import ze.InterfaceC3375g;

/* JADX INFO: compiled from: ExifOrientationStrategy.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\bæ\u0080\u0001\u0018\u0000 \t2\u00020\u0001:\u0001\tJ!\u0010\u0007\u001a\u00020\u00062\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0005\u001a\u00020\u0004H&¢\u0006\u0004\b\u0007\u0010\bø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\nÀ\u0006\u0001"}, d2 = {"LX2/o;", "", "", "mimeType", "Lze/g;", "source", "", "d", "(Ljava/lang/String;Lze/g;)Z", "a", "coil-core_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public interface o {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = Companion.f10647a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final o f10644b = new o() { // from class: X2.l
        @Override // X2.o
        public final boolean d(String str, InterfaceC3375g interfaceC3375g) {
            return o.b(str, interfaceC3375g);
        }
    };

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final o f10645c = new o() { // from class: X2.m
        @Override // X2.o
        public final boolean d(String str, InterfaceC3375g interfaceC3375g) {
            return o.c(str, interfaceC3375g);
        }
    };

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final o f10646d = new o() { // from class: X2.n
        @Override // X2.o
        public final boolean d(String str, InterfaceC3375g interfaceC3375g) {
            return o.g(str, interfaceC3375g);
        }
    };

    /* JADX INFO: renamed from: X2.o$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: ExifOrientationStrategy.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0017\u0010\u0005\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006¨\u0006\u0001R\u0017\u0010\u0007\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u0006¨\u0006\u0001R\u0017\u0010\b\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\b\u0010\u0006¨\u0006\u0001¨\u0006\t"}, d2 = {"LX2/o$a;", "", "<init>", "()V", "LX2/o;", "IGNORE", "LX2/o;", "RESPECT_PERFORMANCE", "RESPECT_ALL", "coil-core_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ Companion f10647a = new Companion();

        private Companion() {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    static boolean b(String str, InterfaceC3375g interfaceC3375g) {
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    static boolean c(String str, InterfaceC3375g interfaceC3375g) {
        return str != null && (kotlin.jvm.internal.l.c(str, ClipboardModule.MIMETYPE_JPEG) || kotlin.jvm.internal.l.c(str, ClipboardModule.MIMETYPE_WEBP) || kotlin.jvm.internal.l.c(str, ClipboardModule.MIMETYPE_HEIC) || kotlin.jvm.internal.l.c(str, ClipboardModule.MIMETYPE_HEIF));
    }

    /* JADX INFO: Access modifiers changed from: private */
    static boolean g(String str, InterfaceC3375g interfaceC3375g) {
        return true;
    }

    boolean d(String mimeType, InterfaceC3375g source);
}
