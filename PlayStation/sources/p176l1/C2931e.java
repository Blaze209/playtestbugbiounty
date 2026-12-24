package p176l1;

import T8.A;
import T8.AbstractC1093y;
import T8.C;
import T8.e0;
import W8.f;
import Z0.C1259c;
import Z0.C1276u;
import Z0.I;
import android.annotation.SuppressLint;
import android.content.ContentResolver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.media.AudioDeviceInfo;
import android.media.AudioFormat;
import android.media.AudioManager;
import android.media.AudioProfile;
import android.media.AudioTrack;
import android.net.Uri;
import android.provider.Settings;
import android.util.Pair;
import android.util.SparseArray;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import p037c1.C1774a;
import p037c1.S;

/* JADX INFO: renamed from: l1.e, reason: case insensitive filesystem */
/* JADX INFO: compiled from: AudioCapabilities.java */
/* JADX INFO: loaded from: classes.dex */
public final class C2931e {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final C2931e f38896c = new C2931e(AbstractC1093y.A(C0442e.f38901d));

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @SuppressLint({"InlinedApi"})
    private static final AbstractC1093y<Integer> f38897d = AbstractC1093y.C(2, 5, 6);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    static final A<Integer, Integer> f38898e = new A.a().f(5, 6).f(17, 6).f(7, 6).f(30, 10).f(18, 6).f(6, 8).f(8, 8).f(14, 8).c();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final SparseArray<C0442e> f38899a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f38900b;

    /* JADX INFO: renamed from: l1.e$b */
    /* JADX INFO: compiled from: AudioCapabilities.java */
    private static final class b {
        private static C<Integer> a() {
            C.a aVarI = new C.a().i(8, 7);
            int i10 = S.f22447a;
            if (i10 >= 31) {
                aVarI.i(26, 27);
            }
            if (i10 >= 33) {
                aVarI.a(30);
            }
            return aVarI.l();
        }

        public static boolean b(AudioManager audioManager, C2936j c2936j) {
            AudioDeviceInfo[] devices = c2936j == null ? ((AudioManager) C1774a.f(audioManager)).getDevices(2) : new AudioDeviceInfo[]{c2936j.f38920a};
            C<Integer> cA = a();
            for (AudioDeviceInfo audioDeviceInfo : devices) {
                if (cA.contains(Integer.valueOf(audioDeviceInfo.getType()))) {
                    return true;
                }
            }
            return false;
        }
    }

    /* JADX INFO: renamed from: l1.e$c */
    /* JADX INFO: compiled from: AudioCapabilities.java */
    private static final class c {
        public static AbstractC1093y<Integer> a(C1259c c1259c) {
            AbstractC1093y.a aVarS = AbstractC1093y.s();
            e0<Integer> it = C2931e.f38898e.keySet().iterator();
            while (it.hasNext()) {
                Integer next = it.next();
                int iIntValue = next.intValue();
                if (S.f22447a >= S.O(iIntValue) && AudioTrack.isDirectPlaybackSupported(new AudioFormat.Builder().setChannelMask(12).setEncoding(iIntValue).setSampleRate(48000).build(), c1259c.b().f12096a)) {
                    aVarS.a(next);
                }
            }
            aVarS.a(2);
            return aVarS.k();
        }

        public static int b(int i10, int i11, C1259c c1259c) {
            for (int i12 = 10; i12 > 0; i12--) {
                int iR = S.R(i12);
                if (iR != 0 && AudioTrack.isDirectPlaybackSupported(new AudioFormat.Builder().setEncoding(i10).setSampleRate(i11).setChannelMask(iR).build(), c1259c.b().f12096a)) {
                    return i12;
                }
            }
            return 0;
        }
    }

    /* JADX INFO: renamed from: l1.e$d */
    /* JADX INFO: compiled from: AudioCapabilities.java */
    private static final class d {
        public static C2931e a(AudioManager audioManager, C1259c c1259c) {
            return new C2931e(C2931e.c(audioManager.getDirectProfilesForAttributes(c1259c.b().f12096a)));
        }

        public static C2936j b(AudioManager audioManager, C1259c c1259c) {
            try {
                List audioDevicesForAttributes = ((AudioManager) C1774a.f(audioManager)).getAudioDevicesForAttributes(c1259c.b().f12096a);
                if (audioDevicesForAttributes.isEmpty()) {
                    return null;
                }
                return new C2936j((AudioDeviceInfo) audioDevicesForAttributes.get(0));
            } catch (RuntimeException unused) {
                return null;
            }
        }
    }

    private static boolean b() {
        String str = S.f22449c;
        return "Amazon".equals(str) || "Xiaomi".equals(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    @SuppressLint({"WrongConstant"})
    public static AbstractC1093y<C0442e> c(List<AudioProfile> list) {
        HashMap map = new HashMap();
        map.put(2, new HashSet(f.c(12)));
        for (int i10 = 0; i10 < list.size(); i10++) {
            AudioProfile audioProfileA = C2927a.a(list.get(i10));
            if (audioProfileA.getEncapsulationType() != 1) {
                int format = audioProfileA.getFormat();
                if (S.P0(format) || f38898e.containsKey(Integer.valueOf(format))) {
                    if (map.containsKey(Integer.valueOf(format))) {
                        ((Set) C1774a.f((Set) map.get(Integer.valueOf(format)))).addAll(f.c(audioProfileA.getChannelMasks()));
                    } else {
                        map.put(Integer.valueOf(format), new HashSet(f.c(audioProfileA.getChannelMasks())));
                    }
                }
            }
        }
        AbstractC1093y.a aVarS = AbstractC1093y.s();
        for (Map.Entry entry : map.entrySet()) {
            aVarS.a(new C0442e(((Integer) entry.getKey()).intValue(), (Set<Integer>) entry.getValue()));
        }
        return aVarS.k();
    }

    private static AbstractC1093y<C0442e> d(int[] iArr, int i10) {
        AbstractC1093y.a aVarS = AbstractC1093y.s();
        if (iArr == null) {
            iArr = new int[0];
        }
        for (int i11 : iArr) {
            aVarS.a(new C0442e(i11, i10));
        }
        return aVarS.k();
    }

    public static C2931e e(Context context, C1259c c1259c, AudioDeviceInfo audioDeviceInfo) {
        return f(context, c1259c, (S.f22447a < 23 || audioDeviceInfo == null) ? null : new C2936j(audioDeviceInfo));
    }

    @SuppressLint({"UnprotectedReceiver"})
    static C2931e f(Context context, C1259c c1259c, C2936j c2936j) {
        return g(context, context.registerReceiver(null, new IntentFilter("android.media.action.HDMI_AUDIO_PLUG")), c1259c, c2936j);
    }

    @SuppressLint({"InlinedApi"})
    static C2931e g(Context context, Intent intent, C1259c c1259c, C2936j c2936j) {
        AudioManager audioManager = (AudioManager) C1774a.f(context.getSystemService("audio"));
        if (c2936j == null) {
            c2936j = S.f22447a >= 33 ? d.b(audioManager, c1259c) : null;
        }
        int i10 = S.f22447a;
        if (i10 >= 33 && (S.T0(context) || S.M0(context))) {
            return d.a(audioManager, c1259c);
        }
        if (i10 >= 23 && b.b(audioManager, c2936j)) {
            return f38896c;
        }
        C.a aVar = new C.a();
        aVar.a(2);
        if (i10 >= 29 && (S.T0(context) || S.M0(context))) {
            aVar.j(c.a(c1259c));
            return new C2931e(d(f.m(aVar.l()), 10));
        }
        ContentResolver contentResolver = context.getContentResolver();
        boolean z10 = Settings.Global.getInt(contentResolver, "use_external_surround_sound_flag", 0) == 1;
        if ((z10 || b()) && Settings.Global.getInt(contentResolver, "external_surround_sound_enabled", 0) == 1) {
            aVar.j(f38897d);
        }
        if (intent == null || z10 || intent.getIntExtra("android.media.extra.AUDIO_PLUG_STATE", 0) != 1) {
            return new C2931e(d(f.m(aVar.l()), 10));
        }
        int[] intArrayExtra = intent.getIntArrayExtra("android.media.extra.ENCODINGS");
        if (intArrayExtra != null) {
            aVar.j(f.c(intArrayExtra));
        }
        return new C2931e(d(f.m(aVar.l()), intent.getIntExtra("android.media.extra.MAX_CHANNEL_COUNT", 10)));
    }

    private static int h(int i10) {
        int i11 = S.f22447a;
        if (i11 <= 28) {
            if (i10 == 7) {
                i10 = 8;
            } else if (i10 == 3 || i10 == 4 || i10 == 5) {
                i10 = 6;
            }
        }
        if (i11 <= 26 && "fugu".equals(S.f22448b) && i10 == 1) {
            i10 = 2;
        }
        return S.R(i10);
    }

    static Uri j() {
        if (b()) {
            return Settings.Global.getUriFor("external_surround_sound_enabled");
        }
        return null;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2931e)) {
            return false;
        }
        C2931e c2931e = (C2931e) obj;
        return S.w(this.f38899a, c2931e.f38899a) && this.f38900b == c2931e.f38900b;
    }

    public int hashCode() {
        return this.f38900b + (S.x(this.f38899a) * 31);
    }

    public Pair<Integer, Integer> i(C1276u c1276u, C1259c c1259c) {
        int iF = I.f((String) C1774a.f(c1276u.f12337n), c1276u.f12333j);
        if (!f38898e.containsKey(Integer.valueOf(iF))) {
            return null;
        }
        if (iF == 18 && !l(18)) {
            iF = 6;
        } else if ((iF == 8 && !l(8)) || (iF == 30 && !l(30))) {
            iF = 7;
        }
        if (!l(iF)) {
            return null;
        }
        C0442e c0442e = (C0442e) C1774a.f(this.f38899a.get(iF));
        int iB = c1276u.f12313B;
        if (iB == -1 || iF == 18) {
            int i10 = c1276u.f12314C;
            if (i10 == -1) {
                i10 = 48000;
            }
            iB = c0442e.b(i10, c1259c);
        } else if (!c1276u.f12337n.equals("audio/vnd.dts.uhd;profile=p2") || S.f22447a >= 33) {
            if (!c0442e.c(iB)) {
                return null;
            }
        } else if (iB > 10) {
            return null;
        }
        int iH = h(iB);
        if (iH == 0) {
            return null;
        }
        return Pair.create(Integer.valueOf(iF), Integer.valueOf(iH));
    }

    public boolean k(C1276u c1276u, C1259c c1259c) {
        return i(c1276u, c1259c) != null;
    }

    public boolean l(int i10) {
        return S.u(this.f38899a, i10);
    }

    public String toString() {
        return "AudioCapabilities[maxChannelCount=" + this.f38900b + ", audioProfiles=" + this.f38899a + "]";
    }

    private C2931e(List<C0442e> list) {
        this.f38899a = new SparseArray<>();
        for (int i10 = 0; i10 < list.size(); i10++) {
            C0442e c0442e = list.get(i10);
            this.f38899a.put(c0442e.f38902a, c0442e);
        }
        int iMax = 0;
        for (int i11 = 0; i11 < this.f38899a.size(); i11++) {
            iMax = Math.max(iMax, this.f38899a.valueAt(i11).f38903b);
        }
        this.f38900b = iMax;
    }

    /* JADX INFO: renamed from: l1.e$e, reason: collision with other inner class name */
    /* JADX INFO: compiled from: AudioCapabilities.java */
    private static final class C0442e {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static final C0442e f38901d;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f38902a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f38903b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final C<Integer> f38904c;

        static {
            f38901d = S.f22447a >= 33 ? new C0442e(2, a(10)) : new C0442e(2, 10);
        }

        public C0442e(int i10, Set<Integer> set) {
            this.f38902a = i10;
            C<Integer> cU = C.u(set);
            this.f38904c = cU;
            e0<Integer> it = cU.iterator();
            int iMax = 0;
            while (it.hasNext()) {
                iMax = Math.max(iMax, Integer.bitCount(it.next().intValue()));
            }
            this.f38903b = iMax;
        }

        private static C<Integer> a(int i10) {
            C.a aVar = new C.a();
            for (int i11 = 1; i11 <= i10; i11++) {
                aVar.a(Integer.valueOf(S.R(i11)));
            }
            return aVar.l();
        }

        public int b(int i10, C1259c c1259c) {
            if (this.f38904c != null) {
                return this.f38903b;
            }
            return S.f22447a >= 29 ? c.b(this.f38902a, i10, c1259c) : ((Integer) C1774a.f(C2931e.f38898e.getOrDefault(Integer.valueOf(this.f38902a), 0))).intValue();
        }

        public boolean c(int i10) {
            if (this.f38904c == null) {
                return i10 <= this.f38903b;
            }
            int iR = S.R(i10);
            if (iR == 0) {
                return false;
            }
            return this.f38904c.contains(Integer.valueOf(iR));
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof C0442e)) {
                return false;
            }
            C0442e c0442e = (C0442e) obj;
            return this.f38902a == c0442e.f38902a && this.f38903b == c0442e.f38903b && S.f(this.f38904c, c0442e.f38904c);
        }

        public int hashCode() {
            int i10 = ((this.f38902a * 31) + this.f38903b) * 31;
            C<Integer> c10 = this.f38904c;
            return i10 + (c10 == null ? 0 : c10.hashCode());
        }

        public String toString() {
            return "AudioProfile[format=" + this.f38902a + ", maxChannelCount=" + this.f38903b + ", channelMasks=" + this.f38904c + "]";
        }

        public C0442e(int i10, int i11) {
            this.f38902a = i10;
            this.f38903b = i11;
            this.f38904c = null;
        }
    }
}
