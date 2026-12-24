package com.taluttasgiran.rnsecurestorage;

import android.content.SharedPreferences;
import com.facebook.react.bridge.Promise;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.ReactContextBaseJavaModule;
import com.facebook.react.bridge.ReactMethod;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.uimanager.O;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.Locale;

/* JADX INFO: loaded from: classes2.dex */
public class RNSecureStorageModule extends ReactContextBaseJavaModule {
    private SharedPreferences prefs;
    private a rnKeyStore;

    RNSecureStorageModule(ReactApplicationContext reactApplicationContext) {
        super(reactApplicationContext);
        if (useKeystore()) {
            this.rnKeyStore = new a();
        } else {
            this.prefs = new Ma.a(getReactApplicationContext(), null, "e4b001df9a082298dd090bb7455c45d92fbd5ddd.xml");
        }
    }

    public static boolean isRTL(Locale locale) {
        byte directionality = Character.getDirectionality(locale.getDisplayName().charAt(0));
        return directionality == 1 || directionality == 2;
    }

    private boolean useKeystore() {
        return true;
    }

    @ReactMethod
    public void exists(String str, Promise promise) {
        if (useKeystore()) {
            try {
                promise.resolve(Boolean.valueOf(this.rnKeyStore.h(getReactApplicationContext(), str)));
                return;
            } catch (Exception e10) {
                promise.reject(e10);
                return;
            }
        }
        try {
            promise.resolve(Boolean.valueOf(this.prefs.contains(str)));
        } catch (O e11) {
            promise.reject(e11);
        }
    }

    @ReactMethod
    public void get(String str, Promise promise) {
        if (!useKeystore()) {
            try {
                promise.resolve(this.prefs.getString(str, null));
                return;
            } catch (O e10) {
                promise.reject(e10);
                return;
            }
        }
        try {
            promise.resolve(this.rnKeyStore.l(getReactApplicationContext(), str));
        } catch (FileNotFoundException e11) {
            promise.reject(e11);
        } catch (Exception e12) {
            promise.reject(e12);
        }
    }

    @Override // com.facebook.react.bridge.NativeModule
    public String getName() {
        return "RNSecureStorage";
    }

    @ReactMethod
    public void remove(String str, Promise promise) {
        ArrayList arrayList = new ArrayList();
        if (!useKeystore()) {
            try {
                if (this.prefs.getString(str, null) == null) {
                    promise.reject("404", "RNSecureStorage: Could not find the key to delete.");
                } else {
                    this.prefs.edit().remove(str).apply();
                    promise.resolve("RNSecureStorage: Key removed successfully");
                }
                return;
            } catch (Exception e10) {
                promise.reject(e10);
                return;
            }
        }
        try {
            String[] strArr = {"SKS_DATA_FILE" + str, "SKS_KEY_FILE" + str};
            for (int i10 = 0; i10 < 2; i10++) {
                arrayList.add(Boolean.valueOf(getReactApplicationContext().deleteFile(strArr[i10])));
            }
            if (((Boolean) arrayList.get(0)).booleanValue() && ((Boolean) arrayList.get(1)).booleanValue()) {
                promise.resolve("RNSecureStorage: Key removed successfully");
                return;
            }
            promise.reject("404", "RNSecureStorage: Could not find the key to delete.");
        } catch (Exception e11) {
            promise.reject(e11);
        }
    }

    @ReactMethod
    public void set(String str, String str2, ReadableMap readableMap, Promise promise) {
        if (!useKeystore()) {
            try {
                SharedPreferences.Editor editorEdit = this.prefs.edit();
                editorEdit.putString(str, str2);
                editorEdit.apply();
                promise.resolve("RNSecureStorage: Key stored/updated successfully");
                return;
            } catch (Exception e10) {
                promise.reject(e10);
                return;
            }
        }
        try {
            Locale locale = Locale.getDefault();
            if (isRTL(locale)) {
                Locale.setDefault(Locale.ENGLISH);
                this.rnKeyStore.o(getReactApplicationContext(), str, str2);
                Locale.setDefault(locale);
                promise.resolve("RNSecureStorage: Key stored/updated successfully");
            } else {
                this.rnKeyStore.o(getReactApplicationContext(), str, str2);
                promise.resolve("RNSecureStorage: Key stored/updated successfully");
            }
        } catch (Exception e11) {
            promise.reject(e11);
        }
    }
}
