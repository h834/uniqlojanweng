package com.appsflyer.internal;

import android.content.ContentResolver;
import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import com.appsflyer.AFLogger;
import com.appsflyer.internal.AFi1bSDK;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes.dex */
public final class AFi1aSDK extends AFi1kSDK {
    private final AFd1fSDK values;

    public AFi1aSDK(Runnable runnable, AFd1fSDK aFd1fSDK) {
        super("store", "samsung", runnable);
        this.values = aFd1fSDK;
    }

    @Override // com.appsflyer.internal.AFi1bSDK
    public final void values(Context context) {
        AFd1zSDK<Map<String, Object>> aFd1zSDK = new AFd1zSDK<Map<String, Object>>(context, this.values, "com.sec.android.app.samsungapps.referrer", "FBA3AF4E7757D9016E953FB3EE4671CA2BD9AF725F9A53D52ED4A38EAAA08901") { // from class: com.appsflyer.internal.AFi1aSDK.5
            /* JADX INFO: Access modifiers changed from: private */
            /* JADX WARN: Code restructure failed: missing block: B:15:0x00bd, code lost:
            
                if (r2 != null) goto L24;
             */
            /* JADX WARN: Code restructure failed: missing block: B:16:0x00d8, code lost:
            
                r0 = ((android.content.pm.PackageItemInfo) r10.AFKeystoreWrapper.getPackageManager().resolveContentProvider(r10.AFInAppEventParameterName, 128)).packageName;
                r10.valueOf.valueOf.put("api_ver", java.lang.Long.valueOf(com.appsflyer.internal.AFb1vSDK.AFKeystoreWrapper(r10.AFKeystoreWrapper, r0)));
                r10.valueOf.valueOf.put("api_ver_name", com.appsflyer.internal.AFb1vSDK.values(r10.AFKeystoreWrapper, r0));
                r10.valueOf.AFInAppEventType();
             */
            /* JADX WARN: Code restructure failed: missing block: B:17:0x0113, code lost:
            
                return r10.valueOf.valueOf;
             */
            /* JADX WARN: Code restructure failed: missing block: B:19:0x00d5, code lost:
            
                r2.close();
             */
            /* JADX WARN: Code restructure failed: missing block: B:28:0x00d3, code lost:
            
                if (0 == 0) goto L25;
             */
            @Override // com.appsflyer.internal.AFd1zSDK
            /* renamed from: AFInAppEventType, reason: merged with bridge method [inline-methods] */
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public Map<String, Object> values() {
                String string;
                Cursor cursor = null;
                try {
                    try {
                        ContentResolver contentResolver = this.AFKeystoreWrapper.getContentResolver();
                        StringBuilder sb2 = new StringBuilder("content://");
                        sb2.append(this.AFInAppEventParameterName);
                        cursor = contentResolver.query(Uri.parse(sb2.toString()), null, null, null, null);
                        if (cursor != null) {
                            if (cursor.moveToFirst()) {
                                AFi1aSDK.this.valueOf.put("response", "OK");
                                AFInAppEventType("referrer", AFi1aSDK.this.valueOf, cursor);
                                AFKeystoreWrapper("click_ts", AFi1aSDK.this.valueOf, cursor);
                                AFKeystoreWrapper("install_begin_ts", AFi1aSDK.this.valueOf, cursor);
                                AFKeystoreWrapper("install_end_ts", AFi1aSDK.this.valueOf, cursor);
                                AFInAppEventType("organic_keywords", AFi1aSDK.this.valueOf, cursor);
                                AFInAppEventType("attr_type", AFi1aSDK.this.valueOf, cursor);
                                HashMap hashMap = new HashMap();
                                int columnIndex = cursor.getColumnIndex("instant");
                                if (columnIndex != -1 && (string = cursor.getString(columnIndex)) != null) {
                                    hashMap.put("instant", Boolean.valueOf(Boolean.parseBoolean(string)));
                                }
                                AFKeystoreWrapper("click_server_ts", hashMap, cursor);
                                AFKeystoreWrapper("install_begin_server_ts", hashMap, cursor);
                                AFInAppEventType("install_version", hashMap, cursor);
                                if (!hashMap.isEmpty()) {
                                    AFi1aSDK.this.valueOf.put("custom", hashMap);
                                }
                            } else {
                                AFi1aSDK.this.valueOf.put("response", "FEATURE_NOT_SUPPORTED");
                            }
                        } else {
                            AFi1aSDK.this.valueOf.put("response", "SERVICE_UNAVAILABLE");
                        }
                    } catch (Exception e10) {
                        AFi1aSDK.this.valueOf.put("response", "FEATURE_NOT_SUPPORTED");
                        AFLogger.afErrorLog(e10.getMessage(), e10, false, true);
                    }
                } catch (Throwable th2) {
                    if (0 != 0) {
                        cursor.close();
                    }
                    throw th2;
                }
            }

            private static void AFKeystoreWrapper(String str, Map<String, Object> map, Cursor cursor) {
                int columnIndex = cursor.getColumnIndex(str);
                if (columnIndex == -1) {
                    return;
                }
                long j10 = cursor.getLong(columnIndex);
                if (j10 == 0) {
                    return;
                }
                map.put(str, Long.valueOf(j10));
            }

            private static void AFInAppEventType(String str, Map<String, Object> map, Cursor cursor) {
                String string;
                int columnIndex = cursor.getColumnIndex(str);
                if (columnIndex == -1 || (string = cursor.getString(columnIndex)) == null) {
                    return;
                }
                map.put(str, string);
            }
        };
        AFd1pSDK AFInAppEventType = this.values.AFInAppEventType();
        AFb1rSDK.AFInAppEventParameterName();
        if (AFb1rSDK.AFInAppEventType(AFInAppEventType, false) <= 0 && aFd1zSDK.AFKeystoreWrapper()) {
            aFd1zSDK.values.AFKeystoreWrapper().execute(aFd1zSDK.AFInAppEventType);
            this.AFLogger = System.currentTimeMillis();
            this.AFInAppEventType = AFi1bSDK.AFa1uSDK.STARTED;
            addObserver(new AFi1bSDK.AnonymousClass4());
        }
    }
}
