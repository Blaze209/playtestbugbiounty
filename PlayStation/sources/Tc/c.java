package Tc;

import kotlin.enums.EnumEntries;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.l;

/* JADX INFO: compiled from: FunctionClassKind.kt */
/* JADX INFO: loaded from: classes3.dex */
public enum c {
    Function,
    SuspendFunction,
    KFunction,
    KSuspendFunction,
    UNKNOWN;


    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private static final /* synthetic */ EnumEntries f8833A = p382yc.a.a(b());

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final a f8834q = new a(null);

    /* JADX INFO: compiled from: FunctionClassKind.kt */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final c a(f functionTypeKind) {
            l.g(functionTypeKind, "functionTypeKind");
            if (l.c(functionTypeKind, f.a.f8846e)) {
                return c.Function;
            }
            if (l.c(functionTypeKind, f.d.f8849e)) {
                return c.SuspendFunction;
            }
            if (l.c(functionTypeKind, f.b.f8847e)) {
                return c.KFunction;
            }
            return l.c(functionTypeKind, f.c.f8848e) ? c.KSuspendFunction : c.UNKNOWN;
        }

        private a() {
        }
    }
}
