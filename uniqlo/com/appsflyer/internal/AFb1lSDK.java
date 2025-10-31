package com.appsflyer.internal;

import android.content.ContentResolver;
import android.content.Context;
import android.database.Cursor;
import android.net.Uri;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public final class AFb1lSDK extends AFd1zSDK<String> {
    public AFb1lSDK(Context context, AFd1fSDK aFd1fSDK) {
        super(context, aFd1fSDK, "com.facebook.katana.provider.AttributionIdProvider", "E3F9E1E0CF99D0E56A055BA65E241B3399F7CEA524326B0CDD6EC1327ED0FDC1");
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Override // com.appsflyer.internal.AFd1zSDK
    /* renamed from: AFInAppEventParameterName, reason: merged with bridge method [inline-methods] */
    public String values() {
        Cursor cursor;
        Throwable th2;
        try {
            ContentResolver contentResolver = this.AFKeystoreWrapper.getContentResolver();
            StringBuilder sb2 = new StringBuilder("content://");
            sb2.append(this.AFInAppEventParameterName);
            cursor = contentResolver.query(Uri.parse(sb2.toString()), new String[]{"aid"}, null, null, null);
            if (cursor != null) {
                try {
                    if (cursor.moveToFirst()) {
                        String string = cursor.getString(cursor.getColumnIndexOrThrow("aid"));
                        cursor.close();
                        return string;
                    }
                } catch (Throwable th3) {
                    th2 = th3;
                    if (cursor != null) {
                        cursor.close();
                    }
                    throw th2;
                }
            }
            if (cursor != null) {
                cursor.close();
            }
            return null;
        } catch (Throwable th4) {
            cursor = null;
            th2 = th4;
        }
    }

    public final String AFInAppEventType() {
        this.values.AFKeystoreWrapper().execute(this.AFInAppEventType);
        return (String) super.valueOf();
    }

    @Override // com.appsflyer.internal.AFd1zSDK
    public final /* synthetic */ String valueOf() {
        this.values.AFKeystoreWrapper().execute(this.AFInAppEventType);
        return (String) super.valueOf();
    }
}
