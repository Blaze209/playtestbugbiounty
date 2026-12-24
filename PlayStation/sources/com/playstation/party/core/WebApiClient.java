package com.playstation.party.core;

import Fc.o;
import Zd.j;
import com.playstation.pushcluster.WebApiConfig;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import kotlin.Metadata;
import kotlin.jvm.internal.l;
import p017ae.AbstractC1322n0;
import p017ae.C1311i;
import p017ae.C1326p0;
import p017ae.M;
import p215na.C3028c;
import p262qc.E;
import p262qc.p;
import p277rc.C3181o;
import p277rc.I;

/* JADX INFO: compiled from: WebApiClient.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001:\u0001.B\u0007¢\u0006\u0004\b\u0002\u0010\u0003JA\u0010\r\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\u00062\b\u0010\u000b\u001a\u0004\u0018\u00010\u0006H\u0002¢\u0006\u0004\b\r\u0010\u000eJ#\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\u00102\u0006\u0010\u000f\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0013\u001a\u00020\u00062\u0006\u0010\u000f\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J/\u0010\u0017\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\u00062\u0006\u0010\u0016\u001a\u00020\u0015H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J/\u0010\u001c\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0019\u001a\u00020\u00152\u0006\u0010\u001a\u001a\u00020\u00062\u0006\u0010\u001b\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ0\u0010\u001e\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0019\u001a\u00020\u00152\u0006\u0010\u001a\u001a\u00020\u00062\u0006\u0010\u001b\u001a\u00020\u0006H\u0082 ¢\u0006\u0004\b\u001e\u0010\u001dJ\r\u0010\u001f\u001a\u00020\f¢\u0006\u0004\b\u001f\u0010\u0003J?\u0010 \u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\u00062\b\u0010\u000b\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b \u0010\u000eJ\r\u0010!\u001a\u00020\f¢\u0006\u0004\b!\u0010\u0003R\u0014\u0010\"\u001a\u00020\u00158\u0002X\u0082D¢\u0006\u0006\n\u0004\b\"\u0010#R\u0018\u0010%\u001a\u0004\u0018\u00010$8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b%\u0010&R\u0014\u0010(\u001a\u00020'8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b(\u0010)R\u0014\u0010-\u001a\u00020*8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b+\u0010,¨\u0006/"}, d2 = {"Lcom/playstation/party/core/WebApiClient;", "Lae/M;", "<init>", "()V", "", "requestId", "", "apiGroup", "path", "method", "requestHeader", "requestBody", "Lqc/E;", "sendRequestInternal", "(JLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "json", "", "convertJsonToMap", "(Ljava/lang/String;)Ljava/util/Map;", "convertToErrorMessage", "(Ljava/lang/String;)Ljava/lang/String;", "", "statusCode", "decideSeverity", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;I)Ljava/lang/String;", "httpStatus", "headerFieldsJson", "responseBody", "callNativeOnReceiveResponse", "(JILjava/lang/String;Ljava/lang/String;)V", "nativeOnReceiveResponse", "terminate", "sendRequest", "abortRequest", "connectError", "I", "Lcb/d;", "requester", "Lcb/d;", "Lae/n0;", "dispatcher", "Lae/n0;", "Lwc/g;", "getCoroutineContext", "()Lwc/g;", "coroutineContext", "ErrorResponse", "sie_ps-mobile-rn-party-core_productionRelease"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class WebApiClient implements M {
    private final int connectError = -1;
    private final AbstractC1322n0 dispatcher;
    private p047cb.d requester;

    /* JADX INFO: compiled from: WebApiClient.kt */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001:\u0001\u0012B\u0011\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000b\u0010\t\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0015\u0010\n\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\u0005¨\u0006\u0013"}, d2 = {"Lcom/playstation/party/core/WebApiClient$ErrorResponse;", "", "error", "Lcom/playstation/party/core/WebApiClient$ErrorResponse$Error;", "<init>", "(Lcom/playstation/party/core/WebApiClient$ErrorResponse$Error;)V", "getError", "()Lcom/playstation/party/core/WebApiClient$ErrorResponse$Error;", "setError", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "", "Error", "sie_ps-mobile-rn-party-core_productionRelease"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class ErrorResponse {
        private Error error;

        /* JADX INFO: compiled from: WebApiClient.kt */
        @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000b\u0010\n\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u000b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J!\u0010\f\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0013"}, d2 = {"Lcom/playstation/party/core/WebApiClient$ErrorResponse$Error;", "", "code", "", "message", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getCode", "()Ljava/lang/String;", "getMessage", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "sie_ps-mobile-rn-party-core_productionRelease"}, k = 1, mv = {2, 0, 0}, xi = 48)
        public static final /* data */ class Error {
            private final String code;
            private final String message;

            public Error(String str, String str2) {
                this.code = str;
                this.message = str2;
            }

            public static /* synthetic */ Error copy$default(Error error, String str, String str2, int i10, Object obj) {
                if ((i10 & 1) != 0) {
                    str = error.code;
                }
                if ((i10 & 2) != 0) {
                    str2 = error.message;
                }
                return error.copy(str, str2);
            }

            /* JADX INFO: renamed from: component1, reason: from getter */
            public final String getCode() {
                return this.code;
            }

            /* JADX INFO: renamed from: component2, reason: from getter */
            public final String getMessage() {
                return this.message;
            }

            public final Error copy(String code, String message) {
                return new Error(code, message);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof Error)) {
                    return false;
                }
                Error error = (Error) other;
                return l.c(this.code, error.code) && l.c(this.message, error.message);
            }

            public final String getCode() {
                return this.code;
            }

            public final String getMessage() {
                return this.message;
            }

            public int hashCode() {
                String str = this.code;
                int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
                String str2 = this.message;
                return iHashCode + (str2 != null ? str2.hashCode() : 0);
            }

            public String toString() {
                return "Error(code=" + this.code + ", message=" + this.message + ")";
            }
        }

        public ErrorResponse(Error error) {
            this.error = error;
        }

        public static /* synthetic */ ErrorResponse copy$default(ErrorResponse errorResponse, Error error, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                error = errorResponse.error;
            }
            return errorResponse.copy(error);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final Error getError() {
            return this.error;
        }

        public final ErrorResponse copy(Error error) {
            return new ErrorResponse(error);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof ErrorResponse) && l.c(this.error, ((ErrorResponse) other).error);
        }

        public final Error getError() {
            return this.error;
        }

        public int hashCode() {
            Error error = this.error;
            if (error == null) {
                return 0;
            }
            return error.hashCode();
        }

        public final void setError(Error error) {
            this.error = error;
        }

        public String toString() {
            return "ErrorResponse(error=" + this.error + ")";
        }
    }

    /* JADX INFO: renamed from: com.playstation.party.core.WebApiClient$sendRequest$1, reason: invalid class name */
    /* JADX INFO: compiled from: WebApiClient.kt */
    @kotlin.coroutines.jvm.internal.f(c = "com.playstation.party.core.WebApiClient$sendRequest$1", f = "WebApiClient.kt", l = {}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lae/M;", "Lqc/E;", "<anonymous>", "(Lae/M;)V"}, k = 3, mv = {2, 0, 0})
    static final class AnonymousClass1 extends kotlin.coroutines.jvm.internal.l implements o<M, p352wc.d<? super E>, Object> {
        final /* synthetic */ String $apiGroup;
        final /* synthetic */ String $method;
        final /* synthetic */ String $path;
        final /* synthetic */ String $requestBody;
        final /* synthetic */ String $requestHeader;
        final /* synthetic */ long $requestId;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(long j10, String str, String str2, String str3, String str4, String str5, p352wc.d<? super AnonymousClass1> dVar) {
            super(2, dVar);
            this.$requestId = j10;
            this.$apiGroup = str;
            this.$path = str2;
            this.$method = str3;
            this.$requestHeader = str4;
            this.$requestBody = str5;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final p352wc.d<E> create(Object obj, p352wc.d<?> dVar) {
            return WebApiClient.this.new AnonymousClass1(this.$requestId, this.$apiGroup, this.$path, this.$method, this.$requestHeader, this.$requestBody, dVar);
        }

        @Override // Fc.o
        public final Object invoke(M m10, p352wc.d<? super E> dVar) {
            return ((AnonymousClass1) create(m10, dVar)).invokeSuspend(E.f45250a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            p367xc.b.e();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            p.b(obj);
            WebApiClient.this.sendRequestInternal(this.$requestId, this.$apiGroup, this.$path, this.$method, this.$requestHeader, this.$requestBody);
            return E.f45250a;
        }
    }

    public WebApiClient() throws d {
        ExecutorService executorServiceNewSingleThreadExecutor = Executors.newSingleThreadExecutor();
        l.f(executorServiceNewSingleThreadExecutor, "newSingleThreadExecutor(...)");
        this.dispatcher = C1326p0.c(executorServiceNewSingleThreadExecutor);
        p031bb.d dVarA = WebApiConfig.f29633a.a();
        if (dVarA == null) {
            throw new d(c.INVALID_SEQUENCE);
        }
        this.requester = new p047cb.d(dVarA);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void callNativeOnReceiveResponse(long requestId, int httpStatus, String headerFieldsJson, String responseBody) {
        nativeOnReceiveResponse(requestId, httpStatus, headerFieldsJson, responseBody);
    }

    private final Map<String, String> convertJsonToMap(String json) {
        Object objK = new com.google.gson.f().k(json, new com.google.gson.reflect.a<Map<String, ? extends String>>() { // from class: com.playstation.party.core.WebApiClient$convertJsonToMap$type$1
        }.getType());
        l.f(objK, "fromJson(...)");
        return (Map) objK;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String convertToErrorMessage(String json) {
        String str = "Failed to parse " + json;
        try {
            ErrorResponse errorResponse = (ErrorResponse) new com.google.gson.f().j(json, ErrorResponse.class);
            if (errorResponse == null) {
                return str;
            }
            ErrorResponse.Error error = errorResponse.getError();
            String code = error != null ? error.getCode() : null;
            ErrorResponse.Error error2 = errorResponse.getError();
            return "code:" + code + ", message:" + (error2 != null ? error2.getMessage() : null);
        } catch (Exception e10) {
            C3028c.f40820a.j(e10);
            return str;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x006f, code lost:
    
        if (r13.equals("DELETE") == false) goto L52;
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x00a6, code lost:
    
        if (new Zd.j("/v1/events").b((java.lang.CharSequence) r0.invoke(r12)) != false) goto L10;
     */
    /* JADX WARN: Code restructure failed: missing block: B:54:?, code lost:
    
        return app.notifee.core.event.LogEvent.LEVEL_INFO;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.String decideSeverity(java.lang.String r11, java.lang.String r12, java.lang.String r13, int r14) {
        /*
            Method dump skipped, instruction units count: 209
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.playstation.party.core.WebApiClient.decideSeverity(java.lang.String, java.lang.String, java.lang.String, int):java.lang.String");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String decideSeverity$lambda$4(String inputPath) {
        l.g(inputPath, "inputPath");
        return new j("\\?.*").c(inputPath, "");
    }

    private final native void nativeOnReceiveResponse(long requestId, int httpStatus, String headerFieldsJson, String responseBody);

    /* JADX INFO: Access modifiers changed from: private */
    public final void sendRequestInternal(final long requestId, final String apiGroup, final String path, final String method, String requestHeader, String requestBody) {
        final String str = apiGroup + ":" + path;
        try {
            C3028c c3028c = C3028c.f40820a;
            c3028c.a(requestId + ", " + apiGroup + ", " + method + ", " + path + ", " + requestHeader + ", " + requestBody);
            p047cb.c cVar = new p047cb.c(apiGroup, cb.c.a.ACCESS_TOKEN, cb.c.b.valueOf(method), path, I.h());
            cVar.n(convertJsonToMap(requestHeader));
            if (requestBody != null && requestBody.length() > 0) {
                cVar.l(requestBody);
            }
            p047cb.d dVar = this.requester;
            if (dVar != null) {
                dVar.b(cVar, new cb.d.a() { // from class: com.playstation.party.core.WebApiClient.sendRequestInternal.2
                    @Override // cb.d.a
                    public void onFailure(p047cb.c p10, Exception p11) {
                        String message;
                        C3028c.f40820a.a("NpRequest: " + p10 + ", Exception: " + p11);
                        WebApiClient webApiClient = WebApiClient.this;
                        webApiClient.callNativeOnReceiveResponse(requestId, webApiClient.connectError, "{}", "");
                        a aVar = a.f29358a;
                        String str2 = str;
                        String str3 = method;
                        int i10 = WebApiClient.this.connectError;
                        if (p11 == null || (message = p11.getMessage()) == null) {
                            message = "";
                        }
                        String str4 = message;
                        WebApiClient webApiClient2 = WebApiClient.this;
                        aVar.b(str2, str3, i10, null, str4, webApiClient2.decideSeverity(apiGroup, path, method, webApiClient2.connectError));
                    }

                    @Override // cb.d.a
                    public void onResponse(p047cb.c p10, p047cb.e p11) {
                        String strB;
                        if (p11 != null) {
                            WebApiClient webApiClient = WebApiClient.this;
                            long j10 = requestId;
                            String str2 = str;
                            String str3 = method;
                            String str4 = apiGroup;
                            String str5 = path;
                            C3028c.f40820a.a("statusCode: " + p11.f() + ", body: " + p11.a() + ", isSuccessful: " + p11.g() + ", header: " + p11.c());
                            LinkedHashMap linkedHashMap = new LinkedHashMap();
                            Map<String, List<String>> mapC = p11.c();
                            l.f(mapC, "getHeaderFields(...)");
                            for (Map.Entry<String, List<String>> entry : mapC.entrySet()) {
                                String key = entry.getKey();
                                List<String> value = entry.getValue();
                                if (key != null) {
                                    l.d(value);
                                    linkedHashMap.put(key, C3181o.p0(value, ",", null, null, 0, null, null, 62, null));
                                }
                            }
                            String strS = new com.google.gson.f().s(linkedHashMap);
                            if (p11.g()) {
                                strB = p11.a();
                            } else {
                                strB = p11.b();
                                if (strB == null) {
                                    strB = "";
                                }
                            }
                            String str6 = strB;
                            int iF = p11.f();
                            l.d(strS);
                            l.d(str6);
                            webApiClient.callNativeOnReceiveResponse(j10, iF, strS, str6);
                            if (p11.g()) {
                                return;
                            }
                            a.f29358a.b(str2, str3, p11.f(), null, webApiClient.convertToErrorMessage(str6), webApiClient.decideSeverity(str4, str5, str3, p11.f()));
                        }
                    }
                });
                return;
            }
            c3028c.c("npRequester was already terminated");
            callNativeOnReceiveResponse(requestId, this.connectError, "{}", "");
            a aVar = a.f29358a;
            int i10 = this.connectError;
            aVar.b(str, method, i10, null, "npRequester was already terminated", decideSeverity(apiGroup, path, method, i10));
        } catch (Exception e10) {
            new Thread(new Runnable() { // from class: com.playstation.party.core.h
                @Override // java.lang.Runnable
                public final void run() {
                    WebApiClient.sendRequestInternal$lambda$3(e10, this, requestId, str, method, apiGroup, path);
                }
            }).start();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void sendRequestInternal$lambda$3(Exception exc, WebApiClient webApiClient, long j10, String str, String str2, String str3, String str4) {
        C3028c.f40820a.d(exc);
        webApiClient.callNativeOnReceiveResponse(j10, webApiClient.connectError, "{}", "");
        a aVar = a.f29358a;
        int i10 = webApiClient.connectError;
        String message = exc.getMessage();
        if (message == null) {
            message = "";
        }
        aVar.b(str, str2, i10, null, message, webApiClient.decideSeverity(str3, str4, str2, webApiClient.connectError));
    }

    @Override // p017ae.M
    public p352wc.g getCoroutineContext() {
        return this.dispatcher;
    }

    public final void sendRequest(long requestId, String apiGroup, String path, String method, String requestHeader, String requestBody) {
        l.g(apiGroup, "apiGroup");
        l.g(path, "path");
        l.g(method, "method");
        l.g(requestHeader, "requestHeader");
        C1311i.d(this, null, null, new AnonymousClass1(requestId, apiGroup, path, method, requestHeader, requestBody, null), 3, null);
    }

    public final void terminate() {
        p047cb.d dVar = this.requester;
        if (dVar != null) {
            dVar.a();
        }
        this.requester = null;
    }

    public final void abortRequest() {
    }
}
