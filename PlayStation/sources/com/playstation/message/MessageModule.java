package com.playstation.message;

import android.app.Activity;
import android.content.Intent;
import android.database.Cursor;
import android.net.Uri;
import android.os.Bundle;
import android.provider.CalendarContract;
import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.BaseActivityEventListener;
import com.facebook.react.bridge.Callback;
import com.facebook.react.bridge.Promise;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.ReactContextBaseJavaModule;
import com.facebook.react.bridge.ReactMethod;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.bridge.WritableArray;
import com.facebook.react.bridge.WritableMap;
import com.facebook.react.bridge.WritableNativeMap;
import com.google.mlkit.nl.languageid.IdentifiedLanguage;
import java.io.File;
import java.io.FileNotFoundException;
import java.nio.ByteBuffer;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import java.util.Objects;
import p213n8.InterfaceC3017g;
import p213n8.InterfaceC3018h;

/* JADX INFO: loaded from: classes2.dex */
public class MessageModule extends ReactContextBaseJavaModule {
    private static final String E_GENERAL = "General";
    private static final String E_NOT_FOUND = "NotFound";
    private Callback calendarCallback;
    private int calendarTimestamp;
    BaseActivityEventListener listener;
    private long previousCalendarEventId;
    private final ReactApplicationContext reactContext;

    class a implements Runnable {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ ReadableArray f29337q;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        final /* synthetic */ Promise f29338u;

        a(ReadableArray readableArray, Promise promise) {
            this.f29337q = readableArray;
            this.f29338u = promise;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                this.f29338u.resolve(new p140ia.a().a(MessageModule.this.reactContext, this.f29337q));
            } catch (FileNotFoundException e10) {
                this.f29338u.reject(MessageModule.E_NOT_FOUND, e10);
            } catch (Exception e11) {
                this.f29338u.reject(MessageModule.E_GENERAL, e11);
            }
        }
    }

    class b implements Runnable {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ String f29340q;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        final /* synthetic */ Promise f29341u;

        b(String str, Promise promise) {
            this.f29340q = str;
            this.f29341u = promise;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                this.f29341u.resolve(new p140ia.a().b(MessageModule.this.reactContext, this.f29340q));
            } catch (FileNotFoundException e10) {
                this.f29341u.reject(MessageModule.E_NOT_FOUND, e10);
            } catch (Exception e11) {
                this.f29341u.reject(MessageModule.E_GENERAL, e11);
            }
        }
    }

    class d implements InterfaceC3017g {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Promise f29344a;

        d(Promise promise) {
            this.f29344a = promise;
        }

        @Override // p213n8.InterfaceC3017g
        public void onFailure(Exception exc) {
            this.f29344a.reject("Language identify failed.", exc);
        }
    }

    class e implements InterfaceC3018h<List<IdentifiedLanguage>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Promise f29346a;

        e(Promise promise) {
            this.f29346a = promise;
        }

        /* JADX WARN: Type inference fix 'apply assigned field type' failed
        java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
        	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
        	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
        	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
         */
        @Override // p213n8.InterfaceC3018h
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onSuccess(List<IdentifiedLanguage> list) {
            WritableArray writableArrayCreateArray = Arguments.createArray();
            for (IdentifiedLanguage identifiedLanguage : list) {
                WritableMap writableMapCreateMap = Arguments.createMap();
                writableMapCreateMap.putString("languageTag", identifiedLanguage.b());
                writableMapCreateMap.putDouble("confidence", identifiedLanguage.a());
                writableArrayCreateArray.pushMap(writableMapCreateMap);
            }
            this.f29346a.resolve(writableArrayCreateArray);
        }
    }

    public MessageModule(ReactApplicationContext reactApplicationContext) {
        super(reactApplicationContext);
        this.listener = new c();
        this.reactContext = reactApplicationContext;
    }

    /* JADX WARN: Code duplicated, block: B:29:0x006f  */
    @ReactMethod
    public void getGifDuration(String str, Promise promise) {
        Path path;
        try {
            if (Be.a.a(str)) {
                promise.reject(E_GENERAL, "Uri is null or empty.");
                return;
            }
            if (!str.startsWith("file:///") && !str.startsWith("content://")) {
                promise.reject(E_GENERAL, "Uri scheme is not supported.");
                return;
            }
            Uri uri = Uri.parse(str);
            if (Objects.equals(uri.getScheme(), "content")) {
                Cursor cursorQuery = this.reactContext.getContentResolver().query(uri, new String[]{"_data"}, null, null, null);
                if (cursorQuery != null) {
                    try {
                        if (cursorQuery.moveToFirst()) {
                            path = new File(cursorQuery.getString(cursorQuery.getColumnIndexOrThrow("_data"))).toPath();
                        } else {
                            path = null;
                        }
                    } catch (Throwable th) {
                        try {
                            cursorQuery.close();
                        } catch (Throwable th2) {
                            th.addSuppressed(th2);
                        }
                        throw th;
                    }
                } else {
                    path = null;
                }
                if (cursorQuery != null) {
                    cursorQuery.close();
                }
            } else {
                path = Objects.equals(uri.getScheme(), "file") ? new File(uri.getPath()).toPath() : null;
            }
            byte[] allBytes = Files.readAllBytes(path);
            ByteBuffer byteBufferWrap = ByteBuffer.wrap(allBytes);
            V3.d dVar = new V3.d();
            dVar.q(allBytes);
            V3.e eVar = new V3.e(new p164k4.b(com.bumptech.glide.c.e(this.reactContext).h(), null), dVar.c(), byteBufferWrap);
            int iA = eVar.a();
            int iM = 0;
            for (int i10 = 0; i10 < iA; i10++) {
                iM += eVar.m(i10);
            }
            promise.resolve(Integer.valueOf(iM));
        } catch (Exception e10) {
            promise.reject(E_GENERAL, e10);
        }
    }

    @Override // com.facebook.react.bridge.NativeModule
    public String getName() {
        return "Message";
    }

    @ReactMethod
    public void identifyLanguage(String str, Promise promise) {
        I9.a.a().a0(str).g(new e(promise)).e(new d(promise));
    }

    @ReactMethod
    public void reduceImage(ReadableArray readableArray, Promise promise) {
        new Thread(new a(readableArray, promise)).start();
    }

    @ReactMethod
    public void resizeToSquare(String str, Promise promise) {
        new Thread(new b(str, promise)).start();
    }

    @ReactMethod
    public void showEventEditView(String str, int i10, Callback callback) {
        this.calendarCallback = callback;
        this.calendarTimestamp = i10;
        this.reactContext.addActivityEventListener(this.listener);
        long j10 = ((long) i10) * 1000;
        Intent intentPutExtra = new Intent("android.intent.action.INSERT").setData(CalendarContract.Events.CONTENT_URI).putExtra("beginTime", j10).putExtra("endTime", j10 + 3600).putExtra("calendar_id", 3).putExtra("title", str);
        if (intentPutExtra.resolveActivity(this.reactContext.getPackageManager()) != null) {
            this.reactContext.startActivityForResult(intentPutExtra, 10000, Bundle.EMPTY);
        }
    }

    class c extends BaseActivityEventListener {
        c() {
        }

        @Override // com.facebook.react.bridge.BaseActivityEventListener, com.facebook.react.bridge.ActivityEventListener
        public void onActivityResult(Activity activity, int i10, int i11, Intent intent) {
            if (i10 == 10000) {
                boolean z10 = i11 == -1;
                WritableNativeMap writableNativeMap = new WritableNativeMap();
                writableNativeMap.putBoolean("saved", z10);
                writableNativeMap.putBoolean("canceled", !z10);
                writableNativeMap.putInt("startTime", MessageModule.this.calendarTimestamp);
                MessageModule.this.calendarCallback.invoke(writableNativeMap);
            }
        }

        @Override // com.facebook.react.bridge.BaseActivityEventListener, com.facebook.react.bridge.ActivityEventListener
        public void onNewIntent(Intent intent) {
        }
    }
}
