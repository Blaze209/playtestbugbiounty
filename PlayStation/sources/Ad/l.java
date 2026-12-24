package Ad;

import Vc.I;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: constantValues.kt */
/* JADX INFO: loaded from: classes3.dex */
public abstract class l extends g<p262qc.E> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final a f560b = new a(null);

    /* JADX INFO: compiled from: constantValues.kt */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final l a(String message) {
            kotlin.jvm.internal.l.g(message, "message");
            return new b(message);
        }

        private a() {
        }
    }

    /* JADX INFO: compiled from: constantValues.kt */
    public static final class b extends l {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final String f561c;

        public b(String message) {
            kotlin.jvm.internal.l.g(message, "message");
            this.f561c = message;
        }

        @Override // Ad.g
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public Od.i a(I module) {
            kotlin.jvm.internal.l.g(module, "module");
            return Od.l.d(Od.k.f6741C0, this.f561c);
        }

        @Override // Ad.g
        public String toString() {
            return this.f561c;
        }
    }

    public l() {
        super(p262qc.E.f45250a);
    }

    @Override // Ad.g
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public p262qc.E b() {
        throw new UnsupportedOperationException();
    }
}
