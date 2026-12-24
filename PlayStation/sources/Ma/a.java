package Ma;

import android.annotation.TargetApi;
import android.content.Context;
import android.content.SharedPreferences;
import android.os.Build;
import android.preference.PreferenceManager;
import android.provider.Settings;
import android.text.TextUtils;
import android.util.Base64;
import android.util.Log;
import com.psmobilerndraganddrop.PsMobileRnDragAndDropViewManager;
import java.io.UnsupportedEncodingException;
import java.security.GeneralSecurityException;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: SecurePreferences.java */
/* JADX INFO: loaded from: classes2.dex */
public class a implements SharedPreferences {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static boolean f5990d = false;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final String f5991e = "Ma.a";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private SharedPreferences f5992a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private fc.a.c f5993b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f5994c;

    /* JADX INFO: compiled from: SecurePreferences.java */
    public class b implements SharedPreferences.Editor {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private SharedPreferences.Editor f5995a;

        @Override // android.content.SharedPreferences.Editor
        @TargetApi(9)
        public void apply() {
            this.f5995a.apply();
        }

        @Override // android.content.SharedPreferences.Editor
        public SharedPreferences.Editor clear() {
            this.f5995a.clear();
            return this;
        }

        @Override // android.content.SharedPreferences.Editor
        public boolean commit() {
            return this.f5995a.commit();
        }

        @Override // android.content.SharedPreferences.Editor
        public SharedPreferences.Editor putBoolean(String str, boolean z10) {
            this.f5995a.putString(a.i(str), a.this.e(Boolean.toString(z10)));
            return this;
        }

        @Override // android.content.SharedPreferences.Editor
        public SharedPreferences.Editor putFloat(String str, float f10) {
            this.f5995a.putString(a.i(str), a.this.e(Float.toString(f10)));
            return this;
        }

        @Override // android.content.SharedPreferences.Editor
        public SharedPreferences.Editor putInt(String str, int i10) {
            this.f5995a.putString(a.i(str), a.this.e(Integer.toString(i10)));
            return this;
        }

        @Override // android.content.SharedPreferences.Editor
        public SharedPreferences.Editor putLong(String str, long j10) {
            this.f5995a.putString(a.i(str), a.this.e(Long.toString(j10)));
            return this;
        }

        @Override // android.content.SharedPreferences.Editor
        public SharedPreferences.Editor putString(String str, String str2) {
            this.f5995a.putString(a.i(str), a.this.e(str2));
            return this;
        }

        @Override // android.content.SharedPreferences.Editor
        @TargetApi(PsMobileRnDragAndDropViewManager.COMMAND_SHOW_DRAG_READY)
        public SharedPreferences.Editor putStringSet(String str, Set<String> set) {
            HashSet hashSet = new HashSet(set.size());
            Iterator<String> it = set.iterator();
            while (it.hasNext()) {
                hashSet.add(a.this.e(it.next()));
            }
            this.f5995a.putStringSet(a.i(str), hashSet);
            return this;
        }

        @Override // android.content.SharedPreferences.Editor
        public SharedPreferences.Editor remove(String str) {
            this.f5995a.remove(a.i(str));
            return this;
        }

        private b() {
            this.f5995a = a.this.f5992a.edit();
        }
    }

    public a(Context context, String str, String str2) {
        this(context, null, str, str2);
    }

    private String c(String str) {
        if (TextUtils.isEmpty(str)) {
            return str;
        }
        try {
            return p096fc.a.d(new p096fc.a.C0397a(str), this.f5993b);
        } catch (UnsupportedEncodingException e10) {
            if (!f5990d) {
                return null;
            }
            Log.w(f5991e, "decrypt", e10);
            return null;
        } catch (GeneralSecurityException e11) {
            if (!f5990d) {
                return null;
            }
            Log.w(f5991e, "decrypt", e11);
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String e(String str) {
        if (TextUtils.isEmpty(str)) {
            return str;
        }
        try {
            return p096fc.a.f(str, this.f5993b).toString();
        } catch (UnsupportedEncodingException e10) {
            if (f5990d) {
                Log.w(f5991e, "encrypt", e10);
            }
            return null;
        } catch (GeneralSecurityException e11) {
            if (f5990d) {
                Log.w(f5991e, "encrypt", e11);
            }
            return null;
        }
    }

    private static String f(Context context) throws GeneralSecurityException {
        fc.a.c cVarL = p096fc.a.l(context.getPackageName(), g(context).getBytes());
        if (cVarL != null) {
            return i(cVarL.toString());
        }
        throw new GeneralSecurityException("Key not generated");
    }

    private static String g(Context context) {
        try {
            String str = (String) Build.class.getField("SERIAL").get(null);
            return TextUtils.isEmpty(str) ? Settings.Secure.getString(context.getContentResolver(), "android_id") : str;
        } catch (Exception unused) {
            return Settings.Secure.getString(context.getContentResolver(), "android_id");
        }
    }

    private SharedPreferences h(Context context, String str) {
        this.f5994c = this.f5994c;
        return TextUtils.isEmpty(str) ? PreferenceManager.getDefaultSharedPreferences(context) : context.getSharedPreferences(str, 0);
    }

    public static String i(String str) {
        try {
            MessageDigest messageDigest = MessageDigest.getInstance("SHA-256");
            byte[] bytes = str.getBytes("UTF-8");
            messageDigest.update(bytes, 0, bytes.length);
            return Base64.encodeToString(messageDigest.digest(), 2);
        } catch (UnsupportedEncodingException e10) {
            if (!f5990d) {
                return null;
            }
            Log.w(f5991e, "Problem generating hash", e10);
            return null;
        } catch (NoSuchAlgorithmException e11) {
            if (!f5990d) {
                return null;
            }
            Log.w(f5991e, "Problem generating hash", e11);
            return null;
        }
    }

    @Override // android.content.SharedPreferences
    public boolean contains(String str) {
        return this.f5992a.contains(i(str));
    }

    @Override // android.content.SharedPreferences
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public b edit() {
        return new b();
    }

    @Override // android.content.SharedPreferences
    public Map<String, String> getAll() {
        Map<String, ?> all = this.f5992a.getAll();
        HashMap map = new HashMap(all.size());
        for (Map.Entry<String, ?> entry : all.entrySet()) {
            try {
                Object value = entry.getValue();
                if (value != null && !value.equals(this.f5993b.toString())) {
                    map.put(entry.getKey(), c(value.toString()));
                }
            } catch (Exception e10) {
                if (f5990d) {
                    Log.w(f5991e, "error during getAll", e10);
                }
                map.put(entry.getKey(), entry.getValue().toString());
            }
        }
        return map;
    }

    @Override // android.content.SharedPreferences
    public boolean getBoolean(String str, boolean z10) {
        String string = this.f5992a.getString(i(str), null);
        if (string == null) {
            return z10;
        }
        try {
            return Boolean.parseBoolean(c(string));
        } catch (NumberFormatException e10) {
            throw new ClassCastException(e10.getMessage());
        }
    }

    @Override // android.content.SharedPreferences
    public float getFloat(String str, float f10) {
        String string = this.f5992a.getString(i(str), null);
        if (string == null) {
            return f10;
        }
        try {
            return Float.parseFloat(c(string));
        } catch (NumberFormatException e10) {
            throw new ClassCastException(e10.getMessage());
        }
    }

    @Override // android.content.SharedPreferences
    public int getInt(String str, int i10) {
        String string = this.f5992a.getString(i(str), null);
        if (string == null) {
            return i10;
        }
        try {
            return Integer.parseInt(c(string));
        } catch (NumberFormatException e10) {
            throw new ClassCastException(e10.getMessage());
        }
    }

    @Override // android.content.SharedPreferences
    public long getLong(String str, long j10) {
        String string = this.f5992a.getString(i(str), null);
        if (string == null) {
            return j10;
        }
        try {
            return Long.parseLong(c(string));
        } catch (NumberFormatException e10) {
            throw new ClassCastException(e10.getMessage());
        }
    }

    @Override // android.content.SharedPreferences
    public String getString(String str, String str2) {
        String string = this.f5992a.getString(i(str), null);
        return string != null ? c(string) : str2;
    }

    @Override // android.content.SharedPreferences
    @TargetApi(PsMobileRnDragAndDropViewManager.COMMAND_SHOW_DRAG_READY)
    public Set<String> getStringSet(String str, Set<String> set) {
        Set<String> stringSet = this.f5992a.getStringSet(i(str), null);
        if (stringSet == null) {
            return set;
        }
        HashSet hashSet = new HashSet(stringSet.size());
        Iterator<String> it = stringSet.iterator();
        while (it.hasNext()) {
            hashSet.add(c(it.next()));
        }
        return hashSet;
    }

    @Override // android.content.SharedPreferences
    public void registerOnSharedPreferenceChangeListener(SharedPreferences.OnSharedPreferenceChangeListener onSharedPreferenceChangeListener) {
        this.f5992a.registerOnSharedPreferenceChangeListener(onSharedPreferenceChangeListener);
    }

    @Override // android.content.SharedPreferences
    public void unregisterOnSharedPreferenceChangeListener(SharedPreferences.OnSharedPreferenceChangeListener onSharedPreferenceChangeListener) {
        this.f5992a.unregisterOnSharedPreferenceChangeListener(onSharedPreferenceChangeListener);
    }

    private a(Context context, fc.a.c cVar, String str, String str2) {
        if (this.f5992a == null) {
            this.f5992a = h(context, str2);
        }
        if (cVar != null) {
            this.f5993b = cVar;
            return;
        }
        if (!TextUtils.isEmpty(str)) {
            try {
                fc.a.c cVarL = p096fc.a.l(str, g(context).getBytes());
                this.f5993b = cVarL;
                if (cVarL != null) {
                    return;
                } else {
                    throw new GeneralSecurityException("Problem generating Key From Password");
                }
            } catch (GeneralSecurityException e10) {
                if (f5990d) {
                    Log.e(f5991e, "Error init using user password:" + e10.getMessage());
                }
                throw new IllegalStateException(e10);
            }
        }
        try {
            String strF = f(context);
            String string = this.f5992a.getString(strF, null);
            if (string == null) {
                this.f5993b = p096fc.a.k();
                if (!this.f5992a.edit().putString(strF, this.f5993b.toString()).commit()) {
                    Log.w(f5991e, "Key not committed to prefs");
                }
            } else {
                this.f5993b = p096fc.a.o(string);
            }
            if (this.f5993b != null) {
            } else {
                throw new GeneralSecurityException("Problem generating Key");
            }
        } catch (GeneralSecurityException e11) {
            if (f5990d) {
                Log.e(f5991e, "Error init:" + e11.getMessage());
            }
            throw new IllegalStateException(e11);
        }
    }
}
