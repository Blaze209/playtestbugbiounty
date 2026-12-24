package T2;

import U2.h;
import U2.i;
import U2.j;
import U2.k;
import U2.l;
import U2.m;
import U2.o;
import U2.p;
import U2.q;
import U2.r;
import U2.s;
import U2.t;
import U2.u;
import android.app.Activity;
import android.content.ActivityNotFoundException;
import android.content.Intent;
import android.net.Uri;
import android.util.Log;
import app.notifee.core.event.BlockStateEvent;
import app.notifee.core.event.NotificationEvent;
import com.facebook.react.bridge.ActivityEventListener;
import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.Promise;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.bridge.WritableMap;
import com.psmobilerndraganddrop.PsMobileRnDragAndDropViewManager;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;

/* JADX INFO: compiled from: RNShareImpl.java */
/* JADX INFO: loaded from: classes.dex */
public class a implements ActivityEventListener {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    static ReactApplicationContext f8493q;

    /* JADX INFO: renamed from: T2.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: RNShareImpl.java */
    static /* synthetic */ class C0121a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f8494a;

        static {
            int[] iArr = new int[b.values().length];
            f8494a = iArr;
            try {
                iArr[b.generic.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f8494a[b.facebook.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f8494a[b.facebookstories.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f8494a[b.pagesmanager.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f8494a[b.twitter.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f8494a[b.whatsapp.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f8494a[b.whatsappbusiness.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f8494a[b.instagram.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f8494a[b.instagramstories.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f8494a[b.googleplus.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                f8494a[b.email.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                f8494a[b.pinterest.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                f8494a[b.sms.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                f8494a[b.snapchat.ordinal()] = 14;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                f8494a[b.messenger.ordinal()] = 15;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                f8494a[b.linkedin.ordinal()] = 16;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                f8494a[b.telegram.ordinal()] = 17;
            } catch (NoSuchFieldError unused17) {
            }
            try {
                f8494a[b.viber.ordinal()] = 18;
            } catch (NoSuchFieldError unused18) {
            }
        }
    }

    /* JADX INFO: compiled from: RNShareImpl.java */
    private enum b {
        facebook,
        facebookstories,
        generic,
        pagesmanager,
        twitter,
        whatsapp,
        whatsappbusiness,
        instagram,
        instagramstories,
        googleplus,
        email,
        pinterest,
        messenger,
        snapchat,
        sms,
        linkedin,
        telegram,
        viber;

        public static m d(String str, ReactApplicationContext reactApplicationContext) {
            switch (C0121a.f8494a[valueOf(str).ordinal()]) {
                case 1:
                    return new U2.e(reactApplicationContext);
                case 2:
                    return new U2.c(reactApplicationContext);
                case 3:
                    return new U2.d(reactApplicationContext);
                case 4:
                    return new U2.b(reactApplicationContext);
                case BlockStateEvent.TYPE_CHANNEL_BLOCKED /* 5 */:
                    return new r(reactApplicationContext);
                case BlockStateEvent.TYPE_CHANNEL_GROUP_BLOCKED /* 6 */:
                    return new u(reactApplicationContext);
                case NotificationEvent.TYPE_TRIGGER_NOTIFICATION_CREATED /* 7 */:
                    return new t(reactApplicationContext);
                case NotificationEvent.TYPE_FG_ALREADY_EXIST /* 8 */:
                    return new U2.g(reactApplicationContext);
                case 9:
                    return new h(reactApplicationContext);
                case PsMobileRnDragAndDropViewManager.COMMAND_START_DRAG /* 10 */:
                    return new U2.f(reactApplicationContext);
                case PsMobileRnDragAndDropViewManager.COMMAND_SHOW_DRAG_READY /* 11 */:
                    return new U2.a(reactApplicationContext);
                case PsMobileRnDragAndDropViewManager.COMMAND_CANCEL_DRAG_READY /* 12 */:
                    return new k(reactApplicationContext);
                case 13:
                    return new l(reactApplicationContext);
                case 14:
                    return new o(reactApplicationContext);
                case 15:
                    return new j(reactApplicationContext);
                case 16:
                    return new i(reactApplicationContext);
                case 17:
                    return new q(reactApplicationContext);
                case 18:
                    return new s(reactApplicationContext);
                default:
                    return null;
            }
        }
    }

    public a(ReactApplicationContext reactApplicationContext) {
        f8493q = reactApplicationContext;
        reactApplicationContext.addActivityEventListener(this);
    }

    public Map<String, Object> a() {
        HashMap map = new HashMap();
        for (b bVar : b.values()) {
            map.put(bVar.toString().toUpperCase(Locale.ROOT), bVar.toString());
        }
        return map;
    }

    public void b(String str, Promise promise) {
        try {
            String scheme = Uri.parse(str).getScheme();
            if (scheme == null || !scheme.equals("data")) {
                promise.resolve(Boolean.FALSE);
            } else {
                promise.resolve(Boolean.TRUE);
            }
        } catch (Exception e10) {
            Log.e("RNShare", e10.getMessage());
            e10.printStackTrace(System.out);
            promise.reject(e10.getMessage());
        }
    }

    public void c(String str, Promise promise) {
        try {
            promise.resolve(Boolean.valueOf(m.k(str, f8493q)));
        } catch (Exception e10) {
            Log.e("RNShare", e10.getMessage());
            promise.reject(e10.getMessage());
        }
    }

    public void d(int i10, int i11, Intent intent) {
        if (i10 == 16845) {
            if (i11 == 0) {
                WritableMap writableMapCreateMap = Arguments.createMap();
                writableMapCreateMap.putBoolean("success", false);
                writableMapCreateMap.putString("message", "CANCELED");
                p.b(writableMapCreateMap);
                return;
            }
            if (i11 == -1) {
                WritableMap writableMapCreateMap2 = Arguments.createMap();
                writableMapCreateMap2.putBoolean("success", true);
                p.b(writableMapCreateMap2);
            }
        }
    }

    public void e(ReadableMap readableMap, Promise promise) {
        p.e(promise);
        try {
            new U2.e(f8493q).l(readableMap);
        } catch (ActivityNotFoundException e10) {
            Log.e("RNShare", e10.getMessage());
            e10.printStackTrace(System.out);
            p.a("not_available");
        } catch (Exception e11) {
            Log.e("RNShare", e11.getMessage());
            e11.printStackTrace(System.out);
            p.a(e11.getMessage());
        }
    }

    public void f(ReadableMap readableMap, Promise promise) {
        p.e(promise);
        if (!m.j("social", readableMap)) {
            p.a("key 'social' missing in options");
            return;
        }
        try {
            m mVarD = b.d(readableMap.getString("social"), f8493q);
            if (mVarD == null) {
                throw new ActivityNotFoundException("Invalid share activity");
            }
            mVarD.l(readableMap);
        } catch (ActivityNotFoundException e10) {
            Log.e("RNShare", e10.getMessage());
            e10.printStackTrace(System.out);
            p.a(e10.getMessage());
        } catch (Exception e11) {
            Log.e("RNShare", e11.getMessage());
            e11.printStackTrace(System.out);
            p.a(e11.getMessage());
        }
    }

    @Override // com.facebook.react.bridge.ActivityEventListener
    public void onActivityResult(Activity activity, int i10, int i11, Intent intent) {
        d(i10, i11, intent);
    }

    @Override // com.facebook.react.bridge.ActivityEventListener
    public void onNewIntent(Intent intent) {
    }
}
