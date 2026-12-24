package androidx.media3.session.legacy;

import android.media.AudioAttributes;
import android.util.SparseIntArray;
import app.notifee.core.event.BlockStateEvent;
import app.notifee.core.event.NotificationEvent;
import com.psmobilerndraganddrop.PsMobileRnDragAndDropViewManager;
import java.util.Arrays;
import java.util.Locale;
import java.util.Objects;
import p037c1.C1774a;

/* JADX INFO: compiled from: AudioAttributesCompat.java */
/* JADX INFO: loaded from: classes.dex */
public class a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final SparseIntArray f19403b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    static boolean f19404c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final int[] f19405d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final InterfaceC0238a f19406a;

    /* JADX INFO: renamed from: androidx.media3.session.legacy.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: AudioAttributesCompat.java */
    public interface InterfaceC0238a {

        /* JADX INFO: renamed from: androidx.media3.session.legacy.a$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: AudioAttributesCompat.java */
        public interface InterfaceC0239a {
            InterfaceC0239a a(int i10);

            InterfaceC0238a b();

            InterfaceC0239a c(int i10);

            InterfaceC0239a d(int i10);

            InterfaceC0239a e(int i10);
        }

        int a();

        int b();

        int c();

        int g();
    }

    /* JADX INFO: compiled from: AudioAttributesCompat.java */
    public static class c extends b {

        /* JADX INFO: renamed from: androidx.media3.session.legacy.a$c$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: AudioAttributesCompat.java */
        static class C0241a extends b.C0240a {
            C0241a() {
            }

            @Override // androidx.media3.session.legacy.a.InterfaceC0238a.InterfaceC0239a
            public InterfaceC0238a b() {
                return new c(this.f19409a.build());
            }

            @Override // androidx.media3.session.legacy.a.InterfaceC0238a.InterfaceC0239a
            /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
            public C0241a e(int i10) {
                this.f19409a.setUsage(i10);
                return this;
            }
        }

        c(AudioAttributes audioAttributes) {
            super(audioAttributes, -1);
        }
    }

    /* JADX INFO: compiled from: AudioAttributesCompat.java */
    public static class e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final InterfaceC0238a.InterfaceC0239a f19418a;

        public e() {
            if (a.f19404c) {
                this.f19418a = new d.C0242a();
            } else {
                this.f19418a = new c.C0241a();
            }
        }

        public a a() {
            return new a(this.f19418a.b());
        }

        public e b(int i10) {
            this.f19418a.d(i10);
            return this;
        }

        public e c(int i10) {
            this.f19418a.a(i10);
            return this;
        }

        public e d(int i10) {
            this.f19418a.c(i10);
            return this;
        }

        public e e(int i10) {
            this.f19418a.e(i10);
            return this;
        }
    }

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f19403b = sparseIntArray;
        sparseIntArray.put(5, 1);
        sparseIntArray.put(6, 2);
        sparseIntArray.put(7, 2);
        sparseIntArray.put(8, 1);
        sparseIntArray.put(9, 1);
        sparseIntArray.put(10, 1);
        f19405d = new int[]{0, 1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14, 16};
    }

    a(InterfaceC0238a interfaceC0238a) {
        this.f19406a = interfaceC0238a;
    }

    static int e(boolean z10, int i10, int i11) {
        if ((i10 & 1) == 1) {
            return z10 ? 1 : 7;
        }
        if ((i10 & 4) == 4) {
            return z10 ? 0 : 6;
        }
        switch (i11) {
            case 0:
            case 1:
            case PsMobileRnDragAndDropViewManager.COMMAND_CANCEL_DRAG_READY /* 12 */:
            case 14:
            case 16:
                return 3;
            case 2:
                return 0;
            case 3:
                return z10 ? 0 : 8;
            case 4:
                return 4;
            case BlockStateEvent.TYPE_CHANNEL_BLOCKED /* 5 */:
            case NotificationEvent.TYPE_TRIGGER_NOTIFICATION_CREATED /* 7 */:
            case NotificationEvent.TYPE_FG_ALREADY_EXIST /* 8 */:
            case 9:
            case PsMobileRnDragAndDropViewManager.COMMAND_START_DRAG /* 10 */:
                return 5;
            case BlockStateEvent.TYPE_CHANNEL_GROUP_BLOCKED /* 6 */:
                return 2;
            case PsMobileRnDragAndDropViewManager.COMMAND_SHOW_DRAG_READY /* 11 */:
                return 10;
            case 13:
                return 1;
            case 15:
            default:
                if (!z10) {
                    return 3;
                }
                throw new IllegalArgumentException("Unknown usage value " + i11 + " in audio attributes");
        }
    }

    static String f(int i10) {
        switch (i10) {
            case 0:
                return "USAGE_UNKNOWN";
            case 1:
                return "USAGE_MEDIA";
            case 2:
                return "USAGE_VOICE_COMMUNICATION";
            case 3:
                return "USAGE_VOICE_COMMUNICATION_SIGNALLING";
            case 4:
                return "USAGE_ALARM";
            case BlockStateEvent.TYPE_CHANNEL_BLOCKED /* 5 */:
                return "USAGE_NOTIFICATION";
            case BlockStateEvent.TYPE_CHANNEL_GROUP_BLOCKED /* 6 */:
                return "USAGE_NOTIFICATION_RINGTONE";
            case NotificationEvent.TYPE_TRIGGER_NOTIFICATION_CREATED /* 7 */:
                return "USAGE_NOTIFICATION_COMMUNICATION_REQUEST";
            case NotificationEvent.TYPE_FG_ALREADY_EXIST /* 8 */:
                return "USAGE_NOTIFICATION_COMMUNICATION_INSTANT";
            case 9:
                return "USAGE_NOTIFICATION_COMMUNICATION_DELAYED";
            case PsMobileRnDragAndDropViewManager.COMMAND_START_DRAG /* 10 */:
                return "USAGE_NOTIFICATION_EVENT";
            case PsMobileRnDragAndDropViewManager.COMMAND_SHOW_DRAG_READY /* 11 */:
                return "USAGE_ASSISTANCE_ACCESSIBILITY";
            case PsMobileRnDragAndDropViewManager.COMMAND_CANCEL_DRAG_READY /* 12 */:
                return "USAGE_ASSISTANCE_NAVIGATION_GUIDANCE";
            case 13:
                return "USAGE_ASSISTANCE_SONIFICATION";
            case 14:
                return "USAGE_GAME";
            case 15:
            default:
                return "unknown usage " + i10;
            case 16:
                return "USAGE_ASSISTANT";
        }
    }

    public static a g(Object obj) {
        if (f19404c) {
            return null;
        }
        return new a(new c((AudioAttributes) obj));
    }

    public int a() {
        return this.f19406a.c();
    }

    public int b() {
        return this.f19406a.g();
    }

    public int c() {
        return this.f19406a.a();
    }

    public int d() {
        return this.f19406a.b();
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        InterfaceC0238a interfaceC0238a = this.f19406a;
        if (interfaceC0238a == null) {
            return aVar.f19406a == null;
        }
        return interfaceC0238a.equals(aVar.f19406a);
    }

    public int hashCode() {
        return this.f19406a.hashCode();
    }

    public String toString() {
        return this.f19406a.toString();
    }

    /* JADX INFO: compiled from: AudioAttributesCompat.java */
    public static class b implements InterfaceC0238a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public AudioAttributes f19407a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f19408b;

        /* JADX INFO: renamed from: androidx.media3.session.legacy.a$b$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: AudioAttributesCompat.java */
        static class C0240a implements InterfaceC0238a.InterfaceC0239a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final AudioAttributes.Builder f19409a = new AudioAttributes.Builder();

            C0240a() {
            }

            @Override // androidx.media3.session.legacy.a.InterfaceC0238a.InterfaceC0239a
            /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
            public C0240a d(int i10) {
                this.f19409a.setContentType(i10);
                return this;
            }

            @Override // androidx.media3.session.legacy.a.InterfaceC0238a.InterfaceC0239a
            /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
            public C0240a a(int i10) {
                this.f19409a.setFlags(i10);
                return this;
            }

            @Override // androidx.media3.session.legacy.a.InterfaceC0238a.InterfaceC0239a
            /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
            public C0240a c(int i10) {
                this.f19409a.setLegacyStreamType(i10);
                return this;
            }
        }

        public b() {
            this.f19408b = -1;
        }

        @Override // androidx.media3.session.legacy.a.InterfaceC0238a
        public int a() {
            int i10 = this.f19408b;
            return i10 != -1 ? i10 : a.e(false, g(), b());
        }

        @Override // androidx.media3.session.legacy.a.InterfaceC0238a
        public int b() {
            return ((AudioAttributes) C1774a.f(this.f19407a)).getUsage();
        }

        @Override // androidx.media3.session.legacy.a.InterfaceC0238a
        public int c() {
            return ((AudioAttributes) C1774a.f(this.f19407a)).getContentType();
        }

        public boolean equals(Object obj) {
            if (obj instanceof b) {
                return Objects.equals(this.f19407a, ((b) obj).f19407a);
            }
            return false;
        }

        @Override // androidx.media3.session.legacy.a.InterfaceC0238a
        public int g() {
            return ((AudioAttributes) C1774a.f(this.f19407a)).getFlags();
        }

        public int hashCode() {
            return ((AudioAttributes) C1774a.f(this.f19407a)).hashCode();
        }

        public String toString() {
            return "AudioAttributesCompat: audioattributes=" + this.f19407a;
        }

        b(AudioAttributes audioAttributes, int i10) {
            this.f19407a = audioAttributes;
            this.f19408b = i10;
        }
    }

    /* JADX INFO: compiled from: AudioAttributesCompat.java */
    public static class d implements InterfaceC0238a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f19410a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f19411b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f19412c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f19413d;

        /* JADX INFO: renamed from: androidx.media3.session.legacy.a$d$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: AudioAttributesCompat.java */
        static class C0242a implements InterfaceC0238a.InterfaceC0239a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private int f19414a = 0;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private int f19415b = 0;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            private int f19416c = 0;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            private int f19417d = -1;

            C0242a() {
            }

            /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
            private C0242a h(int i10) {
                switch (i10) {
                    case 0:
                        this.f19415b = 1;
                        break;
                    case 1:
                        this.f19415b = 4;
                        break;
                    case 2:
                        this.f19415b = 4;
                        break;
                    case 3:
                        this.f19415b = 2;
                        break;
                    case 4:
                        this.f19415b = 4;
                        break;
                    case BlockStateEvent.TYPE_CHANNEL_BLOCKED /* 5 */:
                        this.f19415b = 4;
                        break;
                    case BlockStateEvent.TYPE_CHANNEL_GROUP_BLOCKED /* 6 */:
                        this.f19415b = 1;
                        this.f19416c |= 4;
                        break;
                    case NotificationEvent.TYPE_TRIGGER_NOTIFICATION_CREATED /* 7 */:
                        this.f19416c = 1 | this.f19416c;
                        this.f19415b = 4;
                        break;
                    case NotificationEvent.TYPE_FG_ALREADY_EXIST /* 8 */:
                        this.f19415b = 4;
                        break;
                    case 9:
                        this.f19415b = 4;
                        break;
                    case PsMobileRnDragAndDropViewManager.COMMAND_START_DRAG /* 10 */:
                        this.f19415b = 1;
                        break;
                    default:
                        p037c1.r.d("AudioAttributesCompat", "Invalid stream type " + i10 + " for AudioAttributesCompat");
                        break;
                }
                this.f19414a = d.d(i10);
                return this;
            }

            @Override // androidx.media3.session.legacy.a.InterfaceC0238a.InterfaceC0239a
            public InterfaceC0238a b() {
                return new d(this.f19415b, this.f19416c, this.f19414a, this.f19417d);
            }

            @Override // androidx.media3.session.legacy.a.InterfaceC0238a.InterfaceC0239a
            /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
            public C0242a d(int i10) {
                if (i10 == 0 || i10 == 1 || i10 == 2 || i10 == 3 || i10 == 4) {
                    this.f19415b = i10;
                } else {
                    this.f19415b = 0;
                }
                return this;
            }

            @Override // androidx.media3.session.legacy.a.InterfaceC0238a.InterfaceC0239a
            /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
            public C0242a a(int i10) {
                this.f19416c = (i10 & 1023) | this.f19416c;
                return this;
            }

            @Override // androidx.media3.session.legacy.a.InterfaceC0238a.InterfaceC0239a
            /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
            public C0242a c(int i10) {
                if (i10 == 10) {
                    throw new IllegalArgumentException("STREAM_ACCESSIBILITY is not a legacy stream type that was used for audio playback");
                }
                this.f19417d = i10;
                return h(i10);
            }

            @Override // androidx.media3.session.legacy.a.InterfaceC0238a.InterfaceC0239a
            /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
            public C0242a e(int i10) {
                switch (i10) {
                    case 0:
                    case 1:
                    case 2:
                    case 3:
                    case 4:
                    case BlockStateEvent.TYPE_CHANNEL_BLOCKED /* 5 */:
                    case BlockStateEvent.TYPE_CHANNEL_GROUP_BLOCKED /* 6 */:
                    case NotificationEvent.TYPE_TRIGGER_NOTIFICATION_CREATED /* 7 */:
                    case NotificationEvent.TYPE_FG_ALREADY_EXIST /* 8 */:
                    case 9:
                    case PsMobileRnDragAndDropViewManager.COMMAND_START_DRAG /* 10 */:
                    case PsMobileRnDragAndDropViewManager.COMMAND_SHOW_DRAG_READY /* 11 */:
                    case PsMobileRnDragAndDropViewManager.COMMAND_CANCEL_DRAG_READY /* 12 */:
                    case 13:
                    case 14:
                    case 15:
                        this.f19414a = i10;
                        return this;
                    case 16:
                        this.f19414a = 12;
                        return this;
                    default:
                        this.f19414a = 0;
                        return this;
                }
            }
        }

        public d() {
            this.f19410a = 0;
            this.f19411b = 0;
            this.f19412c = 0;
            this.f19413d = -1;
        }

        static int d(int i10) {
            switch (i10) {
                case 0:
                    return 2;
                case 1:
                case NotificationEvent.TYPE_TRIGGER_NOTIFICATION_CREATED /* 7 */:
                    return 13;
                case 2:
                    return 6;
                case 3:
                    return 1;
                case 4:
                    return 4;
                case BlockStateEvent.TYPE_CHANNEL_BLOCKED /* 5 */:
                    return 5;
                case BlockStateEvent.TYPE_CHANNEL_GROUP_BLOCKED /* 6 */:
                    return 2;
                case NotificationEvent.TYPE_FG_ALREADY_EXIST /* 8 */:
                    return 3;
                case 9:
                default:
                    return 0;
                case PsMobileRnDragAndDropViewManager.COMMAND_START_DRAG /* 10 */:
                    return 11;
            }
        }

        @Override // androidx.media3.session.legacy.a.InterfaceC0238a
        public int a() {
            int i10 = this.f19413d;
            return i10 != -1 ? i10 : a.e(false, this.f19412c, this.f19410a);
        }

        @Override // androidx.media3.session.legacy.a.InterfaceC0238a
        public int b() {
            return this.f19410a;
        }

        @Override // androidx.media3.session.legacy.a.InterfaceC0238a
        public int c() {
            return this.f19411b;
        }

        public boolean equals(Object obj) {
            if (!(obj instanceof d)) {
                return false;
            }
            d dVar = (d) obj;
            return this.f19411b == dVar.c() && this.f19412c == dVar.g() && this.f19410a == dVar.b() && this.f19413d == dVar.f19413d;
        }

        @Override // androidx.media3.session.legacy.a.InterfaceC0238a
        public int g() {
            int i10 = this.f19412c;
            int iA = a();
            if (iA == 6) {
                i10 |= 4;
            } else if (iA == 7) {
                i10 |= 1;
            }
            return i10 & 273;
        }

        public int hashCode() {
            return Arrays.hashCode(new Object[]{Integer.valueOf(this.f19411b), Integer.valueOf(this.f19412c), Integer.valueOf(this.f19410a), Integer.valueOf(this.f19413d)});
        }

        public String toString() {
            StringBuilder sb2 = new StringBuilder("AudioAttributesCompat:");
            if (this.f19413d != -1) {
                sb2.append(" stream=");
                sb2.append(this.f19413d);
                sb2.append(" derived");
            }
            sb2.append(" usage=");
            sb2.append(a.f(this.f19410a));
            sb2.append(" content=");
            sb2.append(this.f19411b);
            sb2.append(" flags=0x");
            sb2.append(Integer.toHexString(this.f19412c).toUpperCase(Locale.ROOT));
            return sb2.toString();
        }

        d(int i10, int i11, int i12, int i13) {
            this.f19411b = i10;
            this.f19412c = i11;
            this.f19410a = i12;
            this.f19413d = i13;
        }
    }
}
