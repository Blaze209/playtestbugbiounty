package Mb;

import Ob.i;
import Ob.o;
import Ob.p;
import android.content.SharedPreferences;
import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: NpSharedPreferencesImpl.java */
/* JADX INFO: loaded from: classes2.dex */
final class b implements SharedPreferences {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final String f5999d = "a";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final File f6000a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final File f6001b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final C0085b f6002c;

    /* JADX INFO: renamed from: Mb.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: NpSharedPreferencesImpl.java */
    private static class C0085b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final HashMap<String, Object> f6003a;

        private C0085b() {
            this.f6003a = new HashMap<>();
        }
    }

    /* JADX INFO: compiled from: NpSharedPreferencesImpl.java */
    private final class c implements SharedPreferences.Editor {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Map<String, Object> f6004a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private boolean f6005b;

        private c() {
            this.f6004a = new HashMap();
            this.f6005b = false;
        }

        private void a() {
            Object obj;
            synchronized (this) {
                try {
                    if (this.f6005b) {
                        b.this.f6002c.f6003a.clear();
                        this.f6005b = false;
                    }
                    for (Map.Entry<String, Object> entry : this.f6004a.entrySet()) {
                        String key = entry.getKey();
                        Object value = entry.getValue();
                        if (value == this) {
                            if (b.this.f6002c.f6003a.containsKey(key)) {
                                b.this.f6002c.f6003a.remove(key);
                            }
                        } else if (!b.this.f6002c.f6003a.containsKey(key) || (obj = b.this.f6002c.f6003a.get(key)) == null || !obj.equals(value)) {
                            b.this.f6002c.f6003a.put(key, value);
                        }
                    }
                    this.f6004a.clear();
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        @Override // android.content.SharedPreferences.Editor
        public void apply() {
            synchronized (b.this.f6002c) {
                a();
                b.this.e();
                b.this.l();
            }
        }

        @Override // android.content.SharedPreferences.Editor
        public SharedPreferences.Editor clear() {
            synchronized (this) {
                this.f6005b = true;
            }
            return this;
        }

        @Override // android.content.SharedPreferences.Editor
        public boolean commit() {
            boolean zL;
            synchronized (b.this.f6002c) {
                a();
                b.this.e();
                zL = b.this.l();
            }
            return zL;
        }

        @Override // android.content.SharedPreferences.Editor
        public SharedPreferences.Editor putBoolean(String str, boolean z10) {
            synchronized (this) {
                this.f6004a.put(str, Boolean.valueOf(z10));
            }
            return this;
        }

        @Override // android.content.SharedPreferences.Editor
        public SharedPreferences.Editor putFloat(String str, float f10) {
            synchronized (this) {
                this.f6004a.put(str, Float.valueOf(f10));
            }
            return this;
        }

        @Override // android.content.SharedPreferences.Editor
        public SharedPreferences.Editor putInt(String str, int i10) {
            synchronized (this) {
                this.f6004a.put(str, Integer.valueOf(i10));
            }
            return this;
        }

        @Override // android.content.SharedPreferences.Editor
        public SharedPreferences.Editor putLong(String str, long j10) {
            synchronized (this) {
                this.f6004a.put(str, Long.valueOf(j10));
            }
            return this;
        }

        @Override // android.content.SharedPreferences.Editor
        public SharedPreferences.Editor putString(String str, String str2) {
            synchronized (this) {
                this.f6004a.put(str, str2);
            }
            return this;
        }

        @Override // android.content.SharedPreferences.Editor
        public SharedPreferences.Editor putStringSet(String str, Set<String> set) {
            synchronized (this) {
                this.f6004a.put(str, set == null ? null : new HashSet(set));
            }
            return this;
        }

        @Override // android.content.SharedPreferences.Editor
        public SharedPreferences.Editor remove(String str) {
            synchronized (this) {
                this.f6004a.put(str, this);
            }
            return this;
        }
    }

    b(File file) {
        C0085b c0085b = new C0085b();
        this.f6002c = c0085b;
        this.f6000a = file;
        this.f6001b = g(file);
        synchronized (c0085b) {
            j();
            e();
        }
    }

    private static FileOutputStream b(File file) {
        FileOutputStream fileOutputStream;
        try {
            fileOutputStream = new FileOutputStream(file);
        } catch (FileNotFoundException unused) {
            if (!file.getParentFile().mkdirs()) {
                o.k(f5999d, "Failed to create directory for SharedPreferences. file=%s", file);
                return null;
            }
            try {
                fileOutputStream = new FileOutputStream(file);
            } catch (FileNotFoundException e10) {
                o.k(f5999d, "Failed to create SharedPreferences. file=%s, e=%s, msg=%s", file, e10.getClass().getSimpleName(), e10.getMessage());
                return null;
            }
        }
        return fileOutputStream;
    }

    private static HashMap<String, Object> d(byte[] bArr) {
        return (HashMap) p.a(bArr);
    }

    private static byte[] f(HashMap<String, Object> map) {
        return p.b(map);
    }

    private static File g(File file) {
        return new File(file.getPath() + ".bak");
    }

    private boolean j() throws Throwable {
        if (this.f6001b.exists()) {
            if (this.f6000a.exists() && !this.f6000a.delete()) {
                o.k(f5999d, "Failed to delete. file=%s", this.f6000a);
            }
            if (!this.f6001b.renameTo(this.f6000a)) {
                o.k(f5999d, "Failed to rename. from=%s, to=%s", this.f6001b, this.f6000a);
            }
            o.i(f5999d, "Recover backup file. file=%s", this.f6000a);
        }
        if (!this.f6000a.exists()) {
            return true;
        }
        if (!this.f6000a.canRead()) {
            o.k(f5999d, "Permission denied. file=%s", this.f6000a);
            return false;
        }
        BufferedInputStream bufferedInputStream = null;
        try {
            try {
                BufferedInputStream bufferedInputStream2 = new BufferedInputStream(new FileInputStream(this.f6000a));
                try {
                    ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                    i.b(bufferedInputStream2, byteArrayOutputStream);
                    this.f6002c.f6003a.putAll(d(byteArrayOutputStream.toByteArray()));
                    o.o(f5999d, "Succeeded to load. file=%s", this.f6000a);
                    i.a(bufferedInputStream2);
                    return true;
                } catch (IOException e10) {
                    e = e10;
                    e = e;
                    bufferedInputStream = bufferedInputStream2;
                    o.k(f5999d, "Failed to load. file=%s, e=%s, msg=%s", this.f6000a, e.getClass().getSimpleName(), e.getMessage());
                    i.a(bufferedInputStream);
                    return false;
                } catch (ClassCastException e11) {
                    e = e11;
                    e = e;
                    bufferedInputStream = bufferedInputStream2;
                    o.k(f5999d, "Failed to load. file=%s, e=%s, msg=%s", this.f6000a, e.getClass().getSimpleName(), e.getMessage());
                    i.a(bufferedInputStream);
                    return false;
                } catch (ClassNotFoundException e12) {
                    e = e12;
                    e = e;
                    bufferedInputStream = bufferedInputStream2;
                    o.k(f5999d, "Failed to load. file=%s, e=%s, msg=%s", this.f6000a, e.getClass().getSimpleName(), e.getMessage());
                    i.a(bufferedInputStream);
                    return false;
                } catch (Throwable th) {
                    th = th;
                    bufferedInputStream = bufferedInputStream2;
                    i.a(bufferedInputStream);
                    throw th;
                }
            } catch (Throwable th2) {
                th = th2;
            }
        } catch (IOException e13) {
            e = e13;
        } catch (ClassCastException e14) {
            e = e14;
        } catch (ClassNotFoundException e15) {
            e = e15;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean l() {
        if (this.f6000a.exists()) {
            if (this.f6001b.exists()) {
                String str = f5999d;
                o.o(str, "Deleted to file. file=%s", this.f6000a);
                if (!this.f6000a.delete()) {
                    o.k(str, "Failed to delete. file=%s", this.f6000a);
                }
            } else {
                if (!this.f6000a.renameTo(this.f6001b)) {
                    o.k(f5999d, "Failed to create backup file. file=%s", this.f6001b);
                    return false;
                }
                o.o(f5999d, "Succeeded to create backup file. file=%s", this.f6001b);
            }
        }
        FileOutputStream fileOutputStreamB = b(this.f6000a);
        if (fileOutputStreamB == null) {
            return false;
        }
        BufferedOutputStream bufferedOutputStream = new BufferedOutputStream(fileOutputStreamB);
        try {
            try {
                bufferedOutputStream.write(f(this.f6002c.f6003a));
                bufferedOutputStream.flush();
                String str2 = f5999d;
                o.o(str2, "Succeeded to save. file=%s", this.f6000a);
                if (this.f6001b.exists() && !this.f6001b.delete()) {
                    o.k(str2, "Failed to delete. file=%s", this.f6001b);
                }
                i.a(bufferedOutputStream);
                return true;
            } catch (IOException e10) {
                String str3 = f5999d;
                o.k(str3, "Failed to save. file=%s, e=%s, msg=%s", this.f6000a, e10.getClass().getSimpleName(), e10.getMessage());
                i.a(bufferedOutputStream);
                if (this.f6000a.exists() && !this.f6000a.delete()) {
                    o.k(str3, "Failed to clean up partially-written file. file=%s", this.f6000a);
                }
                return false;
            }
        } catch (Throwable th) {
            i.a(bufferedOutputStream);
            throw th;
        }
    }

    @Override // android.content.SharedPreferences
    public boolean contains(String str) {
        boolean zContainsKey;
        synchronized (this.f6002c) {
            zContainsKey = this.f6002c.f6003a.containsKey(str);
        }
        return zContainsKey;
    }

    @Override // android.content.SharedPreferences
    public SharedPreferences.Editor edit() {
        return new c();
    }

    @Override // android.content.SharedPreferences
    public Map<String, ?> getAll() {
        HashMap map;
        synchronized (this.f6002c) {
            map = new HashMap(this.f6002c.f6003a);
        }
        return map;
    }

    @Override // android.content.SharedPreferences
    public boolean getBoolean(String str, boolean z10) {
        synchronized (this.f6002c) {
            try {
                Boolean bool = (Boolean) c(this.f6002c.f6003a.get(str));
                if (bool != null) {
                    z10 = bool.booleanValue();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return z10;
    }

    @Override // android.content.SharedPreferences
    public float getFloat(String str, float f10) {
        synchronized (this.f6002c) {
            try {
                Float f11 = (Float) c(this.f6002c.f6003a.get(str));
                if (f11 != null) {
                    f10 = f11.floatValue();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return f10;
    }

    @Override // android.content.SharedPreferences
    public int getInt(String str, int i10) {
        synchronized (this.f6002c) {
            try {
                Integer num = (Integer) c(this.f6002c.f6003a.get(str));
                if (num != null) {
                    i10 = num.intValue();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return i10;
    }

    @Override // android.content.SharedPreferences
    public long getLong(String str, long j10) {
        synchronized (this.f6002c) {
            try {
                Long l10 = (Long) c(this.f6002c.f6003a.get(str));
                if (l10 != null) {
                    j10 = l10.longValue();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return j10;
    }

    @Override // android.content.SharedPreferences
    public String getString(String str, String str2) {
        synchronized (this.f6002c) {
            String str3 = (String) c(this.f6002c.f6003a.get(str));
            if (str3 != null) {
                str2 = str3;
            }
        }
        return str2;
    }

    @Override // android.content.SharedPreferences
    public Set<String> getStringSet(String str, Set<String> set) {
        synchronized (this.f6002c) {
            Set<String> set2 = (Set) c(this.f6002c.f6003a.get(str));
            if (set2 != null) {
                set = set2;
            }
        }
        return set;
    }

    public boolean i() {
        boolean zIsEmpty;
        synchronized (this.f6002c) {
            zIsEmpty = this.f6002c.f6003a.isEmpty();
        }
        return zIsEmpty;
    }

    @Override // android.content.SharedPreferences
    public void registerOnSharedPreferenceChangeListener(SharedPreferences.OnSharedPreferenceChangeListener onSharedPreferenceChangeListener) {
        throw new UnsupportedOperationException();
    }

    @Override // android.content.SharedPreferences
    public void unregisterOnSharedPreferenceChangeListener(SharedPreferences.OnSharedPreferenceChangeListener onSharedPreferenceChangeListener) {
        throw new UnsupportedOperationException();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void e() {
    }

    /* JADX WARN: Multi-variable type inference failed */
    private static <T> T c(Object obj) {
        return obj;
    }
}
