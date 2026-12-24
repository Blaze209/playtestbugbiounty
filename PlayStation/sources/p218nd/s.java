package p218nd;

import Dd.e;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.l;

/* JADX INFO: compiled from: methodSignatureMapping.kt */
/* JADX INFO: loaded from: classes3.dex */
public abstract class s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final b f41015a = new b(null);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final d f41016b = new d(e.BOOLEAN);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final d f41017c = new d(e.CHAR);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final d f41018d = new d(e.BYTE);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final d f41019e = new d(e.SHORT);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final d f41020f = new d(e.INT);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final d f41021g = new d(e.FLOAT);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final d f41022h = new d(e.LONG);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final d f41023i = new d(e.DOUBLE);

    /* JADX INFO: compiled from: methodSignatureMapping.kt */
    public static final class a extends s {

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private final s f41024j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(s elementType) {
            super(null);
            l.g(elementType, "elementType");
            this.f41024j = elementType;
        }

        public final s i() {
            return this.f41024j;
        }
    }

    /* JADX INFO: compiled from: methodSignatureMapping.kt */
    public static final class b {
        public /* synthetic */ b(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final d a() {
            return s.f41016b;
        }

        public final d b() {
            return s.f41018d;
        }

        public final d c() {
            return s.f41017c;
        }

        public final d d() {
            return s.f41023i;
        }

        public final d e() {
            return s.f41021g;
        }

        public final d f() {
            return s.f41020f;
        }

        public final d g() {
            return s.f41022h;
        }

        public final d h() {
            return s.f41019e;
        }

        private b() {
        }
    }

    /* JADX INFO: compiled from: methodSignatureMapping.kt */
    public static final class c extends s {

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private final String f41025j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(String internalName) {
            super(null);
            l.g(internalName, "internalName");
            this.f41025j = internalName;
        }

        public final String i() {
            return this.f41025j;
        }
    }

    /* JADX INFO: compiled from: methodSignatureMapping.kt */
    public static final class d extends s {

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private final e f41026j;

        public d(e eVar) {
            super(null);
            this.f41026j = eVar;
        }

        public final e i() {
            return this.f41026j;
        }
    }

    public /* synthetic */ s(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public String toString() {
        return u.f41027a.b(this);
    }

    private s() {
    }
}
