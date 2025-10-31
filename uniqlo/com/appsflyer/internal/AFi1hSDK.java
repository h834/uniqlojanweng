package com.appsflyer.internal;

import android.content.Context;
import android.content.pm.PackageItemInfo;
import android.database.Cursor;
import android.net.Uri;
import com.appsflyer.AFLogger;
import com.appsflyer.internal.AFi1bSDK;
import i.q;
import java.util.HashMap;

/* loaded from: classes.dex */
public final class AFi1hSDK extends AFi1oSDK {
    private final AFi1nSDK registerClient;
    private final AFd1fSDK values;

    public AFi1hSDK(Runnable runnable, AFd1fSDK aFd1fSDK, AFi1nSDK aFi1nSDK) {
        super("store", "huawei", aFd1fSDK.valueOf(), runnable);
        this.values = aFd1fSDK;
        this.registerClient = aFi1nSDK;
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x00d9, code lost:
    
        if (r2 != null) goto L60;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x00ff, code lost:
    
        AFInAppEventType();
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x0102, code lost:
    
        return;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* synthetic */ void AFInAppEventType(Context context) {
        String str;
        this.AFLogger = System.currentTimeMillis();
        this.AFInAppEventType = AFi1bSDK.AFa1uSDK.STARTED;
        addObserver(new AFi1bSDK.AnonymousClass4());
        String str2 = ((PackageItemInfo) context.getPackageManager().resolveContentProvider("com.huawei.appmarket.commondata", 128)).packageName;
        this.valueOf.put("api_ver", Long.valueOf(AFb1vSDK.AFKeystoreWrapper(context, str2)));
        this.valueOf.put("api_ver_name", AFb1vSDK.values(context, str2));
        Cursor cursor = null;
        try {
            cursor = context.getContentResolver().query(Uri.parse("content://com.huawei.appmarket.commondata/item/5"), null, null, new String[]{context.getPackageName()}, null);
            if (cursor != null) {
                if (cursor.moveToFirst()) {
                    this.valueOf.put("response", "OK");
                    this.valueOf.put("referrer", cursor.getString(0));
                    this.valueOf.put("click_ts", Long.valueOf(cursor.getLong(1)));
                    this.valueOf.put("install_end_ts", Long.valueOf(cursor.getLong(2)));
                    if (cursor.getColumnCount() > 3) {
                        this.valueOf.put("install_begin_ts", Long.valueOf(cursor.getLong(3)));
                        HashMap hashMap = new HashMap();
                        String string = cursor.getString(4);
                        if (string != null) {
                            hashMap.put("track_id", string);
                        }
                        hashMap.put("referrer_ex", cursor.getString(5));
                        this.valueOf.put("huawei_custom", hashMap);
                    }
                } else {
                    this.valueOf.put("response", "FEATURE_NOT_SUPPORTED");
                }
            } else {
                this.valueOf.put("response", "SERVICE_UNAVAILABLE");
            }
        } catch (Throwable th2) {
            try {
                this.valueOf.put("response", "FEATURE_NOT_SUPPORTED");
                AFLogger aFLogger = AFLogger.INSTANCE;
                AFg1bSDK aFg1bSDK = AFg1bSDK.REFERRER;
                if (th2.getMessage() != null) {
                    str = th2.getMessage();
                } else {
                    str = "";
                }
                aFLogger.e(aFg1bSDK, str, th2, false, true);
            } finally {
                if (0 != 0) {
                    cursor.close();
                }
            }
        }
    }

    private boolean valueOf(Context context) {
        if (!AFKeystoreWrapper()) {
            AFLogger.INSTANCE.d(AFg1bSDK.REFERRER, "Huawei referrer collection disallowed by counter.");
            return false;
        }
        if (!this.registerClient.AFKeystoreWrapper(context)) {
            AFLogger.INSTANCE.d(AFg1bSDK.REFERRER, "Huawei referrer collection disallowed by missing content provider.");
            return false;
        }
        if (!this.registerClient.valueOf(context)) {
            AFLogger.INSTANCE.d(AFg1bSDK.REFERRER, "Huawei referrer collection disallowed by invalid content provider.");
            return false;
        }
        return true;
    }

    @Override // com.appsflyer.internal.AFi1bSDK
    public final void values(Context context) {
        if (!valueOf(context)) {
            return;
        }
        this.values.AFKeystoreWrapper().execute(new q(13, this, context));
    }
}
