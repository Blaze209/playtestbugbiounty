package p304t9;

import app.notifee.core.event.BlockStateEvent;
import app.notifee.core.event.NotificationEvent;
import com.psmobilerndraganddrop.PsMobileRnDragAndDropViewManager;

/* JADX INFO: compiled from: MessagingClientEvent.java */
/* JADX INFO: loaded from: classes2.dex */
public final class a {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private static final a f46800p = new C0540a().a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final long f46801a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f46802b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f46803c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final c f46804d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final d f46805e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final String f46806f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final String f46807g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final int f46808h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final int f46809i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final String f46810j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final long f46811k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final b f46812l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final String f46813m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final long f46814n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final String f46815o;

    /* JADX INFO: renamed from: t9.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MessagingClientEvent.java */
    public static final class C0540a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private long f46816a = 0;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private String f46817b = "";

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private String f46818c = "";

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private c f46819d = c.UNKNOWN;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private d f46820e = d.UNKNOWN_OS;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private String f46821f = "";

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private String f46822g = "";

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private int f46823h = 0;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private int f46824i = 0;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private String f46825j = "";

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private long f46826k = 0;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private b f46827l = b.UNKNOWN_EVENT;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        private String f46828m = "";

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        private long f46829n = 0;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        private String f46830o = "";

        C0540a() {
        }

        public a a() {
            return new a(this.f46816a, this.f46817b, this.f46818c, this.f46819d, this.f46820e, this.f46821f, this.f46822g, this.f46823h, this.f46824i, this.f46825j, this.f46826k, this.f46827l, this.f46828m, this.f46829n, this.f46830o);
        }

        public C0540a b(String str) {
            this.f46828m = str;
            return this;
        }

        public C0540a c(String str) {
            this.f46822g = str;
            return this;
        }

        public C0540a d(String str) {
            this.f46830o = str;
            return this;
        }

        public C0540a e(b bVar) {
            this.f46827l = bVar;
            return this;
        }

        public C0540a f(String str) {
            this.f46818c = str;
            return this;
        }

        public C0540a g(String str) {
            this.f46817b = str;
            return this;
        }

        public C0540a h(c cVar) {
            this.f46819d = cVar;
            return this;
        }

        public C0540a i(String str) {
            this.f46821f = str;
            return this;
        }

        public C0540a j(long j10) {
            this.f46816a = j10;
            return this;
        }

        public C0540a k(d dVar) {
            this.f46820e = dVar;
            return this;
        }

        public C0540a l(String str) {
            this.f46825j = str;
            return this;
        }

        public C0540a m(int i10) {
            this.f46824i = i10;
            return this;
        }
    }

    /* JADX INFO: compiled from: MessagingClientEvent.java */
    public enum b implements p139i9.c {
        UNKNOWN_EVENT(0),
        MESSAGE_DELIVERED(1),
        MESSAGE_OPEN(2);


        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private final int f46835q;

        b(int i10) {
            this.f46835q = i10;
        }

        @Override // p139i9.c
        public int a() {
            return this.f46835q;
        }
    }

    /* JADX INFO: compiled from: MessagingClientEvent.java */
    public enum c implements p139i9.c {
        UNKNOWN(0),
        DATA_MESSAGE(1),
        TOPIC(2),
        DISPLAY_NOTIFICATION(3);


        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private final int f46841q;

        c(int i10) {
            this.f46841q = i10;
        }

        @Override // p139i9.c
        public int a() {
            return this.f46841q;
        }
    }

    /* JADX INFO: compiled from: MessagingClientEvent.java */
    public enum d implements p139i9.c {
        UNKNOWN_OS(0),
        ANDROID(1),
        IOS(2),
        WEB(3);


        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private final int f46847q;

        d(int i10) {
            this.f46847q = i10;
        }

        @Override // p139i9.c
        public int a() {
            return this.f46847q;
        }
    }

    a(long j10, String str, String str2, c cVar, d dVar, String str3, String str4, int i10, int i11, String str5, long j11, b bVar, String str6, long j12, String str7) {
        this.f46801a = j10;
        this.f46802b = str;
        this.f46803c = str2;
        this.f46804d = cVar;
        this.f46805e = dVar;
        this.f46806f = str3;
        this.f46807g = str4;
        this.f46808h = i10;
        this.f46809i = i11;
        this.f46810j = str5;
        this.f46811k = j11;
        this.f46812l = bVar;
        this.f46813m = str6;
        this.f46814n = j12;
        this.f46815o = str7;
    }

    public static C0540a p() {
        return new C0540a();
    }

    @p139i9.d(tag = 13)
    public String a() {
        return this.f46813m;
    }

    @p139i9.d(tag = PsMobileRnDragAndDropViewManager.COMMAND_SHOW_DRAG_READY)
    public long b() {
        return this.f46811k;
    }

    @p139i9.d(tag = 14)
    public long c() {
        return this.f46814n;
    }

    @p139i9.d(tag = NotificationEvent.TYPE_TRIGGER_NOTIFICATION_CREATED)
    public String d() {
        return this.f46807g;
    }

    @p139i9.d(tag = 15)
    public String e() {
        return this.f46815o;
    }

    @p139i9.d(tag = PsMobileRnDragAndDropViewManager.COMMAND_CANCEL_DRAG_READY)
    public b f() {
        return this.f46812l;
    }

    @p139i9.d(tag = 3)
    public String g() {
        return this.f46803c;
    }

    @p139i9.d(tag = 2)
    public String h() {
        return this.f46802b;
    }

    @p139i9.d(tag = 4)
    public c i() {
        return this.f46804d;
    }

    @p139i9.d(tag = BlockStateEvent.TYPE_CHANNEL_GROUP_BLOCKED)
    public String j() {
        return this.f46806f;
    }

    @p139i9.d(tag = NotificationEvent.TYPE_FG_ALREADY_EXIST)
    public int k() {
        return this.f46808h;
    }

    @p139i9.d(tag = 1)
    public long l() {
        return this.f46801a;
    }

    @p139i9.d(tag = BlockStateEvent.TYPE_CHANNEL_BLOCKED)
    public d m() {
        return this.f46805e;
    }

    @p139i9.d(tag = PsMobileRnDragAndDropViewManager.COMMAND_START_DRAG)
    public String n() {
        return this.f46810j;
    }

    @p139i9.d(tag = 9)
    public int o() {
        return this.f46809i;
    }
}
