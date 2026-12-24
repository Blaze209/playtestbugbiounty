package androidx.camera.camera2;

import A.G;
import A.H;
import A.U;
import A.r1;
import android.content.Context;
import androidx.camera.camera2.Camera2Config;
import java.util.Set;
import p249q.C3129x;
import p249q.J0;
import p249q.O0;
import p354x.C3234f0;
import p354x.C3252q;
import p354x.C3253s;
import p354x.C3260z;

/* JADX INFO: loaded from: classes.dex */
public final class Camera2Config {

    public static final class DefaultProvider implements C3260z.b {
        @Override // p354x.C3260z.b
        public C3260z getCameraXConfig() {
            return Camera2Config.c();
        }
    }

    public static C3260z c() {
        H.a aVar = new H.a() { // from class: o.a
            @Override // A.H.a
            public final H a(Context context, U u10, C3252q c3252q, long j10) {
                return new C3129x(context, u10, c3252q, j10);
            }
        };
        G.a aVar2 = new G.a() { // from class: o.b
            @Override // A.G.a
            public final G a(Context context, Object obj, Set set) {
                return Camera2Config.d(context, obj, set);
            }
        };
        return new C3260z.a().c(aVar).d(aVar2).g(new r1.c() { // from class: o.c
            @Override // A.r1.c
            public final r1 a(Context context) {
                return Camera2Config.e(context);
            }
        }).a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ G d(Context context, Object obj, Set set) throws C3234f0 {
        try {
            return new J0(context, obj, set);
        } catch (C3253s e10) {
            throw new C3234f0(e10);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ r1 e(Context context) {
        return new O0(context);
    }
}
