package com.bugsnag.android;

import app.notifee.core.event.BlockStateEvent;
import com.bugsnag.android.internal.ImmutableConfig;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Set;
import p277rc.C3181o;

/* JADX INFO: compiled from: PluginClient.kt */
/* JADX INFO: loaded from: classes.dex */
@kotlin.Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\f\b\u0000\u0018\u0000 +2\u00020\u0001:\u0001+B%\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ!\u0010\u000f\u001a\u0004\u0018\u00010\u00032\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u001f\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0011\u001a\u00020\u00032\u0006\u0010\u0013\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0017\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0017\u0010\u0018J\u0015\u0010\u0019\u001a\u00020\u00142\u0006\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b\u0019\u0010\u001aJ\u001d\u0010\u001c\u001a\u00020\u00142\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u001b\u001a\u00020\r¢\u0006\u0004\b\u001c\u0010\u001dJ\u001d\u0010\u001f\u001a\u00020\u00142\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u001e\u001a\u00020\r¢\u0006\u0004\b\u001f\u0010\u001dJ\u001b\u0010!\u001a\u0004\u0018\u00010\u00032\n\u0010\f\u001a\u0006\u0012\u0002\b\u00030 ¢\u0006\u0004\b!\u0010\"R\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010#R\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010$R\u001a\u0010%\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u0010&R\u0016\u0010'\u001a\u0004\u0018\u00010\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u0010(R\u0016\u0010)\u001a\u0004\u0018\u00010\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b)\u0010(R\u0016\u0010*\u001a\u0004\u0018\u00010\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b*\u0010(¨\u0006,"}, d2 = {"Lcom/bugsnag/android/PluginClient;", "", "", "Lcom/bugsnag/android/Plugin;", "userPlugins", "Lcom/bugsnag/android/internal/ImmutableConfig;", "immutableConfig", "Lcom/bugsnag/android/Logger;", "logger", "<init>", "(Ljava/util/Set;Lcom/bugsnag/android/internal/ImmutableConfig;Lcom/bugsnag/android/Logger;)V", "", "clz", "", "isWarningEnabled", "instantiatePlugin", "(Ljava/lang/String;Z)Lcom/bugsnag/android/Plugin;", "plugin", "Lcom/bugsnag/android/Client;", "client", "Lqc/E;", "loadPluginInternal", "(Lcom/bugsnag/android/Plugin;Lcom/bugsnag/android/Client;)V", "getNdkPlugin", "()Lcom/bugsnag/android/Plugin;", "loadPlugins", "(Lcom/bugsnag/android/Client;)V", "autoNotify", "setAutoNotify", "(Lcom/bugsnag/android/Client;Z)V", "autoDetectAnrs", "setAutoDetectAnrs", "Ljava/lang/Class;", "findPlugin", "(Ljava/lang/Class;)Lcom/bugsnag/android/Plugin;", "Lcom/bugsnag/android/internal/ImmutableConfig;", "Lcom/bugsnag/android/Logger;", "plugins", "Ljava/util/Set;", "ndkPlugin", "Lcom/bugsnag/android/Plugin;", "anrPlugin", "rnPlugin", "Companion", "bugsnag-android-core_release"}, k = 1, mv = {1, BlockStateEvent.TYPE_CHANNEL_BLOCKED, 1}, xi = 48)
public final class PluginClient {
    private static final String ANR_PLUGIN = "com.bugsnag.android.AnrPlugin";
    private static final String NDK_PLUGIN = "com.bugsnag.android.NdkPlugin";
    private static final String RN_PLUGIN = "com.bugsnag.android.BugsnagReactNativePlugin";
    private final Plugin anrPlugin;
    private final ImmutableConfig immutableConfig;
    private final Logger logger;
    private final Plugin ndkPlugin;
    private final Set<Plugin> plugins;
    private final Plugin rnPlugin;

    public PluginClient(Set<? extends Plugin> set, ImmutableConfig immutableConfig, Logger logger) {
        this.immutableConfig = immutableConfig;
        this.logger = logger;
        Plugin pluginInstantiatePlugin = instantiatePlugin(NDK_PLUGIN, immutableConfig.getEnabledErrorTypes().getNdkCrashes());
        this.ndkPlugin = pluginInstantiatePlugin;
        Plugin pluginInstantiatePlugin2 = instantiatePlugin(ANR_PLUGIN, immutableConfig.getEnabledErrorTypes().getAnrs());
        this.anrPlugin = pluginInstantiatePlugin2;
        Plugin pluginInstantiatePlugin3 = instantiatePlugin(RN_PLUGIN, immutableConfig.getEnabledErrorTypes().getUnhandledRejections());
        this.rnPlugin = pluginInstantiatePlugin3;
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        linkedHashSet.addAll(set);
        if (pluginInstantiatePlugin != null) {
            linkedHashSet.add(pluginInstantiatePlugin);
        }
        if (pluginInstantiatePlugin2 != null) {
            linkedHashSet.add(pluginInstantiatePlugin2);
        }
        if (pluginInstantiatePlugin3 != null) {
            linkedHashSet.add(pluginInstantiatePlugin3);
        }
        this.plugins = C3181o.T0(linkedHashSet);
    }

    private final Plugin instantiatePlugin(String clz, boolean isWarningEnabled) {
        try {
            Object objNewInstance = Class.forName(clz).getDeclaredConstructor(new Class[0]).newInstance(new Object[0]);
            if (objNewInstance != null) {
                return (Plugin) objNewInstance;
            }
            throw new NullPointerException("null cannot be cast to non-null type com.bugsnag.android.Plugin");
        } catch (ClassNotFoundException unused) {
            if (!isWarningEnabled) {
                return null;
            }
            this.logger.d("Plugin '" + clz + "' is not on the classpath - functionality will not be enabled.");
            return null;
        } catch (Throwable th) {
            this.logger.e("Failed to load plugin '" + clz + '\'', th);
            return null;
        }
    }

    private final void loadPluginInternal(Plugin plugin, Client client) {
        String name = plugin.getClass().getName();
        ErrorTypes enabledErrorTypes = this.immutableConfig.getEnabledErrorTypes();
        if (kotlin.jvm.internal.l.c(name, NDK_PLUGIN)) {
            if (enabledErrorTypes.getNdkCrashes()) {
                plugin.load(client);
            }
        } else if (!kotlin.jvm.internal.l.c(name, ANR_PLUGIN)) {
            plugin.load(client);
        } else if (enabledErrorTypes.getAnrs()) {
            plugin.load(client);
        }
    }

    public final Plugin findPlugin(Class<?> clz) {
        Object next;
        Iterator<T> it = this.plugins.iterator();
        while (it.hasNext()) {
            next = it.next();
            if (kotlin.jvm.internal.l.c(((Plugin) next).getClass(), clz)) {
                return (Plugin) next;
            }
        }
        next = null;
        return (Plugin) next;
    }

    public final Plugin getNdkPlugin() {
        return this.ndkPlugin;
    }

    public final void loadPlugins(Client client) {
        for (Plugin plugin : this.plugins) {
            try {
                loadPluginInternal(plugin, client);
            } catch (Throwable th) {
                this.logger.e("Failed to load plugin " + plugin + ", continuing with initialisation.", th);
            }
        }
    }

    public final void setAutoDetectAnrs(Client client, boolean autoDetectAnrs) {
        if (autoDetectAnrs) {
            Plugin plugin = this.anrPlugin;
            if (plugin == null) {
                return;
            }
            plugin.load(client);
            return;
        }
        Plugin plugin2 = this.anrPlugin;
        if (plugin2 == null) {
            return;
        }
        plugin2.unload();
    }

    public final void setAutoNotify(Client client, boolean autoNotify) {
        setAutoDetectAnrs(client, autoNotify);
        if (autoNotify) {
            Plugin plugin = this.ndkPlugin;
            if (plugin == null) {
                return;
            }
            plugin.load(client);
            return;
        }
        Plugin plugin2 = this.ndkPlugin;
        if (plugin2 == null) {
            return;
        }
        plugin2.unload();
    }
}
