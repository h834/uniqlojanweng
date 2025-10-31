package com.appsflyer.internal;

import android.content.ContentProviderClient;
import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import com.appsflyer.AFLogger;
import com.appsflyer.internal.AFi1bSDK;
import com.appsflyer.internal.AFi1gSDK;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.r;
import org.jetbrains.annotations.NotNull;
import zr.l0;

/* loaded from: classes.dex */
public final class AFi1iSDK extends AFi1oSDK {
    private String afInfoLog;

    /* renamed from: d */
    @NotNull
    private final AFi1fSDK f7807d;

    @NotNull
    private final Runnable registerClient;

    @NotNull
    private final ExecutorService unregisterClient;

    @NotNull
    private final AFd1sSDK values;

    /* loaded from: classes.dex */
    public /* synthetic */ class AFa1vSDK {
        public static final /* synthetic */ int[] valueOf;

        static {
            int[] iArr = new int[AFi1fSDK.values().length];
            iArr[AFi1fSDK.FACEBOOK.ordinal()] = 1;
            iArr[AFi1fSDK.INSTAGRAM.ordinal()] = 2;
            iArr[AFi1fSDK.FACEBOOK_LITE.ordinal()] = 3;
            valueOf = iArr;
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public AFi1iSDK(@NotNull AFd1sSDK aFd1sSDK, @NotNull ExecutorService executorService, @NotNull AFi1fSDK aFi1fSDK, @NotNull Runnable runnable, @NotNull Runnable runnable2) {
        super("app", r0, aFd1sSDK, runnable);
        String str;
        Intrinsics.checkNotNullParameter(aFd1sSDK, "");
        Intrinsics.checkNotNullParameter(executorService, "");
        Intrinsics.checkNotNullParameter(aFi1fSDK, "");
        Intrinsics.checkNotNullParameter(runnable, "");
        Intrinsics.checkNotNullParameter(runnable2, "");
        int i10 = AFi1gSDK.AFa1zSDK.AFKeystoreWrapper[aFi1fSDK.ordinal()];
        if (i10 != 1) {
            if (i10 != 2) {
                if (i10 == 3) {
                    str = "facebook_lite";
                } else {
                    throw new NoWhenBranchMatchedException();
                }
            } else {
                str = "instagram";
            }
        } else {
            str = "facebook";
        }
        this.values = aFd1sSDK;
        this.unregisterClient = executorService;
        this.f7807d = aFi1fSDK;
        this.registerClient = runnable2;
    }

    private static boolean AFInAppEventParameterName(Context context) {
        return context.getPackageManager().resolveContentProvider("com.instagram.contentprovider.InstallReferrerProvider", 0) != null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:36:0x0081, code lost:
    
        if (r0 == null) goto L105;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final boolean AFInAppEventType(Context context) {
        String str;
        boolean z10;
        boolean z11;
        boolean z12;
        if (!AFKeystoreWrapper()) {
            AFLogger.afDebugLog("[MetaReferrer]: Referrer collection disallowed by counter.");
            return false;
        }
        String AFInAppEventType = this.values.AFInAppEventType("com.facebook.sdk.ApplicationId");
        String str2 = null;
        if (AFInAppEventType != null) {
            str = r.G("fb", AFInAppEventType);
        } else {
            str = null;
        }
        if (str != null && str.length() != 0) {
            z10 = false;
        } else {
            z10 = true;
        }
        if (z10) {
            AFLogger.afDebugLog("[MetaReferrer]: Facebook app id Manifest metadata is not found.");
            str = null;
        }
        if (str == null) {
            String AFKeystoreWrapper = this.values.AFKeystoreWrapper("facebook_application_id");
            if (AFKeystoreWrapper != null) {
                str = r.G("fb", AFKeystoreWrapper);
            } else {
                str = null;
            }
            if (str != null && str.length() != 0) {
                z11 = false;
            } else {
                z11 = true;
            }
            if (z11) {
                AFLogger.afDebugLog("[MetaReferrer]: Facebook app id string resource is not found.");
                str = null;
            }
            if (str == null) {
                String AFInAppEventType2 = this.values.AFInAppEventType("com.appsflyer.FacebookApplicationId");
                if (AFInAppEventType2 != null) {
                    str = r.G("fb", AFInAppEventType2);
                } else {
                    str = null;
                }
                if (str != null && str.length() != 0) {
                    z12 = false;
                } else {
                    z12 = true;
                }
                if (z12) {
                    AFLogger.afDebugLog("[MetaReferrer]: AF Facebook app id Manifest metadata is not found.");
                    str = null;
                }
            }
        }
        str2 = str;
        this.afInfoLog = str2;
        if (str2 == null) {
            AFLogger.afDebugLog("[MetaReferrer]: Referrer collection disallowed by missing Facebook app id.");
            return false;
        }
        if (valueOf(context)) {
            return true;
        }
        AFLogger.afDebugLog("[MetaReferrer]: Referrer collection disallowed by missing content providers.");
        return false;
    }

    private static boolean AFKeystoreWrapper(Context context) {
        if (context.getPackageManager().resolveContentProvider("com.facebook.katana.provider.InstallReferrerProvider", 0) == null) {
            return false;
        }
        return true;
    }

    private static boolean AFLogger(Context context) {
        if (context.getPackageManager().resolveContentProvider("com.facebook.lite.provider.InstallReferrerProvider", 0) == null) {
            return false;
        }
        return true;
    }

    private final boolean valueOf(Context context) {
        int i10 = AFa1vSDK.valueOf[this.f7807d.ordinal()];
        if (i10 != 1) {
            if (i10 != 2) {
                if (i10 == 3) {
                    return AFLogger(context);
                }
                throw new NoWhenBranchMatchedException();
            }
            return AFInAppEventParameterName(context);
        }
        return AFKeystoreWrapper(context);
    }

    @Override // com.appsflyer.internal.AFi1bSDK
    public final void values(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "");
        if (!AFInAppEventType(context)) {
            this.registerClient.run();
        } else {
            this.unregisterClient.execute(new s1.a(12, this, context));
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:25:0x01b1, code lost:
    
        if (r6 != null) goto L177;
     */
    /* JADX WARN: Code restructure failed: missing block: B:58:0x01a4, code lost:
    
        if (r6 != null) goto L177;
     */
    /* JADX WARN: Removed duplicated region for block: B:65:0x01c3 A[DONT_GENERATE] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void AFInAppEventParameterName(AFi1iSDK aFi1iSDK, Context context) {
        ContentProviderClient contentProviderClient;
        Cursor cursor;
        Uri parse;
        Uri uri;
        String str;
        String str2;
        Intrinsics.checkNotNullParameter(aFi1iSDK, "");
        Intrinsics.checkNotNullParameter(context, "");
        aFi1iSDK.AFLogger = System.currentTimeMillis();
        aFi1iSDK.AFInAppEventType = AFi1bSDK.AFa1uSDK.STARTED;
        aFi1iSDK.addObserver(new AFi1bSDK.AnonymousClass4());
        String str3 = aFi1iSDK.afInfoLog;
        Intrinsics.c(str3);
        try {
            AFi1fSDK aFi1fSDK = aFi1iSDK.f7807d;
            int[] iArr = AFa1vSDK.valueOf;
            int i10 = iArr[aFi1fSDK.ordinal()];
            if (i10 != 1) {
                if (i10 != 2) {
                    if (i10 == 3) {
                        if (AFLogger(context)) {
                            AFLogger.afDebugLog("[MetaReferrer]: Found Facebook Lite content provider");
                            parse = Uri.parse("content://com.facebook.lite.provider.InstallReferrerProvider/".concat(str3));
                            uri = parse;
                        } else {
                            AFLogger.afDebugLog("[MetaReferrer]: Facebook Lite content provider not found");
                            uri = null;
                        }
                    } else {
                        throw new NoWhenBranchMatchedException();
                    }
                } else if (AFInAppEventParameterName(context)) {
                    AFLogger.afDebugLog("[MetaReferrer]: Found Instagram content provider");
                    parse = Uri.parse("content://com.instagram.contentprovider.InstallReferrerProvider/".concat(str3));
                    uri = parse;
                } else {
                    AFLogger.afDebugLog("[MetaReferrer]: Instagram content provider not found");
                    uri = null;
                }
            } else if (AFKeystoreWrapper(context)) {
                AFLogger.afDebugLog("[MetaReferrer]: Found Facebook content provider");
                parse = Uri.parse("content://com.facebook.katana.provider.InstallReferrerProvider/".concat(str3));
                uri = parse;
            } else {
                AFLogger.afDebugLog("[MetaReferrer]: Facebook content provider not found");
                uri = null;
            }
            if (uri != null) {
                contentProviderClient = context.getContentResolver().acquireUnstableContentProviderClient(uri);
                try {
                    Cursor query = contentProviderClient != null ? contentProviderClient.query(uri, new String[]{"install_referrer", "is_ct", "actual_timestamp"}, null, null, null) : null;
                    if (query != null) {
                        try {
                            if (query.moveToFirst()) {
                                int columnIndex = query.getColumnIndex("install_referrer");
                                if (columnIndex != -1) {
                                    str = query.getString(columnIndex);
                                } else {
                                    StringBuilder sb2 = new StringBuilder("[MetaReferrer]: No such column, ");
                                    sb2.append(aFi1iSDK.f7807d);
                                    sb2.append(" provider");
                                    AFLogger.afDebugLog(sb2.toString());
                                    str = null;
                                }
                                if (str != null) {
                                    StringBuilder sb3 = new StringBuilder("[MetaReferrer]: Collected ");
                                    sb3.append(aFi1iSDK.f7807d);
                                    sb3.append(" attribution data.");
                                    AFLogger.afDebugLog(sb3.toString());
                                    Map<String, Object> map = aFi1iSDK.valueOf;
                                    Intrinsics.checkNotNullExpressionValue(map, "");
                                    map.put("response", "OK");
                                    Map<String, Object> map2 = aFi1iSDK.valueOf;
                                    Intrinsics.checkNotNullExpressionValue(map2, "");
                                    map2.put("referrer", str);
                                    int columnIndex2 = query.getColumnIndex("actual_timestamp");
                                    Long valueOf = columnIndex2 != -1 ? Long.valueOf(query.getLong(columnIndex2)) : null;
                                    if (valueOf != null) {
                                        aFi1iSDK.valueOf.put("click_ts", Long.valueOf(valueOf.longValue()));
                                    }
                                    int columnIndex3 = query.getColumnIndex("is_ct");
                                    Integer valueOf2 = columnIndex3 != -1 ? Integer.valueOf(query.getInt(columnIndex3)) : null;
                                    if (valueOf2 != null) {
                                        aFi1iSDK.valueOf.put("meta_custom", l0.g(new Pair("is_ct", Integer.valueOf(valueOf2.intValue()))));
                                    }
                                    int i11 = iArr[aFi1iSDK.f7807d.ordinal()];
                                    if (i11 == 1) {
                                        str2 = "com.facebook.katana";
                                    } else if (i11 == 2) {
                                        str2 = "com.instagram.android";
                                    } else {
                                        if (i11 != 3) {
                                            throw new NoWhenBranchMatchedException();
                                        }
                                        str2 = "com.facebook.lite";
                                    }
                                    Map<String, Object> map3 = aFi1iSDK.valueOf;
                                    Intrinsics.checkNotNullExpressionValue(map3, "");
                                    map3.put("api_ver", Long.valueOf(AFb1vSDK.AFKeystoreWrapper(context, str2)));
                                    Map<String, Object> map4 = aFi1iSDK.valueOf;
                                    Intrinsics.checkNotNullExpressionValue(map4, "");
                                    map4.put("api_ver_name", AFb1vSDK.values(context, str2));
                                }
                                query.close();
                            }
                        } catch (Throwable th2) {
                            th = th2;
                            cursor = query;
                            try {
                                AFLogger.afErrorLog("[MetaReferrer]: Error while collecting Meta Install Referrer", th);
                            } finally {
                                if (cursor != null) {
                                    cursor.close();
                                }
                                if (contentProviderClient != null) {
                                    contentProviderClient.close();
                                }
                            }
                        }
                    }
                    AFLogger.afDebugLog("[MetaReferrer]: Content provider returned no data");
                    if (query != null) {
                        query.close();
                    }
                } catch (Throwable th3) {
                    th = th3;
                    cursor = null;
                    AFLogger.afErrorLog("[MetaReferrer]: Error while collecting Meta Install Referrer", th);
                }
            }
        } catch (Throwable th4) {
            th = th4;
            contentProviderClient = null;
        }
        aFi1iSDK.AFInAppEventType();
        aFi1iSDK.registerClient.run();
    }
}
