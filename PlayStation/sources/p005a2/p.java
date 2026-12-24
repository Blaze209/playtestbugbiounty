package p005a2;

import G1.I;
import G1.InterfaceC0716q;
import S8.q;
import V1.b;
import Z0.H;
import Z0.J;
import java.util.ArrayList;
import java.util.List;
import p037c1.C;

/* JADX INFO: compiled from: SefReader.java */
/* JADX INFO: loaded from: classes.dex */
final class p {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final q f13206d = q.d(':');

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final q f13207e = q.d('*');

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List<a> f13208a = new ArrayList();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f13209b = 0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f13210c;

    /* JADX INFO: compiled from: SefReader.java */
    private static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f13211a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final long f13212b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f13213c;

        public a(int i10, long j10, int i11) {
            this.f13211a = i10;
            this.f13212b = j10;
            this.f13213c = i11;
        }
    }

    private void a(InterfaceC0716q interfaceC0716q, I i10) {
        C c10 = new C(8);
        interfaceC0716q.readFully(c10.e(), 0, 8);
        this.f13210c = c10.u() + 8;
        if (c10.q() != 1397048916) {
            i10.f2722a = 0L;
        } else {
            i10.f2722a = interfaceC0716q.getPosition() - ((long) (this.f13210c - 12));
            this.f13209b = 2;
        }
    }

    private static int b(String str) throws J {
        str.hashCode();
        switch (str) {
            case "SlowMotion_Data":
                return 2192;
            case "Super_SlowMotion_Edit_Data":
                return 2819;
            case "Super_SlowMotion_Data":
                return 2816;
            case "Super_SlowMotion_Deflickering_On":
                return 2820;
            case "Super_SlowMotion_BGM":
                return 2817;
            default:
                throw J.a("Invalid SEF name", null);
        }
    }

    private void d(InterfaceC0716q interfaceC0716q, I i10) {
        long length = interfaceC0716q.getLength();
        int i11 = this.f13210c - 20;
        C c10 = new C(i11);
        interfaceC0716q.readFully(c10.e(), 0, i11);
        for (int i12 = 0; i12 < i11 / 12; i12++) {
            c10.V(2);
            short sW = c10.w();
            if (sW == 2192 || sW == 2816 || sW == 2817 || sW == 2819 || sW == 2820) {
                this.f13208a.add(new a(sW, (length - ((long) this.f13210c)) - ((long) c10.u()), c10.u()));
            } else {
                c10.V(8);
            }
        }
        if (this.f13208a.isEmpty()) {
            i10.f2722a = 0L;
        } else {
            this.f13209b = 3;
            i10.f2722a = this.f13208a.get(0).f13212b;
        }
    }

    private void e(InterfaceC0716q interfaceC0716q, List<H.b> list) throws J {
        long position = interfaceC0716q.getPosition();
        int length = (int) ((interfaceC0716q.getLength() - interfaceC0716q.getPosition()) - ((long) this.f13210c));
        C c10 = new C(length);
        interfaceC0716q.readFully(c10.e(), 0, length);
        for (int i10 = 0; i10 < this.f13208a.size(); i10++) {
            a aVar = this.f13208a.get(i10);
            c10.U((int) (aVar.f13212b - position));
            c10.V(4);
            int iU = c10.u();
            int iB = b(c10.E(iU));
            int i11 = aVar.f13213c - (iU + 8);
            if (iB == 2192) {
                list.add(f(c10, i11));
            } else if (iB != 2816 && iB != 2817 && iB != 2819 && iB != 2820) {
                throw new IllegalStateException();
            }
        }
    }

    private static b f(C c10, int i10) throws J {
        ArrayList arrayList = new ArrayList();
        List<String> listF = f13207e.f(c10.E(i10));
        for (int i11 = 0; i11 < listF.size(); i11++) {
            List<String> listF2 = f13206d.f(listF.get(i11));
            if (listF2.size() != 3) {
                throw J.a(null, null);
            }
            try {
                arrayList.add(new b.C0138b(Long.parseLong(listF2.get(0)), Long.parseLong(listF2.get(1)), 1 << (Integer.parseInt(listF2.get(2)) - 1)));
            } catch (NumberFormatException e10) {
                throw J.a(null, e10);
            }
        }
        return new b(arrayList);
    }

    public int c(InterfaceC0716q interfaceC0716q, I i10, List<H.b> list) throws J {
        int i11 = this.f13209b;
        long j10 = 0;
        if (i11 == 0) {
            long length = interfaceC0716q.getLength();
            if (length != -1 && length >= 8) {
                j10 = length - 8;
            }
            i10.f2722a = j10;
            this.f13209b = 1;
        } else if (i11 == 1) {
            a(interfaceC0716q, i10);
        } else if (i11 == 2) {
            d(interfaceC0716q, i10);
        } else {
            if (i11 != 3) {
                throw new IllegalStateException();
            }
            e(interfaceC0716q, list);
            i10.f2722a = 0L;
        }
        return 1;
    }

    public void g() {
        this.f13208a.clear();
        this.f13209b = 0;
    }
}
