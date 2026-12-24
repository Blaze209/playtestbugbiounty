package p368xd;

import kotlin.enums.EnumEntries;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.l;

/* JADX INFO: compiled from: DescriptorRenderer.kt */
/* JADX INFO: loaded from: classes3.dex */
public enum F {
    PLAIN { // from class: xd.F.b
        @Override // p368xd.F
        public String d(String string) {
            l.g(string, "string");
            return string;
        }
    },
    HTML { // from class: xd.F.a
        @Override // p368xd.F
        public String d(String string) {
            l.g(string, "string");
            return Zd.l.B(Zd.l.B(string, "<", "&lt;", false, 4, null), ">", "&gt;", false, 4, null);
        }
    };


    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private static final /* synthetic */ EnumEntries f49688w = p382yc.a.a(b());

    /* synthetic */ F(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public abstract String d(String str);
}
