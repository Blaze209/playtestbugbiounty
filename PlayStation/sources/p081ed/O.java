package p081ed;

import app.notifee.core.event.LogEvent;
import kotlin.enums.EnumEntries;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: ReportLevel.kt */
/* JADX INFO: loaded from: classes3.dex */
public enum O {
    IGNORE("ignore"),
    WARN(LogEvent.LEVEL_WARN),
    STRICT("strict");


    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final String f32188q;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private static final /* synthetic */ EnumEntries f32187z = p382yc.a.a(b());

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static final a f32182u = new a(null);

    /* JADX INFO: compiled from: ReportLevel.kt */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    O(String str) {
        this.f32188q = str;
    }

    public final String d() {
        return this.f32188q;
    }

    public final boolean e() {
        return this == IGNORE;
    }

    public final boolean f() {
        return this == WARN;
    }
}
