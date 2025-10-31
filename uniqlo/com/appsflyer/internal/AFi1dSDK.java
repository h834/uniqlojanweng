package com.appsflyer.internal;

import android.content.ContentProviderClient;
import android.content.Context;
import android.content.pm.PackageItemInfo;
import android.content.pm.ProviderInfo;
import android.database.Cursor;
import android.net.Uri;
import android.os.DeadObjectException;
import android.os.RemoteException;
import com.appsflyer.AFLogger;
import com.appsflyer.internal.AFi1bSDK;

/* loaded from: classes.dex */
public final class AFi1dSDK extends AFi1bSDK {

    /* renamed from: d, reason: collision with root package name */
    private final AFd1fSDK f7806d;
    final ProviderInfo values;

    public AFi1dSDK(ProviderInfo providerInfo, Runnable runnable, AFd1fSDK aFd1fSDK) {
        super("af_referrer", providerInfo.authority, runnable);
        this.f7806d = aFd1fSDK;
        this.values = providerInfo;
    }

    public static ContentProviderClient valueOf(Context context, Uri uri) {
        try {
            return context.getContentResolver().acquireUnstableContentProviderClient(uri);
        } catch (SecurityException e10) {
            AFLogger.INSTANCE.e(AFg1bSDK.PREINSTALL, "Failed to acquire unstable content providerClient due to SecurityException", e10, false);
            return null;
        } catch (Throwable th2) {
            AFLogger.INSTANCE.e(AFg1bSDK.PREINSTALL, "Failed to acquire unstable content providerClient due to unexpected throwable", th2, false);
            return null;
        }
    }

    @Override // com.appsflyer.internal.AFi1bSDK
    public final void values(final Context context) {
        this.f7806d.AFKeystoreWrapper().execute(new Runnable() { // from class: com.appsflyer.internal.AFi1dSDK.5
            /* JADX WARN: Removed duplicated region for block: B:23:0x00cf  */
            /* JADX WARN: Removed duplicated region for block: B:9:0x0088  */
            @Override // java.lang.Runnable
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public final void run() {
                Cursor cursor;
                AFi1dSDK aFi1dSDK = AFi1dSDK.this;
                aFi1dSDK.AFLogger = System.currentTimeMillis();
                aFi1dSDK.AFInAppEventType = AFi1bSDK.AFa1uSDK.STARTED;
                aFi1dSDK.addObserver(new AFi1bSDK.AnonymousClass4());
                StringBuilder sb2 = new StringBuilder("content://");
                sb2.append(AFi1dSDK.this.values.authority);
                sb2.append("/transaction_id");
                Uri parse = Uri.parse(sb2.toString());
                ContentProviderClient valueOf = AFi1dSDK.valueOf(context, parse);
                if (valueOf != null) {
                    try {
                        try {
                            try {
                                StringBuilder sb3 = new StringBuilder("app_id=");
                                sb3.append(context.getPackageName());
                                cursor = valueOf.query(parse, null, sb3.toString(), null, null);
                                valueOf.close();
                            } catch (DeadObjectException e10) {
                                AFLogger.INSTANCE.e(AFg1bSDK.PREINSTALL, "Failed to acquire unstable content providerClient", e10, false);
                                valueOf.close();
                                cursor = null;
                                if (cursor != null) {
                                }
                                AFi1dSDK aFi1dSDK2 = AFi1dSDK.this;
                                aFi1dSDK2.valueOf.put("api_ver", Long.valueOf(AFb1vSDK.AFKeystoreWrapper(context, ((PackageItemInfo) aFi1dSDK2.values).packageName)));
                                AFi1dSDK aFi1dSDK3 = AFi1dSDK.this;
                                aFi1dSDK3.valueOf.put("api_ver_name", AFb1vSDK.values(context, ((PackageItemInfo) aFi1dSDK3.values).packageName));
                                AFi1dSDK.this.AFInAppEventType();
                            }
                        } catch (RemoteException e11) {
                            AFLogger.INSTANCE.e(AFg1bSDK.PREINSTALL, "Failed to query unstable content providerClient", e11, false);
                            valueOf.close();
                            cursor = null;
                            if (cursor != null) {
                            }
                            AFi1dSDK aFi1dSDK22 = AFi1dSDK.this;
                            aFi1dSDK22.valueOf.put("api_ver", Long.valueOf(AFb1vSDK.AFKeystoreWrapper(context, ((PackageItemInfo) aFi1dSDK22.values).packageName)));
                            AFi1dSDK aFi1dSDK32 = AFi1dSDK.this;
                            aFi1dSDK32.valueOf.put("api_ver_name", AFb1vSDK.values(context, ((PackageItemInfo) aFi1dSDK32.values).packageName));
                            AFi1dSDK.this.AFInAppEventType();
                        } catch (Throwable th2) {
                            AFLogger.INSTANCE.e(AFg1bSDK.PREINSTALL, "Error to get data from providerClient ", th2, false);
                            valueOf.close();
                            cursor = null;
                            if (cursor != null) {
                            }
                            AFi1dSDK aFi1dSDK222 = AFi1dSDK.this;
                            aFi1dSDK222.valueOf.put("api_ver", Long.valueOf(AFb1vSDK.AFKeystoreWrapper(context, ((PackageItemInfo) aFi1dSDK222.values).packageName)));
                            AFi1dSDK aFi1dSDK322 = AFi1dSDK.this;
                            aFi1dSDK322.valueOf.put("api_ver_name", AFb1vSDK.values(context, ((PackageItemInfo) aFi1dSDK322.values).packageName));
                            AFi1dSDK.this.AFInAppEventType();
                        }
                        if (cursor != null) {
                            int columnIndex = cursor.getColumnIndex("transaction_id");
                            if (columnIndex == -1) {
                                AFLogger.INSTANCE.w(AFg1bSDK.PREINSTALL, "Wrong column name");
                                AFi1dSDK.this.valueOf.put("response", "FEATURE_NOT_SUPPORTED");
                            } else {
                                AFi1dSDK.this.valueOf.put("response", "OK");
                                if (cursor.moveToFirst()) {
                                    String string = cursor.getString(columnIndex);
                                    cursor.close();
                                    if (string != null && !string.isEmpty()) {
                                        AFi1dSDK.this.valueOf.put("referrer", string);
                                    }
                                }
                            }
                            cursor.close();
                        } else {
                            AFLogger.INSTANCE.w(AFg1bSDK.PREINSTALL, "ContentProvider query failed, got null Cursor");
                            AFi1dSDK.this.valueOf.put("response", "SERVICE_UNAVAILABLE");
                        }
                        AFi1dSDK aFi1dSDK2222 = AFi1dSDK.this;
                        aFi1dSDK2222.valueOf.put("api_ver", Long.valueOf(AFb1vSDK.AFKeystoreWrapper(context, ((PackageItemInfo) aFi1dSDK2222.values).packageName)));
                        AFi1dSDK aFi1dSDK3222 = AFi1dSDK.this;
                        aFi1dSDK3222.valueOf.put("api_ver_name", AFb1vSDK.values(context, ((PackageItemInfo) aFi1dSDK3222.values).packageName));
                        AFi1dSDK.this.AFInAppEventType();
                    } catch (Throwable th3) {
                        valueOf.close();
                        throw th3;
                    }
                }
                cursor = null;
                if (cursor != null) {
                }
                AFi1dSDK aFi1dSDK22222 = AFi1dSDK.this;
                aFi1dSDK22222.valueOf.put("api_ver", Long.valueOf(AFb1vSDK.AFKeystoreWrapper(context, ((PackageItemInfo) aFi1dSDK22222.values).packageName)));
                AFi1dSDK aFi1dSDK32222 = AFi1dSDK.this;
                aFi1dSDK32222.valueOf.put("api_ver_name", AFb1vSDK.values(context, ((PackageItemInfo) aFi1dSDK32222.values).packageName));
                AFi1dSDK.this.AFInAppEventType();
            }
        });
    }
}
