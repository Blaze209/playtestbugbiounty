package com.imagepicker;

import android.app.Activity;
import android.content.ActivityNotFoundException;
import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import com.facebook.react.bridge.ActivityEventListener;
import com.facebook.react.bridge.Callback;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.ReadableMap;
import java.io.File;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.Executors;

/* JADX INFO: compiled from: ImagePickerModuleImpl.java */
/* JADX INFO: loaded from: classes2.dex */
public class d implements ActivityEventListener {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private Uri f29150q;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private ReactApplicationContext f29151u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    Callback f29152v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    h f29153w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    Uri f29154x;

    public d(ReactApplicationContext reactApplicationContext) {
        this.f29151u = reactApplicationContext;
        reactApplicationContext.addActivityEventListener(this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void b(List list) {
        try {
            try {
                this.f29152v.invoke(j.w(list, this.f29153w, this.f29151u));
            } catch (RuntimeException e10) {
                this.f29152v.invoke(j.j(j.f29172d, e10.getMessage()));
            }
        } finally {
            this.f29152v = null;
        }
    }

    public void c(ReadableMap readableMap, Callback callback) {
        Intent intent;
        File fileC;
        int i10;
        if (!j.z(this.f29151u)) {
            callback.invoke(j.j(j.f29170b, null));
            return;
        }
        Activity currentActivity = this.f29151u.getCurrentActivity();
        if (currentActivity == null) {
            callback.invoke(j.j(j.f29172d, "Activity error"));
            return;
        }
        if (!j.A(this.f29151u, currentActivity)) {
            callback.invoke(j.j(j.f29172d, j.f29175g));
            return;
        }
        this.f29152v = callback;
        h hVar = new h(readableMap);
        this.f29153w = hVar;
        if (hVar.f29165h.booleanValue() && Build.VERSION.SDK_INT <= 28 && !j.y(currentActivity)) {
            callback.invoke(j.j(j.f29171c, null));
            return;
        }
        if (this.f29153w.f29168k.equals(j.f29174f)) {
            intent = new Intent("android.media.action.VIDEO_CAPTURE");
            intent.putExtra("android.intent.extra.videoQuality", this.f29153w.f29161d);
            int i11 = this.f29153w.f29166i;
            if (i11 > 0) {
                intent.putExtra("android.intent.extra.durationLimit", i11);
            }
            fileC = j.c(this.f29151u, "mp4");
            this.f29154x = j.d(fileC, this.f29151u);
            i10 = 13002;
        } else {
            intent = new Intent("android.media.action.IMAGE_CAPTURE");
            fileC = j.c(this.f29151u, "jpg");
            this.f29154x = j.d(fileC, this.f29151u);
            i10 = 13001;
        }
        if (this.f29153w.f29167j.booleanValue()) {
            j.I(intent);
        }
        this.f29150q = Uri.fromFile(fileC);
        intent.putExtra("output", this.f29154x);
        intent.addFlags(3);
        try {
            currentActivity.startActivityForResult(intent, i10);
        } catch (ActivityNotFoundException e10) {
            callback.invoke(j.j(j.f29172d, e10.getMessage()));
            this.f29152v = null;
        }
    }

    public void d(ReadableMap readableMap, Callback callback) {
        p051d.f.InterfaceC0373f interfaceC0373f;
        Intent intentD;
        Activity currentActivity = this.f29151u.getCurrentActivity();
        if (currentActivity == null) {
            callback.invoke(j.j(j.f29172d, "Activity error"));
            return;
        }
        this.f29152v = callback;
        h hVar = new h(readableMap);
        this.f29153w = hVar;
        int i10 = hVar.f29158a;
        boolean z10 = i10 == 1;
        boolean zEquals = hVar.f29168k.equals(j.f29173e);
        boolean zEquals2 = this.f29153w.f29168k.equals(j.f29174f);
        if (zEquals) {
            interfaceC0373f = d.f.c.f30695a;
        } else {
            interfaceC0373f = zEquals2 ? d.f.e.f30697a : d.f.b.f30694a;
        }
        p035c.g gVarA = new c.g.a().b(interfaceC0373f).a();
        if (z10) {
            intentD = new p051d.f().a(this.f29151u.getApplicationContext(), gVarA);
        } else {
            intentD = (i10 > 1 ? new p051d.d(i10) : new p051d.d()).a(this.f29151u.getApplicationContext(), gVarA);
        }
        try {
            currentActivity.startActivityForResult(intentD, 13003);
        } catch (ActivityNotFoundException e10) {
            callback.invoke(j.j(j.f29172d, e10.getMessage()));
            this.f29152v = null;
        }
    }

    void e(final List<Uri> list) {
        Executors.newSingleThreadExecutor().submit(new Runnable() { // from class: com.imagepicker.c
            @Override // java.lang.Runnable
            public final void run() {
                this.f29148q.b(list);
            }
        });
    }

    @Override // com.facebook.react.bridge.ActivityEventListener
    public void onActivityResult(Activity activity, int i10, int i11, Intent intent) {
        if (!j.D(i10) || this.f29152v == null) {
            return;
        }
        if (i11 != -1) {
            if (i10 == 13001) {
                j.e(this.f29150q);
            }
            try {
                try {
                    this.f29152v.invoke(j.i());
                    this.f29152v = null;
                    return;
                } catch (RuntimeException e10) {
                    this.f29152v.invoke(j.j(j.f29172d, e10.getMessage()));
                    this.f29152v = null;
                }
            } catch (Throwable th) {
                this.f29152v = null;
                throw th;
            }
        }
        switch (i10) {
            case 13001:
                if (this.f29153w.f29165h.booleanValue()) {
                    j.H(this.f29154x, this.f29151u, "photo");
                }
                e(Collections.singletonList(this.f29150q));
                return;
            case 13002:
                if (this.f29153w.f29165h.booleanValue()) {
                    j.H(this.f29154x, this.f29151u, "video");
                }
                e(Collections.singletonList(this.f29150q));
                return;
            case 13003:
                e(j.a(intent));
                return;
            default:
                return;
        }
    }

    @Override // com.facebook.react.bridge.ActivityEventListener
    public void onNewIntent(Intent intent) {
    }
}
