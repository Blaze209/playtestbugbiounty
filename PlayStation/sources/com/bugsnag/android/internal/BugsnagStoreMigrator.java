package com.bugsnag.android.internal;

import app.notifee.core.event.BlockStateEvent;
import java.io.File;
import kotlin.Lazy;
import kotlin.Metadata;
import p262qc.n;
import p262qc.t;
import p277rc.C3181o;

/* JADX INFO: compiled from: BugsnagStoreMigrator.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bÀ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0016\u0010\u0003\u001a\u00020\u00042\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0006H\u0007¨\u0006\u0007"}, d2 = {"Lcom/bugsnag/android/internal/BugsnagStoreMigrator;", "", "()V", "migrateLegacyFiles", "Ljava/io/File;", "persistenceDir", "Lkotlin/Lazy;", "bugsnag-android-core_release"}, k = 1, mv = {1, BlockStateEvent.TYPE_CHANNEL_BLOCKED, 1}, xi = 48)
public final class BugsnagStoreMigrator {
    public static final BugsnagStoreMigrator INSTANCE = new BugsnagStoreMigrator();

    private BugsnagStoreMigrator() {
    }

    public static final File migrateLegacyFiles(Lazy<? extends File> persistenceDir) {
        File value = persistenceDir.getValue();
        File file = new File(value, "bugsnag");
        if (!file.isDirectory()) {
            file.mkdirs();
        }
        for (n nVar : C3181o.o(t.a("last-run-info", "last-run-info"), t.a("bugsnag-sessions", "sessions"), t.a("user-info", "user-info"), t.a("bugsnag-native", "native"), t.a("bugsnag-errors", "errors"))) {
            String str = (String) nVar.a();
            String str2 = (String) nVar.b();
            File file2 = new File(value, str);
            if (file2.exists()) {
                file2.renameTo(new File(file, str2));
            }
        }
        return file;
    }
}
