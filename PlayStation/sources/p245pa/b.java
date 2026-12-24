package p245pa;

import Fc.o;
import android.bluetooth.BluetoothAdapter;
import android.bluetooth.BluetoothDevice;
import android.bluetooth.BluetoothManager;
import android.bluetooth.BluetoothProfile;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Build;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.l;
import p215na.C3028c;
import p230oa.f;
import p262qc.E;
import p277rc.C3181o;

/* JADX INFO: compiled from: BluetoothAudioDeviceReceiver.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001:\u0002\u0011\fB)\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0018\u0010\b\u001a\u0014\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0004¢\u0006\u0004\b\t\u0010\nJ\u0011\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0002¢\u0006\u0004\b\f\u0010\rJ\r\u0010\u000e\u001a\u00020\u0007¢\u0006\u0004\b\u000e\u0010\u000fJ\r\u0010\u0010\u001a\u00020\u0007¢\u0006\u0004\b\u0010\u0010\u000fR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R&\u0010\b\u001a\u0014\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\u0013R\u0018\u0010\u0015\u001a\u0004\u0018\u00010\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000e\u0010\u0014R\u0018\u0010\u0018\u001a\u00060\u0016R\u00020\u00008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0017R\u0018\u0010\u001c\u001a\u00060\u0019R\u00020\u00008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u001b¨\u0006\u001d"}, d2 = {"Lpa/b;", "", "Landroid/content/Context;", "context", "Lkotlin/Function2;", "", "Loa/f;", "Lqc/E;", "onChangeBluetoothState", "<init>", "(Landroid/content/Context;LFc/o;)V", "Landroid/bluetooth/BluetoothAdapter;", "b", "()Landroid/bluetooth/BluetoothAdapter;", "c", "()V", "d", "a", "Landroid/content/Context;", "LFc/o;", "Landroid/bluetooth/BluetoothAdapter;", "bluetoothAdapter", "Lpa/b$a;", "Lpa/b$a;", "bluetoothHeadsetReceiver", "Lpa/b$b;", "e", "Lpa/b$b;", "bluetoothServiceListener", "sie_ps-mobile-rn-party-core_productionRelease"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final Context context;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final o<Boolean, f, E> onChangeBluetoothState;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private BluetoothAdapter bluetoothAdapter;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final a bluetoothHeadsetReceiver;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final C0485b bluetoothServiceListener;

    /* JADX INFO: compiled from: BluetoothAudioDeviceReceiver.kt */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0082\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J#\u0010\t\u001a\u00020\b2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b\t\u0010\nR\u001a\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\f0\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000e¨\u0006\u0010"}, d2 = {"Lpa/b$a;", "Landroid/content/BroadcastReceiver;", "<init>", "(Lpa/b;)V", "Landroid/content/Context;", "context", "Landroid/content/Intent;", "intent", "Lqc/E;", "onReceive", "(Landroid/content/Context;Landroid/content/Intent;)V", "", "", "a", "Ljava/util/List;", "connectionStateName", "sie_ps-mobile-rn-party-core_productionRelease"}, k = 1, mv = {2, 0, 0}, xi = 48)
    private final class a extends BroadcastReceiver {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        private final List<String> connectionStateName = C3181o.o("STATE_DISCONNECTED", "STATE_CONNECTING", "STATE_CONNECTED", "STATE_DISCONNECTING", "STATE_(UNKNOWN)");

        public a() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            String action;
            C3028c c3028c = C3028c.f40820a;
            c3028c.a("[BThandling] onReceive");
            if (intent == null || (action = intent.getAction()) == null) {
                return;
            }
            int iHashCode = action.hashCode();
            if (iHashCode == 545516589) {
                if (action.equals("android.bluetooth.headset.profile.action.CONNECTION_STATE_CHANGED")) {
                    int intExtra = intent.getIntExtra("android.bluetooth.profile.extra.STATE", 4);
                    int intExtra2 = intent.getIntExtra("android.bluetooth.profile.extra.PREVIOUS_STATE", 4);
                    BluetoothDevice bluetoothDevice = Build.VERSION.SDK_INT >= 33 ? (BluetoothDevice) intent.getParcelableExtra("android.bluetooth.device.extra.DEVICE", BluetoothDevice.class) : (BluetoothDevice) intent.getParcelableExtra("android.bluetooth.device.extra.DEVICE");
                    String name = bluetoothDevice != null ? bluetoothDevice.getName() : null;
                    c3028c.a("[BThandling] BluetoothHeadsetReceiver.onReceive(BluetoothHeadset.ACTION_CONNECTION_STATE_CHANGED): device=" + name + ", connectionState=" + ((Object) this.connectionStateName.get(intExtra2)) + "(" + intExtra2 + ") -> " + ((Object) this.connectionStateName.get(intExtra)) + "(" + intExtra + ") ");
                    if (intExtra == 0 || intExtra == 2) {
                        b.this.onChangeBluetoothState.invoke(Boolean.valueOf(intExtra == 2), f.BT_DEVICE);
                        return;
                    }
                    return;
                }
                return;
            }
            if (iHashCode == 1244161670 && action.equals("android.bluetooth.a2dp.profile.action.CONNECTION_STATE_CHANGED")) {
                int intExtra3 = intent.getIntExtra("android.bluetooth.profile.extra.STATE", 4);
                int intExtra4 = intent.getIntExtra("android.bluetooth.profile.extra.PREVIOUS_STATE", 4);
                BluetoothDevice bluetoothDevice2 = Build.VERSION.SDK_INT >= 33 ? (BluetoothDevice) intent.getParcelableExtra("android.bluetooth.device.extra.DEVICE", BluetoothDevice.class) : (BluetoothDevice) intent.getParcelableExtra("android.bluetooth.device.extra.DEVICE");
                String name2 = bluetoothDevice2 != null ? bluetoothDevice2.getName() : null;
                c3028c.a("[BThandling] BluetoothHeadsetReceiver.onReceive(BluetoothA2dp.ACTION_CONNECTION_STATE_CHANGED): device=" + name2 + ", connectionState=" + ((Object) this.connectionStateName.get(intExtra4)) + "(" + intExtra4 + ") -> " + ((Object) this.connectionStateName.get(intExtra3)) + "(" + intExtra3 + ") ");
                if (intExtra3 == 0 || intExtra3 == 2) {
                    b.this.onChangeBluetoothState.invoke(Boolean.valueOf(intExtra3 == 2), f.BT_DEVICE);
                }
            }
        }
    }

    /* JADX INFO: renamed from: pa.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: BluetoothAudioDeviceReceiver.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0082\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J!\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\u000b\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"Lpa/b$b;", "Landroid/bluetooth/BluetoothProfile$ServiceListener;", "<init>", "(Lpa/b;)V", "", "profile", "Landroid/bluetooth/BluetoothProfile;", "proxy", "Lqc/E;", "onServiceConnected", "(ILandroid/bluetooth/BluetoothProfile;)V", "onServiceDisconnected", "(I)V", "sie_ps-mobile-rn-party-core_productionRelease"}, k = 1, mv = {2, 0, 0}, xi = 48)
    private final class C0485b implements BluetoothProfile.ServiceListener {
        public C0485b() {
        }

        @Override // android.bluetooth.BluetoothProfile.ServiceListener
        public void onServiceConnected(int profile, BluetoothProfile proxy) {
            C3028c.f40820a.a("[BThandling] BluetoothServiceListener.onServiceConnected: ");
            b.this.onChangeBluetoothState.invoke(Boolean.TRUE, f.BT_SERVICE);
        }

        @Override // android.bluetooth.BluetoothProfile.ServiceListener
        public void onServiceDisconnected(int profile) {
            C3028c.f40820a.a("[BThandling] BluetoothServiceListener.onServiceDisconnected: ");
            b.this.onChangeBluetoothState.invoke(Boolean.FALSE, f.BT_SERVICE);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public b(Context context, o<? super Boolean, ? super f, E> onChangeBluetoothState) {
        l.g(context, "context");
        l.g(onChangeBluetoothState, "onChangeBluetoothState");
        this.context = context;
        this.onChangeBluetoothState = onChangeBluetoothState;
        this.bluetoothHeadsetReceiver = new a();
        this.bluetoothServiceListener = new C0485b();
    }

    private final BluetoothAdapter b() {
        if (Build.VERSION.SDK_INT < 31) {
            return BluetoothAdapter.getDefaultAdapter();
        }
        Object systemService = this.context.getSystemService("bluetooth");
        l.e(systemService, "null cannot be cast to non-null type android.bluetooth.BluetoothManager");
        return ((BluetoothManager) systemService).getAdapter();
    }

    public final void c() {
        BluetoothAdapter bluetoothAdapterB = b();
        if (bluetoothAdapterB == null) {
            bluetoothAdapterB = null;
        } else if (bluetoothAdapterB.getProfileProxy(this.context, this.bluetoothServiceListener, 1)) {
            IntentFilter intentFilter = new IntentFilter();
            intentFilter.addAction("android.bluetooth.a2dp.profile.action.CONNECTION_STATE_CHANGED");
            if (androidx.core.content.b.a(this.context, "android.permission.BLUETOOTH_CONNECT") != 0) {
                C3028c.f40820a.a("[BThandling] ActivityCompat.checkSelfPermission returned *not* PackageManager.PERMISSION_GRANTED ");
                return;
            } else {
                C3028c.f40820a.a("[BThandling] ActivityCompat.checkSelfPermission returned PackageManager.PERMISSION_GRANTED ");
                this.context.registerReceiver(this.bluetoothHeadsetReceiver, intentFilter);
            }
        }
        this.bluetoothAdapter = bluetoothAdapterB;
    }

    public final void d() {
        try {
            C3028c.f40820a.a("[BThandling] unregisterReceiver");
            this.context.unregisterReceiver(this.bluetoothHeadsetReceiver);
        } catch (Exception e10) {
            C3028c.f40820a.a(String.valueOf(e10.getMessage()));
        }
    }
}
