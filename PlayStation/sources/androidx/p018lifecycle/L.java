package androidx.p018lifecycle;

import U0.a;
import android.annotation.SuppressLint;
import android.app.Application;
import android.os.Bundle;
import app.notifee.core.event.NotificationEvent;
import java.lang.reflect.Constructor;
import kotlin.Metadata;
import kotlin.jvm.internal.l;
import p342w2.d;
import p342w2.f;

/* JADX INFO: compiled from: SavedStateViewModelFactory.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u00012\u00020\u0002B%\b\u0017\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\t\u0010\nJ/\u0010\u0011\u001a\u00028\u0000\"\b\b\u0000\u0010\f*\u00020\u000b2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00028\u00000\r2\u0006\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J-\u0010\u0015\u001a\u00028\u0000\"\b\b\u0000\u0010\f*\u00020\u000b2\u0006\u0010\u0014\u001a\u00020\u00132\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00028\u00000\r¢\u0006\u0004\b\u0015\u0010\u0016J'\u0010\u0017\u001a\u00028\u0000\"\b\b\u0000\u0010\f*\u00020\u000b2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00028\u00000\rH\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u0019\u001a\u00020\u000bH\u0017¢\u0006\u0004\b\u001b\u0010\u001cR\u0018\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\u0014\u0010 \u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u001fR\u0018\u0010\b\u001a\u0004\u0018\u00010\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001b\u0010!R\u0018\u0010$\u001a\u0004\u0018\u00010\"8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0015\u0010#R\u0018\u0010(\u001a\u0004\u0018\u00010%8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b&\u0010'¨\u0006)"}, d2 = {"Landroidx/lifecycle/L;", "Landroidx/lifecycle/Q$e;", "Landroidx/lifecycle/Q$c;", "Landroid/app/Application;", "application", "Lw2/f;", "owner", "Landroid/os/Bundle;", "defaultArgs", "<init>", "(Landroid/app/Application;Lw2/f;Landroid/os/Bundle;)V", "Landroidx/lifecycle/P;", "T", "Ljava/lang/Class;", "modelClass", "LU0/a;", "extras", "c", "(Ljava/lang/Class;LU0/a;)Landroidx/lifecycle/P;", "", "key", "e", "(Ljava/lang/String;Ljava/lang/Class;)Landroidx/lifecycle/P;", "a", "(Ljava/lang/Class;)Landroidx/lifecycle/P;", "viewModel", "Lqc/E;", "d", "(Landroidx/lifecycle/P;)V", "b", "Landroid/app/Application;", "Landroidx/lifecycle/Q$c;", "factory", "Landroid/os/Bundle;", "Landroidx/lifecycle/j;", "Landroidx/lifecycle/j;", "lifecycle", "Lw2/d;", "f", "Lw2/d;", "savedStateRegistry", "lifecycle-viewmodel-savedstate_release"}, k = 1, mv = {1, NotificationEvent.TYPE_FG_ALREADY_EXIST, 0}, xi = 48)
public final class L extends Q.e implements Q.c {

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private Application application;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final Q.c factory;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private Bundle defaultArgs;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private AbstractC1440j lifecycle;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private d savedStateRegistry;

    @SuppressLint({"LambdaLast"})
    public L(Application application, f owner, Bundle bundle) {
        l.g(owner, "owner");
        this.savedStateRegistry = owner.A();
        this.lifecycle = owner.p();
        this.defaultArgs = bundle;
        this.application = application;
        this.factory = application != null ? Q.a.INSTANCE.a(application) : new Q.a();
    }

    @Override // androidx.lifecycle.Q.c
    public <T extends P> T a(Class<T> modelClass) {
        l.g(modelClass, "modelClass");
        String canonicalName = modelClass.getCanonicalName();
        if (canonicalName != null) {
            return (T) e(canonicalName, modelClass);
        }
        throw new IllegalArgumentException("Local and anonymous classes can not be ViewModels");
    }

    @Override // androidx.lifecycle.Q.c
    public <T extends P> T c(Class<T> modelClass, a extras) {
        l.g(modelClass, "modelClass");
        l.g(extras, "extras");
        String str = (String) extras.a(Q.d.f17183d);
        if (str == null) {
            throw new IllegalStateException("VIEW_MODEL_KEY must always be provided by ViewModelProvider");
        }
        if (extras.a(I.f17148a) == null || extras.a(I.f17149b) == null) {
            if (this.lifecycle != null) {
                return (T) e(str, modelClass);
            }
            throw new IllegalStateException("SAVED_STATE_REGISTRY_OWNER_KEY andVIEW_MODEL_STORE_OWNER_KEY must be provided in the creation extras tosuccessfully create a ViewModel.");
        }
        Application application = (Application) extras.a(Q.a.f17177h);
        boolean zIsAssignableFrom = C1431a.class.isAssignableFrom(modelClass);
        Constructor constructorC = (!zIsAssignableFrom || application == null) ? M.c(modelClass, M.f17163b) : M.c(modelClass, M.f17162a);
        if (constructorC == null) {
            return (T) this.factory.c(modelClass, extras);
        }
        return (!zIsAssignableFrom || application == null) ? (T) M.d(modelClass, constructorC, I.a(extras)) : (T) M.d(modelClass, constructorC, application, I.a(extras));
    }

    @Override // androidx.lifecycle.Q.e
    public void d(P viewModel) {
        l.g(viewModel, "viewModel");
        if (this.lifecycle != null) {
            d dVar = this.savedStateRegistry;
            l.d(dVar);
            AbstractC1440j abstractC1440j = this.lifecycle;
            l.d(abstractC1440j);
            C1439i.a(viewModel, dVar, abstractC1440j);
        }
    }

    public final <T extends P> T e(String key, Class<T> modelClass) {
        T t10;
        Application application;
        l.g(key, "key");
        l.g(modelClass, "modelClass");
        AbstractC1440j abstractC1440j = this.lifecycle;
        if (abstractC1440j == null) {
            throw new UnsupportedOperationException("SavedStateViewModelFactory constructed with empty constructor supports only calls to create(modelClass: Class<T>, extras: CreationExtras).");
        }
        boolean zIsAssignableFrom = C1431a.class.isAssignableFrom(modelClass);
        Constructor constructorC = (!zIsAssignableFrom || this.application == null) ? M.c(modelClass, M.f17163b) : M.c(modelClass, M.f17162a);
        if (constructorC == null) {
            return this.application != null ? (T) this.factory.a(modelClass) : (T) Q.d.INSTANCE.a().a(modelClass);
        }
        d dVar = this.savedStateRegistry;
        l.d(dVar);
        H hB = C1439i.b(dVar, abstractC1440j, key, this.defaultArgs);
        if (!zIsAssignableFrom || (application = this.application) == null) {
            t10 = (T) M.d(modelClass, constructorC, hB.getHandle());
        } else {
            l.d(application);
            t10 = (T) M.d(modelClass, constructorC, application, hB.getHandle());
        }
        t10.a("androidx.lifecycle.savedstate.vm.tag", hB);
        return t10;
    }
}
