package Vc;

import kotlin.enums.EnumEntries;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: Modality.kt */
/* JADX INFO: loaded from: classes3.dex */
public enum F {
    FINAL,
    SEALED,
    OPEN,
    ABSTRACT;


    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private static final /* synthetic */ EnumEntries f10077z = p382yc.a.a(b());

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final a f10071q = new a(null);

    /* JADX INFO: compiled from: Modality.kt */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final F a(boolean z10, boolean z11, boolean z12) {
            if (z10) {
                return F.SEALED;
            }
            if (z11) {
                return F.ABSTRACT;
            }
            return z12 ? F.OPEN : F.FINAL;
        }

        private a() {
        }
    }
}
