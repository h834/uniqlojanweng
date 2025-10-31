package com.appsflyer.internal;

import android.content.Context;
import com.appsflyer.AFLogger;
import com.appsflyer.internal.AFi1bSDK;
import com.miui.referrer.api.GetAppsReferrerClient;
import com.miui.referrer.api.GetAppsReferrerDetails;
import com.miui.referrer.api.GetAppsReferrerStateListener;
import java.util.HashMap;

/* loaded from: classes.dex */
public final class AFi1eSDK extends AFi1oSDK {
    public AFi1eSDK(AFd1sSDK aFd1sSDK, Runnable runnable) {
        super("store", "xiaomi", aFd1sSDK, runnable);
    }

    private boolean AFInAppEventParameterName() {
        if (!AFKeystoreWrapper()) {
            return false;
        }
        try {
            Class.forName("com.miui.referrer.api.GetAppsReferrerClient");
            AFLogger.INSTANCE.d(AFg1bSDK.REFERRER, "Xiaomi Install Referrer is allowed");
            return true;
        } catch (ClassNotFoundException unused) {
            AFLogger.INSTANCE.v(AFg1bSDK.REFERRER, "Class com.miui.referrer.api.GetAppsReferrerClient not found");
            return false;
        } catch (Throwable th2) {
            AFLogger.INSTANCE.e(AFg1bSDK.REFERRER, "An error occurred while trying to access GetAppsReferrerClient", th2);
            return false;
        }
    }

    @Override // com.appsflyer.internal.AFi1bSDK
    public final void values(final Context context) {
        if (!AFInAppEventParameterName()) {
            return;
        }
        this.AFLogger = System.currentTimeMillis();
        this.AFInAppEventType = AFi1bSDK.AFa1uSDK.STARTED;
        addObserver(new AFi1bSDK.AnonymousClass4());
        final GetAppsReferrerClient build = GetAppsReferrerClient.Companion.newBuilder(context).build();
        build.startConnection(new GetAppsReferrerStateListener() { // from class: com.appsflyer.internal.AFi1eSDK.2
            public final void onGetAppsReferrerSetupFinished(int i10) {
                AFi1eSDK.this.valueOf.put("api_ver", Long.valueOf(AFb1vSDK.AFKeystoreWrapper(context, "com.xiaomi.mipicks")));
                AFi1eSDK.this.valueOf.put("api_ver_name", AFb1vSDK.values(context, "com.xiaomi.mipicks"));
                if (i10 != -1) {
                    if (i10 != 0) {
                        if (i10 != 1) {
                            if (i10 != 2) {
                                if (i10 != 3) {
                                    if (i10 != 4) {
                                        AFLogger.INSTANCE.w(AFg1bSDK.REFERRER, "responseCode not found.");
                                    } else {
                                        AFLogger.INSTANCE.w(AFg1bSDK.REFERRER, "XiaomiInstallReferrer DEVELOPER_ERROR");
                                        AFi1eSDK.this.valueOf.put("response", "PERMISSION_ERROR");
                                    }
                                } else {
                                    AFLogger.INSTANCE.w(AFg1bSDK.REFERRER, "XiaomiInstallReferrer DEVELOPER_ERROR");
                                    AFi1eSDK.this.valueOf.put("response", "DEVELOPER_ERROR");
                                }
                            } else {
                                AFLogger.INSTANCE.w(AFg1bSDK.REFERRER, "XiaomiInstallReferrer FEATURE_NOT_SUPPORTED");
                                AFi1eSDK.this.valueOf.put("response", "FEATURE_NOT_SUPPORTED");
                            }
                        } else {
                            AFi1eSDK.this.valueOf.put("response", "SERVICE_UNAVAILABLE");
                            AFLogger.INSTANCE.w(AFg1bSDK.REFERRER, "XiaomiInstallReferrer not supported");
                        }
                    } else {
                        AFi1eSDK aFi1eSDK = AFi1eSDK.this;
                        GetAppsReferrerClient getAppsReferrerClient = build;
                        aFi1eSDK.valueOf.put("response", "OK");
                        try {
                            AFLogger aFLogger = AFLogger.INSTANCE;
                            AFg1bSDK aFg1bSDK = AFg1bSDK.REFERRER;
                            aFLogger.d(aFg1bSDK, "XiaomiInstallReferrer connected");
                            if (getAppsReferrerClient.isReady()) {
                                GetAppsReferrerDetails installReferrer = getAppsReferrerClient.getInstallReferrer();
                                String installReferrer2 = installReferrer.getInstallReferrer();
                                if (installReferrer2 != null) {
                                    aFi1eSDK.valueOf.put("referrer", installReferrer2);
                                }
                                aFi1eSDK.valueOf.put("click_ts", Long.valueOf(installReferrer.getReferrerClickTimestampSeconds()));
                                aFi1eSDK.valueOf.put("install_begin_ts", Long.valueOf(installReferrer.getInstallBeginTimestampSeconds()));
                                HashMap hashMap = new HashMap();
                                hashMap.put("click_server_ts", Long.valueOf(installReferrer.getReferrerClickTimestampServerSeconds()));
                                hashMap.put("install_begin_server_ts", Long.valueOf(installReferrer.getInstallBeginTimestampServerSeconds()));
                                hashMap.put("install_version", installReferrer.getInstallVersion());
                                aFi1eSDK.valueOf.put("xiaomi_custom", hashMap);
                            } else {
                                aFLogger.w(aFg1bSDK, "XiaomiReferrerClient: XiaomiInstallReferrer is not ready");
                            }
                        } catch (Throwable th2) {
                            AFLogger aFLogger2 = AFLogger.INSTANCE;
                            AFg1bSDK aFg1bSDK2 = AFg1bSDK.REFERRER;
                            StringBuilder sb2 = new StringBuilder("Failed to get Xiaomi install referrer: ");
                            sb2.append(th2.getMessage());
                            aFLogger2.w(aFg1bSDK2, sb2.toString());
                        }
                    }
                } else {
                    AFLogger.INSTANCE.w(AFg1bSDK.REFERRER, "XiaomiInstallReferrer SERVICE_DISCONNECTED");
                    AFi1eSDK.this.valueOf.put("response", "SERVICE_DISCONNECTED");
                }
                AFLogger.INSTANCE.d(AFg1bSDK.REFERRER, "Xiaomi Install Referrer collected locally");
                AFi1eSDK.this.AFInAppEventType();
                build.endConnection();
            }

            public final void onGetAppsServiceDisconnected() {
            }
        });
    }
}
