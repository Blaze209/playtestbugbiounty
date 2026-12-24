package com.facebook.react.uimanager;

import java.util.Locale;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: renamed from: com.facebook.react.uimanager.f0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: PointerEvents.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\t\b\u0086\u0081\u0002\u0018\u0000 \u00042\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u0005B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\t¨\u0006\n"}, d2 = {"Lcom/facebook/react/uimanager/f0;", "", "<init>", "(Ljava/lang/String;I)V", "q", "a", "u", "v", "w", "x", "ReactAndroid_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public enum EnumC1952f0 {
    NONE,
    BOX_NONE,
    BOX_ONLY,
    AUTO;


    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private static final /* synthetic */ EnumEntries f25443z = p382yc.a.a(b());

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: com.facebook.react.uimanager.f0$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: PointerEvents.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\r\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\r\u0010\f¨\u0006\u000e"}, d2 = {"Lcom/facebook/react/uimanager/f0$a;", "", "<init>", "()V", "", "pointerEventsStr", "Lcom/facebook/react/uimanager/f0;", "c", "(Ljava/lang/String;)Lcom/facebook/react/uimanager/f0;", "pointerEvents", "", "a", "(Lcom/facebook/react/uimanager/f0;)Z", "b", "ReactAndroid_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final boolean a(EnumC1952f0 pointerEvents) {
            kotlin.jvm.internal.l.g(pointerEvents, "pointerEvents");
            return pointerEvents == EnumC1952f0.AUTO || pointerEvents == EnumC1952f0.BOX_ONLY;
        }

        public final boolean b(EnumC1952f0 pointerEvents) {
            kotlin.jvm.internal.l.g(pointerEvents, "pointerEvents");
            return pointerEvents == EnumC1952f0.AUTO || pointerEvents == EnumC1952f0.BOX_NONE;
        }

        public final EnumC1952f0 c(String pointerEventsStr) {
            if (pointerEventsStr == null) {
                return EnumC1952f0.AUTO;
            }
            Locale US = Locale.US;
            kotlin.jvm.internal.l.f(US, "US");
            String upperCase = pointerEventsStr.toUpperCase(US);
            kotlin.jvm.internal.l.f(upperCase, "toUpperCase(...)");
            return EnumC1952f0.valueOf(Zd.l.B(upperCase, "-", "_", false, 4, null));
        }

        private Companion() {
        }
    }

    public static final boolean d(EnumC1952f0 enumC1952f0) {
        return INSTANCE.a(enumC1952f0);
    }

    public static final boolean e(EnumC1952f0 enumC1952f0) {
        return INSTANCE.b(enumC1952f0);
    }

    public static final EnumC1952f0 f(String str) {
        return INSTANCE.c(str);
    }
}
