package p230oa;

import Fc.o;
import android.annotation.SuppressLint;
import android.content.Context;
import android.content.IntentFilter;
import android.media.AudioDeviceInfo;
import android.os.Build;
import android.telephony.TelephonyManager;
import com.google.gson.f;
import com.playstation.party.audio.AudioDevice;
import com.playstation.party.audio.AudioDevices;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.l;
import p215na.C3028c;
import p245pa.b;
import p262qc.E;
import p277rc.C3175i;
import p277rc.C3181o;

/* JADX INFO: compiled from: AudioDeviceController.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0084\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\u0003J\u000f\u0010\n\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\n\u0010\u0003J\u0017\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ%\u0010\u0014\u001a\u00020\u00062\u0006\u0010\u0010\u001a\u00020\u00042\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\u0011H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0016\u001a\u00020\u00062\u0006\u0010\u0010\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0016\u0010\bJ\u0017\u0010\u0017\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u0017\u0010\u000fJ\u0017\u0010\u0018\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u0018\u0010\u000fJ-\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00120\u00112\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u001b\u001a\u00020\r2\u0006\u0010\u001d\u001a\u00020\u001cH\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ-\u0010!\u001a\b\u0012\u0004\u0012\u00020\u00120\u00112\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010 \u001a\u00020\r2\u0006\u0010\u001d\u001a\u00020\u001cH\u0002¢\u0006\u0004\b!\u0010\u001fJ9\u0010$\u001a\u0004\u0018\u00010\u00122\u0006\u0010 \u001a\u00020\r2\b\u0010\"\u001a\u0004\u0018\u00010\u00122\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\u00112\u0006\u0010#\u001a\u00020\u000bH\u0002¢\u0006\u0004\b$\u0010%J\u001f\u0010&\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u001d\u001a\u00020\u001cH\u0002¢\u0006\u0004\b&\u0010'J\u001f\u0010(\u001a\u00020\u00062\u0006\u0010 \u001a\u00020\r2\u0006\u0010\u001d\u001a\u00020\u001cH\u0002¢\u0006\u0004\b(\u0010)J#\u0010,\u001a\u00020\u00042\b\u0010*\u001a\u0004\u0018\u00010\u00122\b\u0010+\u001a\u0004\u0018\u00010\u0012H\u0002¢\u0006\u0004\b,\u0010-J+\u00100\u001a\u00020\u00062\u0006\u0010/\u001a\u00020.2\b\u0010*\u001a\u0004\u0018\u00010\u00122\b\u0010+\u001a\u0004\u0018\u00010\u0012H\u0002¢\u0006\u0004\b0\u00101J#\u00102\u001a\u00020\u00062\b\u0010*\u001a\u0004\u0018\u00010\u00122\b\u0010+\u001a\u0004\u0018\u00010\u0012H\u0002¢\u0006\u0004\b2\u00103J\u001f\u00105\u001a\u00020\u00062\u0006\u0010/\u001a\u00020.2\b\b\u0002\u00104\u001a\u00020\r¢\u0006\u0004\b5\u00106J\u0015\u00107\u001a\u00020\u00062\u0006\u0010/\u001a\u00020.¢\u0006\u0004\b7\u00108J\r\u00109\u001a\u00020\u000b¢\u0006\u0004\b9\u0010:J\r\u0010;\u001a\u00020\u000b¢\u0006\u0004\b;\u0010:J\r\u0010<\u001a\u00020\u0006¢\u0006\u0004\b<\u0010\u0003J\r\u0010=\u001a\u00020\r¢\u0006\u0004\b=\u0010>R.\u0010@\u001a\u0004\u0018\u00010?2\b\u0010@\u001a\u0004\u0018\u00010?8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\bA\u0010B\u001a\u0004\bC\u0010D\"\u0004\bE\u0010FR.\u0010N\u001a\u0004\u0018\u00010\u00192\b\u0010G\u001a\u0004\u0018\u00010\u00198\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\bH\u0010I\u001a\u0004\bJ\u0010K\"\u0004\bL\u0010MR\u001a\u0010P\u001a\b\u0012\u0004\u0012\u00020\u00040\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b5\u0010OR\u0018\u0010T\u001a\u0004\u0018\u00010Q8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bR\u0010SR\u001c\u0010W\u001a\b\u0012\u0004\u0012\u00020.0U8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bV\u0010OR\u0018\u0010Y\u001a\u0004\u0018\u00010\u00128\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b,\u0010XR\u0018\u0010Z\u001a\u0004\u0018\u00010\u00128\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001e\u0010XR\u0018\u0010[\u001a\u0004\u0018\u00010\u00128\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b9\u0010XR\u0018\u0010\\\u001a\u0004\u0018\u00010\u00128\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b;\u0010XR\u0018\u0010]\u001a\u0004\u0018\u00010\u00128\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b!\u0010XR\u0016\u0010_\u001a\u00020\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0017\u0010^R\u0016\u0010`\u001a\u00020\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000e\u0010^R\"\u0010g\u001a\u00020a8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b=\u0010b\u001a\u0004\bc\u0010d\"\u0004\be\u0010fR \u0010j\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u00060h8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b&\u0010iR\u0014\u0010m\u001a\u00020k8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010lR&\u0010p\u001a\u0014\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u001c\u0012\u0004\u0012\u00020\u00060n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010o¨\u0006q"}, d2 = {"Loa/d;", "", "<init>", "()V", "", "logText", "Lqc/E;", "s", "(Ljava/lang/String;)V", "C", "D", "", "type", "", "m", "(I)Z", "description", "", "Landroid/media/AudioDeviceInfo;", "devices", "r", "(Ljava/lang/String;Ljava/util/List;)V", "q", "l", "p", "Loa/i;", "facade", "connected", "Loa/f;", "event", "h", "(Loa/i;ZLoa/f;)Ljava/util/List;", "connectionTriggered", "k", "newDevice", "activeDeviceId", "z", "(ZLandroid/media/AudioDeviceInfo;Ljava/util/List;I)Landroid/media/AudioDeviceInfo;", "o", "(ILoa/f;)Z", "y", "(ZLoa/f;)V", "inputDeviceToActivate", "outputDeviceToActivate", "g", "(Landroid/media/AudioDeviceInfo;Landroid/media/AudioDeviceInfo;)Ljava/lang/String;", "Loa/e;", "observer", "t", "(Loa/e;Landroid/media/AudioDeviceInfo;Landroid/media/AudioDeviceInfo;)V", "u", "(Landroid/media/AudioDeviceInfo;Landroid/media/AudioDeviceInfo;)V", "forceNotifyIfBuiltInSpeakerIsOn", "d", "(Loa/e;Z)V", "x", "(Loa/e;)V", "i", "()I", "j", "E", "n", "()Z", "Landroid/content/Context;", "context", "b", "Landroid/content/Context;", "getContext", "()Landroid/content/Context;", "B", "(Landroid/content/Context;)V", "value", "c", "Loa/i;", "getAudioManagerFacade", "()Loa/i;", "A", "(Loa/i;)V", "audioManagerFacade", "Ljava/util/List;", "deviceTypeName", "Lpa/b;", "e", "Lpa/b;", "bluetoothAudioDeviceReceiver", "", "f", "observers", "Landroid/media/AudioDeviceInfo;", "activeInputDevice", "activeOutputDevice", "builtinEarpiece", "builtinSpeaker", "builtinMic", "Z", "isBluetoothOn", "isMicrophoneLost", "Loa/h;", "Loa/h;", "getAudioFocusRequester", "()Loa/h;", "setAudioFocusRequester", "(Loa/h;)V", "audioFocusRequester", "Lkotlin/Function1;", "Lkotlin/jvm/functions/Function1;", "onChangeWiredHeadsetState", "Loa/j;", "Loa/j;", "wiredHeadsetReceiver", "Lkotlin/Function2;", "LFc/o;", "onChangeBluetoothState", "sie_ps-mobile-rn-party-core_productionRelease"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SuppressLint({"StaticFieldLeak"})
public final class d {

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private static Context context;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private static i audioManagerFacade;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private static b bluetoothAudioDeviceReceiver;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private static AudioDeviceInfo activeInputDevice;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    private static AudioDeviceInfo activeOutputDevice;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private static AudioDeviceInfo builtinEarpiece;

    /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata */
    private static AudioDeviceInfo builtinSpeaker;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private static AudioDeviceInfo builtinMic;

    /* JADX INFO: renamed from: m, reason: collision with root package name and from kotlin metadata */
    private static boolean isMicrophoneLost;

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
    private static final Function1<Boolean, E> onChangeWiredHeadsetState;

    /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata */
    private static final j wiredHeadsetReceiver;

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    private static final o<Boolean, f, E> onChangeBluetoothState;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final d f41723a = new d();

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private static final List<String> deviceTypeName = C3181o.o("TYPE_UNKNOWN", "TYPE_BUILTIN_EARPIECE", "TYPE_BUILTIN_SPEAKER", "TYPE_WIRED_HEADSET", "TYPE_WIRED_HEADPHONES", "TYPE_LINE_ANALOG", "TYPE_LINE_DIGITAL", "TYPE_BLUETOOTH_SCO", "TYPE_BLUETOOTH_A2DP", "TYPE_HDMI", "TYPE_HDMI_ARC", "TYPE_USB_DEVICE", "TYPE_USB_ACCESSORY", "TYPE_DOCK", "TYPE_FM", "TYPE_BUILTIN_MIC", "", "", "TYPE_TELEPHONY", "TYPE_AUX_LINE", "TYPE_IP", "TYPE_BUS", "TYPE_USB_HEADSET", "TYPE_HEARING_AID", "TYPE_BUILTIN_SPEAKER_SAFE");

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private static List<e> observers = new ArrayList();

    /* JADX INFO: renamed from: l, reason: collision with root package name and from kotlin metadata */
    private static boolean isBluetoothOn = true;

    /* JADX INFO: renamed from: n, reason: collision with root package name and from kotlin metadata */
    private static h audioFocusRequester = new h(new Fc.a() { // from class: oa.a
        @Override // Fc.a
        public final Object invoke() {
            return d.f();
        }
    });

    /* JADX INFO: compiled from: AudioDeviceController.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f41740a;

        static {
            int[] iArr = new int[f.values().length];
            try {
                iArr[f.BT_DEVICE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[f.WIRED_DEVICE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f41740a = iArr;
        }
    }

    static {
        Function1<Boolean, E> function1 = new Function1() { // from class: oa.b
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return d.w(((Boolean) obj).booleanValue());
            }
        };
        onChangeWiredHeadsetState = function1;
        wiredHeadsetReceiver = new j(function1);
        onChangeBluetoothState = new o() { // from class: oa.c
            @Override // Fc.o
            public final Object invoke(Object obj, Object obj2) {
                return d.v(((Boolean) obj).booleanValue(), (f) obj2);
            }
        };
    }

    private d() {
    }

    private final void C() throws InterruptedException {
        isMicrophoneLost = false;
        y(false, f.INITIALIZED);
        AudioDeviceInfo audioDeviceInfo = activeOutputDevice;
        if (audioDeviceInfo != null && audioDeviceInfo != null && audioDeviceInfo.getType() == 7) {
            s("[BThandling] audioManagerFacade?.startBluetoothSco() OnstartObserving ");
            i iVar = audioManagerFacade;
            if (iVar != null) {
                iVar.g();
            }
        }
        Context context2 = context;
        if (context2 != null) {
            context2.registerReceiver(wiredHeadsetReceiver, new IntentFilter("android.intent.action.HEADSET_PLUG"));
        }
        b bVar = bluetoothAudioDeviceReceiver;
        if (bVar != null) {
            bVar.c();
        }
        Context context3 = context;
        if (context3 != null) {
            audioFocusRequester.b(context3);
        }
    }

    private final void D() {
        i iVar;
        Context context2 = context;
        if (context2 != null) {
            audioFocusRequester.f(context2);
        }
        Context context3 = context;
        if (context3 != null) {
            context3.unregisterReceiver(wiredHeadsetReceiver);
        }
        b bVar = bluetoothAudioDeviceReceiver;
        if (bVar != null) {
            bVar.d();
        }
        if (isMicrophoneLost || (iVar = audioManagerFacade) == null) {
            return;
        }
        iVar.h();
    }

    public static /* synthetic */ void e(d dVar, e eVar, boolean z10, int i10, Object obj) throws InterruptedException {
        if ((i10 & 2) != 0) {
            z10 = false;
        }
        dVar.d(eVar, z10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final E f() {
        isMicrophoneLost = true;
        Iterator<T> it = observers.iterator();
        while (it.hasNext()) {
            ((e) it.next()).onMicrophoneLost();
        }
        return E.f45250a;
    }

    private final String g(AudioDeviceInfo inputDeviceToActivate, AudioDeviceInfo outputDeviceToActivate) {
        String strS = new f().s(new AudioDevices(C3181o.q(inputDeviceToActivate != null ? new AudioDevice(inputDeviceToActivate.getId(), inputDeviceToActivate.getProductName().toString(), true, false, m(inputDeviceToActivate.getType())) : null, outputDeviceToActivate != null ? new AudioDevice(outputDeviceToActivate.getId(), outputDeviceToActivate.getProductName().toString(), false, true, m(outputDeviceToActivate.getType())) : null)));
        l.f(strS, "toJson(...)");
        return strS;
    }

    private final List<AudioDeviceInfo> h(i facade, boolean connected, f event) {
        List<AudioDeviceInfo> listQ0 = C3175i.q0(facade.d(3));
        r(" BEFORE FILTER", listQ0);
        if ((!connected && event == f.BT_DEVICE) || !isBluetoothOn) {
            ArrayList arrayList = new ArrayList();
            for (Object obj : listQ0) {
                if (!f41723a.l(((AudioDeviceInfo) obj).getType())) {
                    arrayList.add(obj);
                }
            }
            listQ0 = arrayList;
        }
        if (!connected && event == f.WIRED_DEVICE) {
            ArrayList arrayList2 = new ArrayList();
            for (Object obj2 : listQ0) {
                if (!f41723a.p(((AudioDeviceInfo) obj2).getType())) {
                    arrayList2.add(obj2);
                }
            }
            listQ0 = arrayList2;
        }
        r(" AFTER FILTER", listQ0);
        return listQ0;
    }

    private final List<AudioDeviceInfo> k(i facade, boolean connectionTriggered, f event) throws InterruptedException {
        List<AudioDeviceInfo> listH = h(facade, connectionTriggered, event);
        r("GOT DEVICES 1st time", listH);
        if (C3181o.o(f.WIRED_DEVICE, f.BT_DEVICE).contains(event)) {
            for (int i10 = 1; i10 < 101; i10++) {
                boolean z10 = !connectionTriggered;
                for (AudioDeviceInfo audioDeviceInfo : listH) {
                    if (connectionTriggered && f41723a.o(audioDeviceInfo.getType(), event)) {
                        z10 = true;
                    } else if (!connectionTriggered && f41723a.o(audioDeviceInfo.getType(), event)) {
                        z10 = false;
                    }
                }
                if (z10) {
                    break;
                }
                Thread.sleep(100L);
                listH = h(facade, connectionTriggered, event);
                r("RETRY(" + i10 + ")", listH);
            }
        }
        return listH;
    }

    private final boolean l(int type) {
        return C3181o.o(7, 8).contains(Integer.valueOf(type));
    }

    private final boolean m(int type) {
        return type == 2;
    }

    private final boolean o(int type, f event) {
        int i10 = a.f41740a[event.ordinal()];
        if (i10 == 1) {
            return l(type);
        }
        if (i10 != 2) {
            return false;
        }
        return p(type);
    }

    private final boolean p(int type) {
        return C3181o.o(11, 22, 4, 3).contains(Integer.valueOf(type));
    }

    private final void q(String description) {
        s("[BThandling] " + description + " ------------ i:" + i() + " o:" + j());
    }

    private final void r(String description, List<AudioDeviceInfo> devices) {
        s("[BThandling] " + description + " ------------ ");
        for (AudioDeviceInfo audioDeviceInfo : devices) {
            int type = audioDeviceInfo.getType();
            List<String> list = deviceTypeName;
            String str = type >= list.size() ? "TYPE_UNKNOWN" : list.get(audioDeviceInfo.getType());
            int id2 = audioDeviceInfo.getId();
            CharSequence productName = audioDeviceInfo.getProductName();
            s("[BThandling] device: id:" + id2 + ", name:" + ((Object) productName) + " type:" + str + "(" + audioDeviceInfo.getType() + ") isSource(input):" + audioDeviceInfo.isSource() + ",");
        }
        s("[BThandling] ------------ ");
    }

    private final void t(e observer, AudioDeviceInfo inputDeviceToActivate, AudioDeviceInfo outputDeviceToActivate) {
        if (inputDeviceToActivate == null && outputDeviceToActivate == null) {
            return;
        }
        String strG = g(inputDeviceToActivate, outputDeviceToActivate);
        s("[BThandling] deviceJson:" + strG);
        observer.onChangeAudioDevice(strG);
    }

    private final void u(AudioDeviceInfo inputDeviceToActivate, AudioDeviceInfo outputDeviceToActivate) {
        if (inputDeviceToActivate == null && outputDeviceToActivate == null) {
            return;
        }
        String strG = g(inputDeviceToActivate, outputDeviceToActivate);
        s("[BThandling] deviceJson:" + strG);
        Iterator<T> it = observers.iterator();
        while (it.hasNext()) {
            ((e) it.next()).onChangeAudioDevice(strG);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final E v(boolean z10, f event) throws InterruptedException {
        l.g(event, "event");
        d dVar = f41723a;
        dVar.s("[BThandling] onChangeBluetoothState ");
        f fVar = f.BT_SERVICE;
        if (event == fVar) {
            isBluetoothOn = z10;
        }
        if (event != fVar || !z10) {
            dVar.y(z10, event);
        }
        return E.f45250a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final E w(boolean z10) throws InterruptedException {
        i iVar;
        d dVar = f41723a;
        dVar.s("[BThandling] onChangeWiredHeadsetState (enabled:" + z10 + ") ");
        if (z10 && (iVar = audioManagerFacade) != null) {
            iVar.b(false);
        }
        dVar.y(z10, f.WIRED_DEVICE);
        return E.f45250a;
    }

    private final void y(boolean connectionTriggered, f event) throws InterruptedException {
        i iVar;
        i iVar2;
        s("[BThandling] selectDeviceInternal (connectionTriggered:" + connectionTriggered + ") ");
        i iVar3 = audioManagerFacade;
        if (iVar3 == null) {
            return;
        }
        List<AudioDeviceInfo> listK = k(iVar3, connectionTriggered, event);
        s("[BThandling] devices " + listK.size() + " ");
        AudioDeviceInfo audioDeviceInfo = null;
        AudioDeviceInfo audioDeviceInfo2 = null;
        AudioDeviceInfo audioDeviceInfo3 = null;
        AudioDeviceInfo audioDeviceInfo4 = null;
        AudioDeviceInfo audioDeviceInfo5 = null;
        AudioDeviceInfo audioDeviceInfo6 = null;
        AudioDeviceInfo audioDeviceInfo7 = null;
        for (AudioDeviceInfo audioDeviceInfo8 : listK) {
            if (connectionTriggered && f41723a.o(audioDeviceInfo8.getType(), event)) {
                if (audioDeviceInfo8.isSource()) {
                    audioDeviceInfo = audioDeviceInfo8;
                } else {
                    audioDeviceInfo2 = audioDeviceInfo8;
                }
            }
            int type = audioDeviceInfo8.getType();
            if (type == 1) {
                builtinEarpiece = audioDeviceInfo8;
            } else if (type != 2) {
                if (type != 3) {
                    if (type == 4) {
                        audioDeviceInfo7 = audioDeviceInfo8;
                    } else if (type != 7) {
                        if (type != 8) {
                            if (type != 11) {
                                if (type == 15) {
                                    builtinMic = audioDeviceInfo8;
                                } else if (type != 22) {
                                }
                            }
                        } else if (audioDeviceInfo8.isSource()) {
                            audioDeviceInfo3 = audioDeviceInfo8;
                        } else {
                            audioDeviceInfo5 = audioDeviceInfo8;
                        }
                    } else if (audioDeviceInfo8.isSource()) {
                        audioDeviceInfo3 = audioDeviceInfo8;
                    } else {
                        audioDeviceInfo4 = audioDeviceInfo8;
                    }
                }
                if (audioDeviceInfo8.isSource()) {
                    audioDeviceInfo6 = audioDeviceInfo8;
                } else {
                    audioDeviceInfo7 = audioDeviceInfo8;
                }
            } else {
                builtinSpeaker = audioDeviceInfo8;
            }
        }
        if (event == f.INITIALIZED && builtinSpeaker != null && builtinEarpiece == null && !iVar3.e()) {
            iVar3.i();
        }
        AudioDeviceInfo audioDeviceInfoZ = z(connectionTriggered, audioDeviceInfo, C3181o.q(audioDeviceInfo3, audioDeviceInfo6, builtinMic), i());
        AudioDeviceInfo audioDeviceInfo9 = (builtinEarpiece == null || iVar3.e()) ? builtinSpeaker : builtinEarpiece;
        AudioDeviceInfo audioDeviceInfoZ2 = z(connectionTriggered, audioDeviceInfo2, C3181o.q(audioDeviceInfo4, audioDeviceInfo5, audioDeviceInfo7, audioDeviceInfo9), j());
        if (audioDeviceInfoZ2 != null && !l.c(audioDeviceInfoZ2, builtinSpeaker) && (iVar2 = audioManagerFacade) != null) {
            iVar2.b(false);
        }
        if (audioDeviceInfoZ == null || !l.c(audioDeviceInfoZ, audioDeviceInfo3)) {
            if (audioDeviceInfoZ != null && !l.c(audioDeviceInfoZ, audioDeviceInfo3) && (iVar = audioManagerFacade) != null) {
                iVar.h();
            }
        } else if (observers.size() > 0) {
            s("[BThandling] audioManagerFacade?.startBluetoothSco() ------------ ");
            i iVar4 = audioManagerFacade;
            if (iVar4 != null) {
                iVar4.g();
            }
        }
        q("BEFORE:");
        if (audioDeviceInfoZ != null) {
            activeInputDevice = audioDeviceInfoZ;
        }
        if (audioDeviceInfoZ2 != null) {
            activeOutputDevice = audioDeviceInfoZ2;
        }
        q("AFTER: ");
        u(audioDeviceInfoZ, audioDeviceInfoZ2);
    }

    private final AudioDeviceInfo z(boolean connectionTriggered, AudioDeviceInfo newDevice, List<AudioDeviceInfo> devices, int activeDeviceId) {
        if (!connectionTriggered) {
            newDevice = !devices.isEmpty() ? devices.get(0) : null;
        }
        if (newDevice == null || newDevice.getId() != activeDeviceId) {
            return newDevice;
        }
        return null;
    }

    public final void A(i iVar) throws InterruptedException {
        audioManagerFacade = iVar;
        y(false, f.INITIALIZED);
    }

    public final void B(Context context2) {
        context = context2;
        if (context2 != null) {
            bluetoothAudioDeviceReceiver = new b(context2, onChangeBluetoothState);
        }
    }

    public final void E() throws InterruptedException {
        i iVar = audioManagerFacade;
        if (iVar == null) {
            return;
        }
        if (!iVar.e()) {
            iVar.h();
        }
        iVar.i();
        if (!iVar.e()) {
            y(false, f.TOGGLE_SPEAKER);
            return;
        }
        AudioDeviceInfo audioDeviceInfo = builtinSpeaker;
        if (audioDeviceInfo == null || j() != audioDeviceInfo.getId()) {
            AudioDeviceInfo audioDeviceInfo2 = builtinSpeaker;
            activeOutputDevice = audioDeviceInfo2;
            AudioDeviceInfo audioDeviceInfo3 = builtinMic;
            activeInputDevice = audioDeviceInfo3;
            u(audioDeviceInfo3, audioDeviceInfo2);
        }
    }

    public final void d(e observer, boolean forceNotifyIfBuiltInSpeakerIsOn) throws InterruptedException {
        AudioDeviceInfo audioDeviceInfo;
        l.g(observer, "observer");
        if (observers.isEmpty()) {
            C();
        }
        if (forceNotifyIfBuiltInSpeakerIsOn && (audioDeviceInfo = activeOutputDevice) != null && audioDeviceInfo.getType() == 2) {
            t(observer, activeInputDevice, activeOutputDevice);
        }
        observers.add(observer);
    }

    public final int i() {
        AudioDeviceInfo audioDeviceInfo = activeInputDevice;
        if (audioDeviceInfo != null) {
            return audioDeviceInfo.getId();
        }
        return -1;
    }

    public final int j() {
        AudioDeviceInfo audioDeviceInfo = activeOutputDevice;
        if (audioDeviceInfo != null) {
            return audioDeviceInfo.getId();
        }
        return -1;
    }

    public final boolean n() {
        if (Build.VERSION.SDK_INT >= 31) {
            return false;
        }
        Context context2 = context;
        Object systemService = context2 != null ? context2.getSystemService("phone") : null;
        TelephonyManager telephonyManager = systemService instanceof TelephonyManager ? (TelephonyManager) systemService : null;
        if (telephonyManager == null) {
            return false;
        }
        int callState = telephonyManager.getCallState();
        if (callState == 0) {
            C3028c.f40820a.a("CALL_STATE_IDLE");
            return false;
        }
        if (callState == 1) {
            C3028c.f40820a.a("CALL_STATE_RINGING");
        } else if (callState == 2) {
            C3028c.f40820a.a("CALL_STATE_OFFHOOK");
        }
        return true;
    }

    public final void x(e observer) {
        l.g(observer, "observer");
        observers.remove(observer);
        if (observers.isEmpty()) {
            D();
        }
    }

    private final void s(String logText) {
    }
}
