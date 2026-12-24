package com.bugsnag.android;

import android.util.JsonReader;
import app.notifee.core.event.BlockStateEvent;
import com.bugsnag.android.internal.StateObserver;
import com.bugsnag.android.internal.dag.Provider;
import java.io.File;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.C2926j;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: UserStore.kt */
/* JADX INFO: loaded from: classes.dex */
@kotlin.Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001BM\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u000e\u0010\b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u0004\u0012\b\b\u0002\u0010\t\u001a\u00020\u0005\u0012\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\u0004\u0012\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0012\u001a\u00020\u00022\u0006\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u0011\u0010\u0014\u001a\u0004\u0018\u00010\u0010H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u0015\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0016\u001a\u00020\u0010¢\u0006\u0004\b\u0018\u0010\u0019J\u0015\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u001b\u0010\u001cR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u001dR\u001a\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u001eR\u001c\u0010\b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\u001eR\u001a\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u001eR\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u001fR\u001a\u0010!\u001a\b\u0012\u0004\u0012\u00020\u00100 8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010\"R\u001c\u0010$\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00100#8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b$\u0010%¨\u0006&"}, d2 = {"Lcom/bugsnag/android/UserStore;", "", "", "persist", "Lcom/bugsnag/android/internal/dag/Provider;", "Ljava/io/File;", "persistentDir", "Lcom/bugsnag/android/DeviceIdStore$DeviceIds;", "deviceIdStore", "file", "Lcom/bugsnag/android/SharedPrefMigrator;", "sharedPrefMigrator", "Lcom/bugsnag/android/Logger;", "logger", "<init>", "(ZLcom/bugsnag/android/internal/dag/Provider;Lcom/bugsnag/android/internal/dag/Provider;Ljava/io/File;Lcom/bugsnag/android/internal/dag/Provider;Lcom/bugsnag/android/Logger;)V", "Lcom/bugsnag/android/User;", "user", "validUser", "(Lcom/bugsnag/android/User;)Z", "loadPersistedUser", "()Lcom/bugsnag/android/User;", "initialUser", "Lcom/bugsnag/android/UserState;", "load", "(Lcom/bugsnag/android/User;)Lcom/bugsnag/android/UserState;", "Lqc/E;", "save", "(Lcom/bugsnag/android/User;)V", "Z", "Lcom/bugsnag/android/internal/dag/Provider;", "Lcom/bugsnag/android/Logger;", "Lcom/bugsnag/android/SynchronizedStreamableStore;", "synchronizedStreamableStore", "Lcom/bugsnag/android/SynchronizedStreamableStore;", "Ljava/util/concurrent/atomic/AtomicReference;", "previousUser", "Ljava/util/concurrent/atomic/AtomicReference;", "bugsnag-android-core_release"}, k = 1, mv = {1, BlockStateEvent.TYPE_CHANNEL_BLOCKED, 1}, xi = 48)
public final class UserStore {
    private final Provider<DeviceIdStore.DeviceIds> deviceIdStore;
    private final Logger logger;
    private final boolean persist;
    private final Provider<File> persistentDir;
    private final AtomicReference<User> previousUser;
    private final Provider<SharedPrefMigrator> sharedPrefMigrator;
    private final SynchronizedStreamableStore<User> synchronizedStreamableStore;

    /* JADX INFO: renamed from: com.bugsnag.android.UserStore$loadPersistedUser$1, reason: invalid class name */
    /* JADX INFO: compiled from: UserStore.kt */
    @kotlin.Metadata(k = 3, mv = {1, BlockStateEvent.TYPE_CHANNEL_BLOCKED, 1}, xi = 48)
    /* synthetic */ class AnonymousClass1 extends C2926j implements Function1<JsonReader, User> {
        AnonymousClass1(User.Companion companion) {
            super(1, companion, User.Companion.class, "fromReader", "fromReader(Landroid/util/JsonReader;)Lcom/bugsnag/android/User;", 0);
        }

        @Override // kotlin.jvm.functions.Function1
        public final User invoke(JsonReader jsonReader) {
            return ((User.Companion) this.receiver).fromReader(jsonReader);
        }
    }

    public UserStore(boolean z10, Provider<File> provider, Provider<DeviceIdStore.DeviceIds> provider2, File file, Provider<SharedPrefMigrator> provider3, Logger logger) {
        this.persist = z10;
        this.persistentDir = provider;
        this.deviceIdStore = provider2;
        this.sharedPrefMigrator = provider3;
        this.logger = logger;
        this.previousUser = new AtomicReference<>(null);
        this.synchronizedStreamableStore = new SynchronizedStreamableStore<>(file);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: load$lambda-0, reason: not valid java name */
    public static final void m25load$lambda0(UserStore userStore, StateEvent stateEvent) {
        if (stateEvent instanceof StateEvent.UpdateUser) {
            userStore.save(((StateEvent.UpdateUser) stateEvent).user);
        }
    }

    private final User loadPersistedUser() {
        if (this.sharedPrefMigrator.get().hasPrefs()) {
            SharedPrefMigrator sharedPrefMigrator = this.sharedPrefMigrator.get();
            DeviceIdStore.DeviceIds deviceIds = this.deviceIdStore.get();
            User userLoadUser = sharedPrefMigrator.loadUser(deviceIds != null ? deviceIds.getDeviceId() : null);
            save(userLoadUser);
            return userLoadUser;
        }
        if (!this.synchronizedStreamableStore.getFile().canRead() || this.synchronizedStreamableStore.getFile().length() <= 0 || !this.persist) {
            return null;
        }
        try {
            return (User) this.synchronizedStreamableStore.load(new AnonymousClass1(User.INSTANCE));
        } catch (Exception e10) {
            this.logger.w("Failed to load user info", e10);
            return null;
        }
    }

    private final boolean validUser(User user) {
        return (user.getId() == null && user.getName() == null && user.getEmail() == null) ? false : true;
    }

    public final UserState load(User initialUser) {
        UserState userState;
        if (!validUser(initialUser)) {
            initialUser = this.persist ? loadPersistedUser() : null;
        }
        if (initialUser == null || !validUser(initialUser)) {
            DeviceIdStore.DeviceIds deviceIds = this.deviceIdStore.get();
            userState = new UserState(new User(deviceIds == null ? null : deviceIds.getDeviceId(), null, null));
        } else {
            userState = new UserState(initialUser);
        }
        userState.addObserver(new StateObserver() { // from class: com.bugsnag.android.u
            @Override // com.bugsnag.android.internal.StateObserver
            public final void onStateChange(StateEvent stateEvent) {
                UserStore.m25load$lambda0(this.f23242a, stateEvent);
            }
        });
        return userState;
    }

    public final void save(User user) {
        if (!this.persist || kotlin.jvm.internal.l.c(user, this.previousUser.getAndSet(user))) {
            return;
        }
        try {
            this.synchronizedStreamableStore.persist(user);
        } catch (Exception e10) {
            this.logger.w("Failed to persist user info", e10);
        }
    }

    public /* synthetic */ UserStore(boolean z10, Provider provider, Provider provider2, File file, Provider provider3, Logger logger, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(z10, provider, provider2, (i10 & 8) != 0 ? new File((File) provider.get(), "user-info") : file, provider3, logger);
    }
}
