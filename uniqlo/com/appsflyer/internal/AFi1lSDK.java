package com.appsflyer.internal;

import android.content.Context;
import androidx.annotation.NonNull;
import com.android.installreferrer.api.InstallReferrerClient;
import com.android.installreferrer.api.InstallReferrerStateListener;
import com.android.installreferrer.api.ReferrerDetails;
import com.appsflyer.AFLogger;
import com.appsflyer.internal.AFi1bSDK;
import com.appsflyer.internal.AFi1lSDK;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ExecutorService;

/* loaded from: classes.dex */
public class AFi1lSDK extends AFi1oSDK {

    @NonNull
    private final ExecutorService registerClient;
    public final Map<String, Object> values;

    /* renamed from: com.appsflyer.internal.AFi1lSDK$5, reason: invalid class name */
    /* loaded from: classes.dex */
    public class AnonymousClass5 implements InstallReferrerStateListener {
        final /* synthetic */ Context val$context;
        final /* synthetic */ InstallReferrerClient val$referrerClient;

        public AnonymousClass5(InstallReferrerClient installReferrerClient, Context context) {
            this.val$referrerClient = installReferrerClient;
            this.val$context = context;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$onInstallReferrerSetupFinished$0(InstallReferrerClient installReferrerClient, Context context, int i10) {
            AFi1lSDK.this.AFInAppEventParameterName(installReferrerClient, context, i10);
        }

        @Override // com.android.installreferrer.api.InstallReferrerStateListener
        public final void onInstallReferrerServiceDisconnected() {
            AFLogger.INSTANCE.d(AFg1bSDK.REFERRER, "Install Referrer service disconnected");
        }

        @Override // com.android.installreferrer.api.InstallReferrerStateListener
        public final void onInstallReferrerSetupFinished(final int i10) {
            ExecutorService executorService = AFi1lSDK.this.registerClient;
            final InstallReferrerClient installReferrerClient = this.val$referrerClient;
            final Context context = this.val$context;
            executorService.execute(new Runnable() { // from class: com.appsflyer.internal.p
                @Override // java.lang.Runnable
                public final void run() {
                    AFi1lSDK.AnonymousClass5.this.lambda$onInstallReferrerSetupFinished$0(installReferrerClient, context, i10);
                }
            });
        }
    }

    public AFi1lSDK(@NonNull Runnable runnable, @NonNull ExecutorService executorService, @NonNull AFd1sSDK aFd1sSDK) {
        super("store", "google", aFd1sSDK, runnable);
        this.values = new HashMap();
        this.registerClient = executorService;
    }

    public final void AFInAppEventParameterName(InstallReferrerClient installReferrerClient, Context context, int i10) {
        this.values.put("code", String.valueOf(i10));
        this.valueOf.put("api_ver", Long.valueOf(AFb1vSDK.AFKeystoreWrapper(context, "com.android.vending")));
        this.valueOf.put("api_ver_name", AFb1vSDK.values(context, "com.android.vending"));
        if (i10 != -1) {
            if (i10 != 0) {
                if (i10 != 1) {
                    if (i10 != 2) {
                        if (i10 != 3) {
                            AFLogger.INSTANCE.w(AFg1bSDK.REFERRER, "responseCode not found.");
                        } else {
                            AFLogger.INSTANCE.w(AFg1bSDK.REFERRER, "InstallReferrer DEVELOPER_ERROR");
                            this.valueOf.put("response", "DEVELOPER_ERROR");
                        }
                    } else {
                        AFLogger.INSTANCE.w(AFg1bSDK.REFERRER, "InstallReferrer FEATURE_NOT_SUPPORTED");
                        this.valueOf.put("response", "FEATURE_NOT_SUPPORTED");
                    }
                } else {
                    this.valueOf.put("response", "SERVICE_UNAVAILABLE");
                    AFLogger.INSTANCE.w(AFg1bSDK.REFERRER, "InstallReferrer not supported");
                }
            } else {
                this.valueOf.put("response", "OK");
                try {
                    AFLogger aFLogger = AFLogger.INSTANCE;
                    AFg1bSDK aFg1bSDK = AFg1bSDK.REFERRER;
                    aFLogger.d(aFg1bSDK, "InstallReferrer connected");
                    if (installReferrerClient.isReady()) {
                        ReferrerDetails installReferrer = installReferrerClient.getInstallReferrer();
                        String installReferrer2 = installReferrer.getInstallReferrer();
                        if (installReferrer2 != null) {
                            this.values.put("val", installReferrer2);
                            this.valueOf.put("referrer", installReferrer2);
                        }
                        long referrerClickTimestampSeconds = installReferrer.getReferrerClickTimestampSeconds();
                        this.values.put("clk", Long.toString(referrerClickTimestampSeconds));
                        this.valueOf.put("click_ts", Long.valueOf(referrerClickTimestampSeconds));
                        long installBeginTimestampSeconds = installReferrer.getInstallBeginTimestampSeconds();
                        this.values.put("install", Long.toString(installBeginTimestampSeconds));
                        this.valueOf.put("install_begin_ts", Long.valueOf(installBeginTimestampSeconds));
                        HashMap hashMap = new HashMap();
                        try {
                            boolean googlePlayInstantParam = installReferrer.getGooglePlayInstantParam();
                            this.values.put("instant", Boolean.valueOf(googlePlayInstantParam));
                            hashMap.put("instant", Boolean.valueOf(googlePlayInstantParam));
                        } catch (NoSuchMethodError e10) {
                            AFLogger.afErrorLogForExcManagerOnly("getGooglePlayInstantParam not exist", e10);
                        }
                        try {
                            hashMap.put("click_server_ts", Long.valueOf(installReferrer.getReferrerClickTimestampServerSeconds()));
                            hashMap.put("install_begin_server_ts", Long.valueOf(installReferrer.getInstallBeginTimestampServerSeconds()));
                            hashMap.put("install_version", installReferrer.getInstallVersion());
                        } catch (NoSuchMethodError e11) {
                            AFLogger.INSTANCE.e(AFg1bSDK.REFERRER, "some method not exist", e11, false, false);
                        }
                        if (!hashMap.isEmpty()) {
                            this.valueOf.put("google_custom", hashMap);
                        }
                        installReferrerClient.endConnection();
                    } else {
                        aFLogger.w(aFg1bSDK, "ReferrerClient: InstallReferrer is not ready");
                        this.values.put("err", "ReferrerClient: InstallReferrer is not ready");
                    }
                } catch (Throwable th2) {
                    AFLogger aFLogger2 = AFLogger.INSTANCE;
                    AFg1bSDK aFg1bSDK2 = AFg1bSDK.REFERRER;
                    StringBuilder sb2 = new StringBuilder("Failed to get install referrer: ");
                    sb2.append(th2.getMessage());
                    aFLogger2.w(aFg1bSDK2, sb2.toString());
                    this.values.put("err", th2.getMessage());
                    aFLogger2.e(aFg1bSDK2, "Failed to get install referrer", th2, false, false);
                }
            }
        } else {
            AFLogger.INSTANCE.w(AFg1bSDK.REFERRER, "InstallReferrer SERVICE_DISCONNECTED");
            this.valueOf.put("response", "SERVICE_DISCONNECTED");
        }
        AFLogger.INSTANCE.d(AFg1bSDK.REFERRER, "Install Referrer collected locally");
        AFInAppEventType();
    }

    @Override // com.appsflyer.internal.AFi1bSDK
    public final void values(Context context) {
        if (!AFKeystoreWrapper(context)) {
            return;
        }
        this.AFLogger = System.currentTimeMillis();
        this.AFInAppEventType = AFi1bSDK.AFa1uSDK.STARTED;
        addObserver(new AFi1bSDK.AnonymousClass4());
        try {
            InstallReferrerClient build = InstallReferrerClient.newBuilder(context).build();
            AFLogger.INSTANCE.d(AFg1bSDK.REFERRER, "Connecting to Install Referrer Library...");
            build.startConnection(new AnonymousClass5(build, context));
        } catch (Throwable th2) {
            AFLogger.INSTANCE.e(AFg1bSDK.REFERRER, "referrerClient -> startConnection", th2);
        }
    }

    private boolean AFKeystoreWrapper(@NonNull Context context) {
        if (!AFKeystoreWrapper()) {
            return false;
        }
        try {
            if (AFb1vSDK.AFInAppEventType(context, "com.google.android.finsky.permission.BIND_GET_INSTALL_REFERRER_SERVICE")) {
                AFLogger.INSTANCE.d(AFg1bSDK.REFERRER, "Install referrer is allowed");
                return true;
            }
            AFLogger.INSTANCE.d(AFg1bSDK.REFERRER, "Install referrer is not allowed");
            return false;
        } catch (ClassNotFoundException e10) {
            AFLogger.afErrorLogForExcManagerOnly("InstallReferrerClient not found", e10);
            AFLogger.INSTANCE.v(AFg1bSDK.REFERRER, "Class com.android.installreferrer.api.InstallReferrerClient not found");
            return false;
        } catch (Throwable th2) {
            AFLogger.INSTANCE.e(AFg1bSDK.REFERRER, "An error occurred while trying to verify manifest : ".concat("com.android.installreferrer.api.InstallReferrerClient"), th2);
            return false;
        }
    }
}
