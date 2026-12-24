package U2;

import android.app.Activity;
import android.content.Intent;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.modules.appstate.AppStateModule;
import com.reactnativecommunity.clipboard.ClipboardModule;

/* JADX INFO: compiled from: InstagramStoriesShare.java */
/* JADX INFO: loaded from: classes.dex */
public class h extends n {
    public h(ReactApplicationContext reactApplicationContext) {
        super(reactApplicationContext);
        n(new Intent("com.instagram.share.ADD_TO_STORY"));
    }

    private void q(ReadableMap readableMap) {
        String string;
        String string2;
        String str;
        if (!m.j("backgroundImage", readableMap) && !m.j("backgroundVideo", readableMap) && !m.j("stickerImage", readableMap)) {
            throw new IllegalArgumentException("Invalid background or sticker assets provided.");
        }
        Activity currentActivity = this.f9404a.getCurrentActivity();
        if (currentActivity == null) {
            p.a("Something went wrong");
            return;
        }
        this.f9405b.putExtra("source_application", readableMap.getString("appId"));
        this.f9405b.putExtra("bottom_background_color", "#906df4");
        this.f9405b.putExtra("top_background_color", "#837DF4");
        if (m.j("attributionURL", readableMap)) {
            this.f9405b.putExtra("content_url", readableMap.getString("attributionURL"));
        }
        if (m.j("backgroundTopColor", readableMap)) {
            this.f9405b.putExtra("top_background_color", readableMap.getString("backgroundTopColor"));
        }
        if (m.j("backgroundBottomColor", readableMap)) {
            this.f9405b.putExtra("bottom_background_color", readableMap.getString("backgroundBottomColor"));
        }
        Boolean boolValueOf = Boolean.FALSE;
        if (m.j("useInternalStorage", readableMap)) {
            boolValueOf = Boolean.valueOf(readableMap.getBoolean("useInternalStorage"));
        }
        boolean z10 = m.j("backgroundImage", readableMap) || m.j("backgroundVideo", readableMap);
        if (z10) {
            if (m.j("backgroundImage", readableMap)) {
                string = readableMap.getString("backgroundImage");
            } else {
                if (m.j("backgroundVideo", readableMap)) {
                    string2 = readableMap.getString("backgroundVideo");
                    str = "video/*";
                } else {
                    string = "";
                }
                T2.f fVar = new T2.f(string2, str, AppStateModule.APP_STATE_BACKGROUND, boolValueOf, this.f9404a);
                this.f9405b.setDataAndType(fVar.d(), fVar.c());
                this.f9405b.setFlags(1);
            }
            str = ClipboardModule.MIMETYPE_JPEG;
            string2 = string;
            T2.f fVar2 = new T2.f(string2, str, AppStateModule.APP_STATE_BACKGROUND, boolValueOf, this.f9404a);
            this.f9405b.setDataAndType(fVar2.d(), fVar2.c());
            this.f9405b.setFlags(1);
        }
        if (m.j("stickerImage", readableMap)) {
            T2.f fVar3 = new T2.f(readableMap.getString("stickerImage"), ClipboardModule.MIMETYPE_PNG, "sticker", boolValueOf, this.f9404a);
            if (!z10) {
                this.f9405b.setType("image/*");
            }
            this.f9405b.putExtra("interactive_asset_uri", fVar3.d());
            currentActivity.grantUriPermission("com.instagram.android", fVar3.d(), 1);
        }
    }

    @Override // U2.m
    protected String b() {
        return null;
    }

    @Override // U2.m
    protected String h() {
        return "com.instagram.android";
    }

    @Override // U2.m
    protected String i() {
        return "https://play.google.com/store/apps/details?id=com.instagram.android";
    }

    @Override // U2.n, U2.m
    public void l(ReadableMap readableMap) {
        super.l(readableMap);
        q(readableMap);
        p(readableMap);
    }
}
