package G1;

import T8.AbstractC1093y;
import Z0.C1273q;
import Z0.C1276u;
import android.net.Uri;
import app.notifee.core.event.BlockStateEvent;
import app.notifee.core.event.NotificationEvent;
import com.psmobilerndraganddrop.PsMobileRnDragAndDropViewManager;
import java.lang.reflect.Constructor;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import p192m2.C2974b;
import p192m2.C2977e;
import p192m2.C2980h;
import p192m2.C2982j;

/* JADX INFO: renamed from: G1.l, reason: case insensitive filesystem */
/* JADX INFO: compiled from: DefaultExtractorsFactory.java */
/* JADX INFO: loaded from: classes.dex */
public final class C0711l implements u {

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private static final int[] f2850r = {5, 4, 12, 8, 3, 10, 9, 11, 6, 2, 0, 1, 7, 16, 15, 14, 17, 18, 19, 20, 21};

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private static final a f2851s = new a(new a.InterfaceC0042a() { // from class: G1.j
        @Override // G1.C0711l.a.InterfaceC0042a
        public final Constructor a() {
            return C0711l.k();
        }
    });

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private static final a f2852t = new a(new a.InterfaceC0042a() { // from class: G1.k
        @Override // G1.C0711l.a.InterfaceC0042a
        public final Constructor a() {
            return C0711l.l();
        }
    });

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f2853b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f2854c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f2855d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f2856e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f2857f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f2858g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f2859h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f2860i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private int f2861j;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private int f2863l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private AbstractC1093y<C1276u> f2864m;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private int f2868q;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private int f2862k = 1;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private int f2865n = 112800;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private d2.r.a f2867p = new p054d2.g();

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private boolean f2866o = true;

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: G1.l$a */
    /* JADX INFO: compiled from: DefaultExtractorsFactory.java */
    static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final InterfaceC0042a f2869a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final AtomicBoolean f2870b = new AtomicBoolean(false);

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private Constructor<? extends InterfaceC0715p> f2871c;

        /* JADX INFO: renamed from: G1.l$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: DefaultExtractorsFactory.java */
        public interface InterfaceC0042a {
            Constructor<? extends InterfaceC0715p> a();
        }

        public a(InterfaceC0042a interfaceC0042a) {
            this.f2869a = interfaceC0042a;
        }

        private Constructor<? extends InterfaceC0715p> b() {
            synchronized (this.f2870b) {
                if (this.f2870b.get()) {
                    return this.f2871c;
                }
                try {
                    return this.f2869a.a();
                } catch (ClassNotFoundException unused) {
                    this.f2870b.set(true);
                    return this.f2871c;
                } catch (Exception e10) {
                    throw new RuntimeException("Error instantiating extension", e10);
                }
            }
        }

        public InterfaceC0715p a(Object... objArr) {
            Constructor<? extends InterfaceC0715p> constructorB = b();
            if (constructorB == null) {
                return null;
            }
            try {
                return constructorB.newInstance(objArr);
            } catch (Exception e10) {
                throw new IllegalStateException("Unexpected error creating extractor", e10);
            }
        }
    }

    private void i(int i10, List<InterfaceC0715p> list) {
        switch (i10) {
            case 0:
                list.add(new C2974b());
                break;
            case 1:
                list.add(new C2977e());
                break;
            case 2:
                list.add(new C2980h((this.f2854c ? 2 : 0) | ((this.f2855d | (this.f2853b ? 1 : 0)) == true ? 1 : 0)));
                break;
            case 3:
                list.add(new H1.b((this.f2854c ? 2 : 0) | this.f2856e | (this.f2853b ? 1 : 0)));
                break;
            case 4:
                InterfaceC0715p interfaceC0715pA = f2851s.a(Integer.valueOf(this.f2857f));
                if (interfaceC0715pA == null) {
                    list.add(new L1.d(this.f2857f));
                } else {
                    list.add(interfaceC0715pA);
                }
                break;
            case BlockStateEvent.TYPE_CHANNEL_BLOCKED /* 5 */:
                list.add(new M1.c());
                break;
            case BlockStateEvent.TYPE_CHANNEL_GROUP_BLOCKED /* 6 */:
                list.add(new Y1.e(this.f2867p, (this.f2866o ? 0 : 2) | this.f2858g));
                break;
            case NotificationEvent.TYPE_TRIGGER_NOTIFICATION_CREATED /* 7 */:
                list.add(new Z1.f((this.f2854c ? 2 : 0) | this.f2861j | (this.f2853b ? 1 : 0)));
                break;
            case NotificationEvent.TYPE_FG_ALREADY_EXIST /* 8 */:
                list.add(new p005a2.h(this.f2867p, this.f2860i | (this.f2866o ? 0 : 32)));
                list.add(new p005a2.m(this.f2867p, (this.f2866o ? 0 : 16) | this.f2859h));
                break;
            case 9:
                list.add(new p022b2.d());
                break;
            case PsMobileRnDragAndDropViewManager.COMMAND_START_DRAG /* 10 */:
                list.add(new p192m2.C());
                break;
            case PsMobileRnDragAndDropViewManager.COMMAND_SHOW_DRAG_READY /* 11 */:
                if (this.f2864m == null) {
                    this.f2864m = AbstractC1093y.z();
                }
                list.add(new p192m2.J(this.f2862k, !this.f2866o ? 1 : 0, this.f2867p, new p037c1.I(0L), new C2982j(this.f2863l, this.f2864m), this.f2865n));
                break;
            case PsMobileRnDragAndDropViewManager.COMMAND_CANCEL_DRAG_READY /* 12 */:
                list.add(new p207n2.b());
                break;
            case 14:
                list.add(new O1.a(this.f2868q));
                break;
            case 15:
                InterfaceC0715p interfaceC0715pA2 = f2852t.a(new Object[0]);
                if (interfaceC0715pA2 != null) {
                    list.add(interfaceC0715pA2);
                }
                break;
            case 16:
                list.add(new I1.b(!this.f2866o ? 1 : 0, this.f2867p));
                break;
            case 17:
                list.add(new p038c2.a());
                break;
            case 18:
                list.add(new p222o2.a());
                break;
            case 19:
                list.add(new K1.a());
                break;
            case 20:
                int i11 = this.f2859h;
                if ((i11 & 2) == 0 && (i11 & 4) == 0) {
                    list.add(new N1.a());
                    break;
                }
                break;
            case 21:
                list.add(new J1.a());
                break;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static Constructor<? extends InterfaceC0715p> k() {
        if (Boolean.TRUE.equals(Class.forName("androidx.media3.decoder.flac.FlacLibrary").getMethod("isAvailable", new Class[0]).invoke(null, new Object[0]))) {
            return Class.forName("androidx.media3.decoder.flac.FlacExtractor").asSubclass(InterfaceC0715p.class).getConstructor(Integer.TYPE);
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static Constructor<? extends InterfaceC0715p> l() {
        return Class.forName("androidx.media3.decoder.midi.MidiExtractor").asSubclass(InterfaceC0715p.class).getConstructor(new Class[0]);
    }

    @Override // G1.u
    public synchronized InterfaceC0715p[] d() {
        return f(Uri.EMPTY, new HashMap());
    }

    @Override // G1.u
    public synchronized InterfaceC0715p[] f(Uri uri, Map<String, List<String>> map) {
        InterfaceC0715p[] interfaceC0715pArr;
        try {
            int[] iArr = f2850r;
            ArrayList arrayList = new ArrayList(iArr.length);
            int iB = C1273q.b(map);
            if (iB != -1) {
                i(iB, arrayList);
            }
            int iC = C1273q.c(uri);
            if (iC != -1 && iC != iB) {
                i(iC, arrayList);
            }
            for (int i10 : iArr) {
                if (i10 != iB && i10 != iC) {
                    i(i10, arrayList);
                }
            }
            interfaceC0715pArr = new InterfaceC0715p[arrayList.size()];
            for (int i11 = 0; i11 < arrayList.size(); i11++) {
                InterfaceC0715p sVar = arrayList.get(i11);
                if (this.f2866o && !(sVar.d() instanceof p005a2.h) && !(sVar.d() instanceof p005a2.m) && !(sVar.d() instanceof p192m2.J) && !(sVar.d() instanceof I1.b) && !(sVar.d() instanceof Y1.e)) {
                    sVar = new p054d2.s(sVar, this.f2867p);
                }
                interfaceC0715pArr[i11] = sVar;
            }
        } catch (Throwable th) {
            throw th;
        }
        return interfaceC0715pArr;
    }

    @Override // G1.u
    @Deprecated
    /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
    public synchronized C0711l e(boolean z10) {
        this.f2866o = z10;
        return this;
    }

    public synchronized C0711l m(int i10) {
        this.f2868q = i10;
        return this;
    }

    @Override // G1.u
    /* JADX INFO: renamed from: n, reason: merged with bridge method [inline-methods] */
    public synchronized C0711l a(d2.r.a aVar) {
        this.f2867p = aVar;
        return this;
    }
}
