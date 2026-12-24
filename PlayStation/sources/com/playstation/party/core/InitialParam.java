package com.playstation.party.core;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.l;

/* JADX INFO: compiled from: InitialParam.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u0000 \u00152\u00020\u0001:\u0003\u0013\u0014\u0015B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001a\u0010\n\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\u0007\"\u0004\b\f\u0010\tR\u001c\u0010\r\u001a\u0004\u0018\u00010\u000eX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012¨\u0006\u0016"}, d2 = {"Lcom/playstation/party/core/InitialParam;", "", "<init>", "()V", "npEnv", "", "getNpEnv", "()Ljava/lang/String;", "setNpEnv", "(Ljava/lang/String;)V", "accountId", "getAccountId", "setAccountId", "debugSettings", "Lcom/playstation/party/core/InitialParam$DebugSettings;", "getDebugSettings", "()Lcom/playstation/party/core/InitialParam$DebugSettings;", "setDebugSettings", "(Lcom/playstation/party/core/InitialParam$DebugSettings;)V", "AccessToken", "DebugSettings", "Companion", "sie_ps-mobile-rn-party-core_productionRelease"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class InitialParam {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static InitialParam instance;
    private DebugSettings debugSettings;
    private String npEnv = "";
    private String accountId = "";

    /* JADX INFO: compiled from: InitialParam.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001a\u0010\n\u001a\u00020\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"Lcom/playstation/party/core/InitialParam$AccessToken;", "", "<init>", "()V", "token", "", "getToken", "()Ljava/lang/String;", "setToken", "(Ljava/lang/String;)V", "expiryDate", "", "getExpiryDate", "()J", "setExpiryDate", "(J)V", "sie_ps-mobile-rn-party-core_productionRelease"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class AccessToken {
        private long expiryDate;
        private String token = "";

        public final long getExpiryDate() {
            return this.expiryDate;
        }

        public final String getToken() {
            return this.token;
        }

        public final void setExpiryDate(long j10) {
            this.expiryDate = j10;
        }

        public final void setToken(String str) {
            l.g(str, "<set-?>");
            this.token = str;
        }
    }

    /* JADX INFO: compiled from: InitialParam.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\t\u0010\nR\u0018\u0010\u000b\u001a\u0004\u0018\u00010\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"Lcom/playstation/party/core/InitialParam$Companion;", "", "<init>", "()V", "Lcom/playstation/party/core/InitialParam;", "initialParam", "Lqc/E;", "setInstance", "(Lcom/playstation/party/core/InitialParam;)V", "getInstance", "()Lcom/playstation/party/core/InitialParam;", "instance", "Lcom/playstation/party/core/InitialParam;", "sie_ps-mobile-rn-party-core_productionRelease"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final InitialParam getInstance() {
            return InitialParam.instance;
        }

        public final void setInstance(InitialParam initialParam) {
            l.g(initialParam, "initialParam");
            InitialParam.instance = initialParam;
        }

        private Companion() {
        }
    }

    /* JADX INFO: compiled from: InitialParam.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Lcom/playstation/party/core/InitialParam$DebugSettings;", "", "<init>", "()V", "fakePushDropRate", "", "getFakePushDropRate", "()I", "setFakePushDropRate", "(I)V", "sie_ps-mobile-rn-party-core_productionRelease"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class DebugSettings {
        private int fakePushDropRate;

        public final int getFakePushDropRate() {
            return this.fakePushDropRate;
        }

        public final void setFakePushDropRate(int i10) {
            this.fakePushDropRate = i10;
        }
    }

    public final String getAccountId() {
        return this.accountId;
    }

    public final DebugSettings getDebugSettings() {
        return this.debugSettings;
    }

    public final String getNpEnv() {
        return this.npEnv;
    }

    public final void setAccountId(String str) {
        l.g(str, "<set-?>");
        this.accountId = str;
    }

    public final void setDebugSettings(DebugSettings debugSettings) {
        this.debugSettings = debugSettings;
    }

    public final void setNpEnv(String str) {
        l.g(str, "<set-?>");
        this.npEnv = str;
    }
}
