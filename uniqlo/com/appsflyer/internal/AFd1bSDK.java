package com.appsflyer.internal;

import android.os.Build;
import android.view.View;
import com.appsflyer.AFLogger;
import com.appsflyer.internal.AFd1aSDK;
import com.facebook.stetho.websocket.CloseCodes;
import h2.p0;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import kotlin.text.MatchGroup;
import kotlin.text.Regex;
import org.jetbrains.annotations.NotNull;
import org.json.JSONObject;
import zr.k0;
import zr.l0;

/* loaded from: classes.dex */
public final class AFd1bSDK implements AFd1aSDK {
    private static int $10 = 0;
    private static int $11 = 1;
    private static int afInfoLog = 1875983563;
    private static int afRDLog = 1;
    private static boolean force = true;

    /* renamed from: i */
    private static int f7710i = 0;

    /* renamed from: v */
    private static char[] f7711v = {15401, 15417, 15402, 15397, 15407};

    /* renamed from: w */
    private static boolean f7712w = true;

    @NotNull
    private final yr.d AFInAppEventParameterName;

    @NotNull
    private AFd1fSDK AFInAppEventType;

    @NotNull
    private final yr.d AFKeystoreWrapper;

    @NotNull
    private final yr.d AFLogger;

    /* renamed from: d */
    @NotNull
    private final yr.d f7713d;

    /* renamed from: e */
    @NotNull
    private final yr.d f7714e;
    private AFd1aSDK.AFa1zSDK registerClient;

    @NotNull
    private final String unregisterClient;

    @NotNull
    private final yr.d valueOf;

    @NotNull
    private final yr.d values;

    @Metadata
    /* renamed from: com.appsflyer.internal.AFd1bSDK$1 */
    /* loaded from: classes.dex */
    public static final class AnonymousClass1 extends ms.j implements Function0<AFd1iSDK> {
        public AnonymousClass1() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        @NotNull
        /* renamed from: AFInAppEventType */
        public final AFd1iSDK invoke() {
            AFd1nSDK afInfoLog = AFd1bSDK.valueOf(AFd1bSDK.this).afInfoLog();
            Intrinsics.checkNotNullExpressionValue(afInfoLog, "");
            return new AFd1iSDK(afInfoLog);
        }
    }

    @Metadata
    /* renamed from: com.appsflyer.internal.AFd1bSDK$10 */
    /* loaded from: classes.dex */
    public static final class AnonymousClass10 extends ms.j implements Function0<AFg1wSDK> {
        public AnonymousClass10() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        @NotNull
        /* renamed from: AFInAppEventType */
        public final AFg1wSDK invoke() {
            AFg1wSDK v4 = AFd1bSDK.valueOf(AFd1bSDK.this).v();
            Intrinsics.checkNotNullExpressionValue(v4, "");
            return v4;
        }
    }

    @Metadata
    /* renamed from: com.appsflyer.internal.AFd1bSDK$2 */
    /* loaded from: classes.dex */
    public static final class AnonymousClass2 extends ms.j implements Function0<AFd1pSDK> {
        public AnonymousClass2() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        @NotNull
        /* renamed from: valueOf */
        public final AFd1pSDK invoke() {
            AFd1pSDK AFInAppEventType = AFd1bSDK.valueOf(AFd1bSDK.this).AFInAppEventType();
            Intrinsics.checkNotNullExpressionValue(AFInAppEventType, "");
            return AFInAppEventType;
        }
    }

    @Metadata
    /* renamed from: com.appsflyer.internal.AFd1bSDK$3 */
    /* loaded from: classes.dex */
    public static final class AnonymousClass3 extends ms.j implements Function0<AFd1sSDK> {
        public AnonymousClass3() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        @NotNull
        /* renamed from: valueOf */
        public final AFd1sSDK invoke() {
            AFd1sSDK valueOf = AFd1bSDK.valueOf(AFd1bSDK.this).valueOf();
            Intrinsics.checkNotNullExpressionValue(valueOf, "");
            return valueOf;
        }
    }

    @Metadata
    /* renamed from: com.appsflyer.internal.AFd1bSDK$4 */
    /* loaded from: classes.dex */
    public static final class AnonymousClass4 extends ms.j implements Function0<AFg1ySDK> {
        public AnonymousClass4() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        @NotNull
        /* renamed from: AFInAppEventType */
        public final AFg1ySDK invoke() {
            AFg1ySDK e10 = AFd1bSDK.valueOf(AFd1bSDK.this).e();
            Intrinsics.checkNotNullExpressionValue(e10, "");
            return e10;
        }
    }

    @Metadata
    /* renamed from: com.appsflyer.internal.AFd1bSDK$5 */
    /* loaded from: classes.dex */
    public static final class AnonymousClass5 extends ms.j implements Function0<ExecutorService> {
        public AnonymousClass5() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        @NotNull
        /* renamed from: AFKeystoreWrapper */
        public final ExecutorService invoke() {
            ExecutorService AFKeystoreWrapper = AFd1bSDK.valueOf(AFd1bSDK.this).AFKeystoreWrapper();
            Intrinsics.checkNotNullExpressionValue(AFKeystoreWrapper, "");
            return AFKeystoreWrapper;
        }
    }

    @Metadata
    /* renamed from: com.appsflyer.internal.AFd1bSDK$7 */
    /* loaded from: classes.dex */
    public static final class AnonymousClass7 extends ms.j implements Function0<AFd1cSDK> {
        public AnonymousClass7() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        @NotNull
        /* renamed from: values */
        public final AFd1cSDK invoke() {
            return new AFd1cSDK(AFd1bSDK.this.AFKeystoreWrapper());
        }
    }

    public AFd1bSDK(@NotNull AFd1fSDK aFd1fSDK) {
        Intrinsics.checkNotNullParameter(aFd1fSDK, "");
        this.AFInAppEventType = aFd1fSDK;
        this.AFKeystoreWrapper = yr.e.a(new AnonymousClass4());
        this.values = yr.e.a(new AnonymousClass3());
        this.valueOf = yr.e.a(new AnonymousClass2());
        this.AFInAppEventParameterName = yr.e.a(new AnonymousClass10());
        this.f7714e = yr.e.a(new AnonymousClass5());
        this.unregisterClient = "6.14.2";
        this.AFLogger = yr.e.a(new AnonymousClass1());
        this.f7713d = yr.e.a(new AnonymousClass7());
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0035  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0051 A[ORIG_RETURN, RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0032  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0030  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void AFInAppEventType(AFd1bSDK aFd1bSDK, Throwable th2, String str) {
        boolean z10;
        Intrinsics.checkNotNullParameter(aFd1bSDK, "");
        Intrinsics.checkNotNullParameter(th2, "");
        Intrinsics.checkNotNullParameter(str, "");
        AFh1eSDK d5 = aFd1bSDK.d();
        if ((d5 != null ? (char) 4 : '>') != 4) {
            int i10 = f7710i + 85;
            afRDLog = i10 % 128;
            int i11 = i10 % 2;
        } else if (aFd1bSDK.AFKeystoreWrapper(d5)) {
            z10 = true;
            if (z10) {
                int i12 = afRDLog + 91;
                f7710i = i12 % 128;
                boolean z11 = i12 % 2 == 0;
                aFd1bSDK.AFKeystoreWrapper().AFInAppEventParameterName(th2, str);
                if (z11) {
                    return;
                } else {
                    throw null;
                }
            }
            return;
        }
        z10 = false;
        if (z10) {
        }
    }

    private final ExecutorService AFLogger() {
        char c10;
        int i10 = afRDLog + 43;
        f7710i = i10 % 128;
        int i11 = i10 % 2;
        ExecutorService executorService = (ExecutorService) this.f7714e.getValue();
        int i12 = f7710i + 35;
        afRDLog = i12 % 128;
        if (i12 % 2 == 0) {
            c10 = 'V';
        } else {
            c10 = 'M';
        }
        if (c10 != 'M') {
            int i13 = 21 / 0;
            return executorService;
        }
        return executorService;
    }

    private final void afInfoLog() {
        char c10;
        AFh1eSDK d5;
        char c11;
        int i10 = f7710i + 5;
        afRDLog = i10 % 128;
        if (i10 % 2 == 0) {
            c10 = 'F';
        } else {
            c10 = 2;
        }
        boolean z10 = false;
        if (c10 != 2) {
            d5 = d();
            int i11 = 77 / 0;
            if (d5 != null) {
                c11 = 'S';
            } else {
                c11 = '2';
            }
            if (c11 != 'S') {
                return;
            }
        } else {
            d5 = d();
            if (d5 != null) {
                z10 = true;
            }
            if (!z10) {
                return;
            }
        }
        int i12 = afRDLog + 17;
        f7710i = i12 % 128;
        if (i12 % 2 == 0) {
            if (values(d5)) {
                String str = e().AFLogger;
                if (str != null) {
                    String jSONObject = new JSONObject(valueOf(valueOf(d5), AFKeystoreWrapper().AFInAppEventType())).toString();
                    Intrinsics.checkNotNullExpressionValue(jSONObject, "");
                    Intrinsics.checkNotNullExpressionValue(str, "");
                    valueOf(jSONObject, str);
                    return;
                }
                return;
            }
            AFg1cSDK.v$default(AFLogger.INSTANCE, AFg1bSDK.EXCEPTION_MANAGER, "skipping", false, 4, null);
            int i13 = f7710i + 35;
            afRDLog = i13 % 128;
            int i14 = i13 % 2;
            return;
        }
        values(d5);
        throw null;
    }

    private final AFg1wSDK e() {
        int i10 = afRDLog + 29;
        f7710i = i10 % 128;
        int i11 = i10 % 2;
        AFg1wSDK aFg1wSDK = (AFg1wSDK) this.AFInAppEventParameterName.getValue();
        int i12 = afRDLog + 119;
        f7710i = i12 % 128;
        int i13 = i12 % 2;
        return aFg1wSDK;
    }

    private final synchronized void i() {
        char c10;
        char c11;
        int i10 = f7710i + 75;
        afRDLog = i10 % 128;
        if (i10 % 2 != 0) {
            AFh1eSDK d5 = d();
            boolean z10 = false;
            if (d5 != null) {
                if (d5.values == -1) {
                    c11 = '>';
                } else {
                    c11 = ')';
                }
                if (c11 != '>') {
                    if (unregisterClient().AFInAppEventParameterName("af_send_exc_to_server_window", -1L) == -1) {
                        z10 = true;
                    }
                    if (z10) {
                        int i11 = f7710i + 49;
                        afRDLog = i11 % 128;
                        int i12 = i11 % 2;
                        AFInAppEventParameterName(d5);
                    }
                } else {
                    unregisterClient().AFInAppEventParameterName("af_send_exc_to_server_window");
                }
                z10 = AFKeystoreWrapper(d5);
            }
            AFd1aSDK.AFa1zSDK aFa1zSDK = this.registerClient;
            if (aFa1zSDK != null) {
                c10 = 17;
            } else {
                c10 = '5';
            }
            if (c10 != 17) {
                return;
            }
            int i13 = afRDLog + 83;
            f7710i = i13 % 128;
            int i14 = i13 % 2;
            aFa1zSDK.onConfigurationChanged(z10);
            int i15 = afRDLog + 99;
            f7710i = i15 % 128;
            int i16 = i15 % 2;
            return;
        }
        d();
        throw null;
    }

    @NotNull
    private AFd1eSDK registerClient() {
        boolean z10;
        int i10 = afRDLog + 31;
        f7710i = i10 % 128;
        if (i10 % 2 != 0) {
            z10 = false;
        } else {
            z10 = true;
        }
        if (z10) {
            return (AFd1eSDK) this.f7713d.getValue();
        }
        throw null;
    }

    private final AFd1pSDK unregisterClient() {
        int i10 = f7710i + 3;
        afRDLog = i10 % 128;
        int i11 = i10 % 2;
        AFd1pSDK aFd1pSDK = (AFd1pSDK) this.valueOf.getValue();
        int i12 = f7710i + 5;
        afRDLog = i12 % 128;
        int i13 = i12 % 2;
        return aFd1pSDK;
    }

    /* JADX WARN: Code restructure failed: missing block: B:99:0x0161, code lost:
    
        if (r0 != 'P') goto L222;
     */
    /* JADX WARN: Removed duplicated region for block: B:101:0x0141  */
    /* JADX WARN: Removed duplicated region for block: B:102:0x012b A[Catch: all -> 0x01ed, TryCatch #2 {, blocks: (B:3:0x0001, B:5:0x0007, B:6:0x000c, B:8:0x001b, B:12:0x0042, B:14:0x004a, B:19:0x0057, B:21:0x005f, B:23:0x0063, B:25:0x0075, B:27:0x007d, B:32:0x0087, B:34:0x008d, B:35:0x0093, B:37:0x009f, B:39:0x00a3, B:41:0x00b2, B:42:0x00c1, B:44:0x00cd, B:46:0x00d8, B:48:0x00dc, B:50:0x00e2, B:51:0x00f4, B:52:0x0100, B:53:0x0106, B:55:0x010c, B:57:0x0119, B:58:0x011f, B:67:0x0144, B:74:0x0154, B:76:0x0165, B:77:0x01c8, B:79:0x01cc, B:84:0x01e6, B:87:0x01da, B:92:0x0175, B:94:0x018f, B:95:0x01a7, B:96:0x0155, B:102:0x012b, B:104:0x0138, B:111:0x00f2, B:116:0x00f6, B:118:0x01b8, B:108:0x00f0, B:71:0x0151), top: B:2:0x0001, inners: #0, #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:105:0x0127  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00b2 A[Catch: all -> 0x01ed, TryCatch #2 {, blocks: (B:3:0x0001, B:5:0x0007, B:6:0x000c, B:8:0x001b, B:12:0x0042, B:14:0x004a, B:19:0x0057, B:21:0x005f, B:23:0x0063, B:25:0x0075, B:27:0x007d, B:32:0x0087, B:34:0x008d, B:35:0x0093, B:37:0x009f, B:39:0x00a3, B:41:0x00b2, B:42:0x00c1, B:44:0x00cd, B:46:0x00d8, B:48:0x00dc, B:50:0x00e2, B:51:0x00f4, B:52:0x0100, B:53:0x0106, B:55:0x010c, B:57:0x0119, B:58:0x011f, B:67:0x0144, B:74:0x0154, B:76:0x0165, B:77:0x01c8, B:79:0x01cc, B:84:0x01e6, B:87:0x01da, B:92:0x0175, B:94:0x018f, B:95:0x01a7, B:96:0x0155, B:102:0x012b, B:104:0x0138, B:111:0x00f2, B:116:0x00f6, B:118:0x01b8, B:108:0x00f0, B:71:0x0151), top: B:2:0x0001, inners: #0, #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00cd A[Catch: all -> 0x01ed, TryCatch #2 {, blocks: (B:3:0x0001, B:5:0x0007, B:6:0x000c, B:8:0x001b, B:12:0x0042, B:14:0x004a, B:19:0x0057, B:21:0x005f, B:23:0x0063, B:25:0x0075, B:27:0x007d, B:32:0x0087, B:34:0x008d, B:35:0x0093, B:37:0x009f, B:39:0x00a3, B:41:0x00b2, B:42:0x00c1, B:44:0x00cd, B:46:0x00d8, B:48:0x00dc, B:50:0x00e2, B:51:0x00f4, B:52:0x0100, B:53:0x0106, B:55:0x010c, B:57:0x0119, B:58:0x011f, B:67:0x0144, B:74:0x0154, B:76:0x0165, B:77:0x01c8, B:79:0x01cc, B:84:0x01e6, B:87:0x01da, B:92:0x0175, B:94:0x018f, B:95:0x01a7, B:96:0x0155, B:102:0x012b, B:104:0x0138, B:111:0x00f2, B:116:0x00f6, B:118:0x01b8, B:108:0x00f0, B:71:0x0151), top: B:2:0x0001, inners: #0, #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0125  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x012a  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x013f  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0144 A[Catch: all -> 0x01ed, TRY_LEAVE, TryCatch #2 {, blocks: (B:3:0x0001, B:5:0x0007, B:6:0x000c, B:8:0x001b, B:12:0x0042, B:14:0x004a, B:19:0x0057, B:21:0x005f, B:23:0x0063, B:25:0x0075, B:27:0x007d, B:32:0x0087, B:34:0x008d, B:35:0x0093, B:37:0x009f, B:39:0x00a3, B:41:0x00b2, B:42:0x00c1, B:44:0x00cd, B:46:0x00d8, B:48:0x00dc, B:50:0x00e2, B:51:0x00f4, B:52:0x0100, B:53:0x0106, B:55:0x010c, B:57:0x0119, B:58:0x011f, B:67:0x0144, B:74:0x0154, B:76:0x0165, B:77:0x01c8, B:79:0x01cc, B:84:0x01e6, B:87:0x01da, B:92:0x0175, B:94:0x018f, B:95:0x01a7, B:96:0x0155, B:102:0x012b, B:104:0x0138, B:111:0x00f2, B:116:0x00f6, B:118:0x01b8, B:108:0x00f0, B:71:0x0151), top: B:2:0x0001, inners: #0, #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:76:0x0165 A[Catch: all -> 0x01ed, TryCatch #2 {, blocks: (B:3:0x0001, B:5:0x0007, B:6:0x000c, B:8:0x001b, B:12:0x0042, B:14:0x004a, B:19:0x0057, B:21:0x005f, B:23:0x0063, B:25:0x0075, B:27:0x007d, B:32:0x0087, B:34:0x008d, B:35:0x0093, B:37:0x009f, B:39:0x00a3, B:41:0x00b2, B:42:0x00c1, B:44:0x00cd, B:46:0x00d8, B:48:0x00dc, B:50:0x00e2, B:51:0x00f4, B:52:0x0100, B:53:0x0106, B:55:0x010c, B:57:0x0119, B:58:0x011f, B:67:0x0144, B:74:0x0154, B:76:0x0165, B:77:0x01c8, B:79:0x01cc, B:84:0x01e6, B:87:0x01da, B:92:0x0175, B:94:0x018f, B:95:0x01a7, B:96:0x0155, B:102:0x012b, B:104:0x0138, B:111:0x00f2, B:116:0x00f6, B:118:0x01b8, B:108:0x00f0, B:71:0x0151), top: B:2:0x0001, inners: #0, #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:92:0x0175 A[Catch: all -> 0x01ed, TryCatch #2 {, blocks: (B:3:0x0001, B:5:0x0007, B:6:0x000c, B:8:0x001b, B:12:0x0042, B:14:0x004a, B:19:0x0057, B:21:0x005f, B:23:0x0063, B:25:0x0075, B:27:0x007d, B:32:0x0087, B:34:0x008d, B:35:0x0093, B:37:0x009f, B:39:0x00a3, B:41:0x00b2, B:42:0x00c1, B:44:0x00cd, B:46:0x00d8, B:48:0x00dc, B:50:0x00e2, B:51:0x00f4, B:52:0x0100, B:53:0x0106, B:55:0x010c, B:57:0x0119, B:58:0x011f, B:67:0x0144, B:74:0x0154, B:76:0x0165, B:77:0x01c8, B:79:0x01cc, B:84:0x01e6, B:87:0x01da, B:92:0x0175, B:94:0x018f, B:95:0x01a7, B:96:0x0155, B:102:0x012b, B:104:0x0138, B:111:0x00f2, B:116:0x00f6, B:118:0x01b8, B:108:0x00f0, B:71:0x0151), top: B:2:0x0001, inners: #0, #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:93:0x018d  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x0155 A[Catch: all -> 0x01ed, TryCatch #2 {, blocks: (B:3:0x0001, B:5:0x0007, B:6:0x000c, B:8:0x001b, B:12:0x0042, B:14:0x004a, B:19:0x0057, B:21:0x005f, B:23:0x0063, B:25:0x0075, B:27:0x007d, B:32:0x0087, B:34:0x008d, B:35:0x0093, B:37:0x009f, B:39:0x00a3, B:41:0x00b2, B:42:0x00c1, B:44:0x00cd, B:46:0x00d8, B:48:0x00dc, B:50:0x00e2, B:51:0x00f4, B:52:0x0100, B:53:0x0106, B:55:0x010c, B:57:0x0119, B:58:0x011f, B:67:0x0144, B:74:0x0154, B:76:0x0165, B:77:0x01c8, B:79:0x01cc, B:84:0x01e6, B:87:0x01da, B:92:0x0175, B:94:0x018f, B:95:0x01a7, B:96:0x0155, B:102:0x012b, B:104:0x0138, B:111:0x00f2, B:116:0x00f6, B:118:0x01b8, B:108:0x00f0, B:71:0x0151), top: B:2:0x0001, inners: #0, #1 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final synchronized void v() {
        long j10;
        boolean z10;
        char c10;
        Integer num;
        Pair<Integer, Integer> pair;
        AFh1eSDK d5;
        boolean z11;
        char c11;
        char c12;
        String str;
        int i10;
        int i11;
        MatchGroup h;
        int i12;
        MatchGroup h10;
        int i13;
        Integer f10;
        String str2;
        Integer f11;
        boolean z12;
        Integer f12;
        AFh1eSDK d10 = d();
        if (d10 != null) {
            j10 = d10.valueOf;
        } else {
            j10 = -1;
        }
        if (j10 < TimeUnit.MILLISECONDS.toSeconds(System.currentTimeMillis())) {
            int i14 = f7710i + 47;
            afRDLog = i14 % 128;
            int i15 = i14 % 2;
            AFg1cSDK.v$default(AFLogger.INSTANCE, AFg1bSDK.EXCEPTION_MANAGER, "TTL is already passed", false, 4, null);
            unregisterClient().AFInAppEventParameterName("af_send_exc_to_server_window");
            AFKeystoreWrapper().AFKeystoreWrapper();
            return;
        }
        AFh1eSDK d11 = d();
        boolean z13 = false;
        if (d11 != null && AFInAppEventType(d11)) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10) {
            AFh1eSDK d12 = d();
            Pair<Integer, Integer> pair2 = null;
            if (d12 != null && (str = d12.AFKeystoreWrapper) != null) {
                Intrinsics.checkNotNullParameter(str, "");
                kotlin.text.c b9 = new Regex("(\\d+).(\\d+).(\\d+).*").b(str);
                if (b9 != null) {
                    MatchGroup h11 = b9.f21836b.h(1);
                    if (h11 != null) {
                        String str3 = h11.f21821a;
                        if (str3 != null) {
                            z12 = false;
                        } else {
                            z12 = true;
                        }
                        if (!z12 && (f12 = kotlin.text.m.f(str3)) != null) {
                            i11 = f12.intValue();
                            int i16 = i11 * 1000000;
                            h = b9.f21836b.h(2);
                            if (h != null && (str2 = h.f21821a) != null) {
                                int i17 = afRDLog + 77;
                                f7710i = i17 % 128;
                                int i18 = i17 % 2;
                                f11 = kotlin.text.m.f(str2);
                                if (f11 != null) {
                                    i12 = f11.intValue();
                                    int i19 = afRDLog + 69;
                                    f7710i = i19 % 128;
                                    int i20 = i19 % 2;
                                    int i21 = (i12 * CloseCodes.NORMAL_CLOSURE) + i16;
                                    h10 = b9.f21836b.h(3);
                                    if (h10 != null) {
                                        int i22 = f7710i + 73;
                                        afRDLog = i22 % 128;
                                        if (i22 % 2 != 0) {
                                            String str4 = h10.f21821a;
                                            if (str4 != null && (f10 = kotlin.text.m.f(str4)) != null) {
                                                int i23 = f7710i + 35;
                                                afRDLog = i23 % 128;
                                                int i24 = i23 % 2;
                                                i13 = f10.intValue();
                                                i10 = i21 + i13;
                                            }
                                        } else {
                                            throw null;
                                        }
                                    }
                                    i13 = 0;
                                    i10 = i21 + i13;
                                }
                            }
                            i12 = 0;
                            int i212 = (i12 * CloseCodes.NORMAL_CLOSURE) + i16;
                            h10 = b9.f21836b.h(3);
                            if (h10 != null) {
                            }
                            i13 = 0;
                            i10 = i212 + i13;
                        }
                    }
                    i11 = 0;
                    int i162 = i11 * 1000000;
                    h = b9.f21836b.h(2);
                    if (h != null) {
                        int i172 = afRDLog + 77;
                        f7710i = i172 % 128;
                        int i182 = i172 % 2;
                        f11 = kotlin.text.m.f(str2);
                        if (f11 != null) {
                        }
                    }
                    i12 = 0;
                    int i2122 = (i12 * CloseCodes.NORMAL_CLOSURE) + i162;
                    h10 = b9.f21836b.h(3);
                    if (h10 != null) {
                    }
                    i13 = 0;
                    i10 = i2122 + i13;
                } else {
                    int i25 = f7710i + 35;
                    afRDLog = i25 % 128;
                    int i26 = i25 % 2;
                    i10 = -1;
                }
                num = Integer.valueOf(i10);
            } else {
                num = null;
            }
            AFh1eSDK d13 = d();
            if (d13 != null) {
                int i27 = f7710i + 61;
                afRDLog = i27 % 128;
                int i28 = i27 % 2;
                String str5 = d13.AFKeystoreWrapper;
                if (str5 != null) {
                    pair = AFe1ySDK.AFKeystoreWrapper(str5);
                    d5 = d();
                    if (d5 == null) {
                        z11 = false;
                    } else {
                        z11 = true;
                    }
                    if (z11) {
                        int i29 = f7710i + 95;
                        afRDLog = i29 % 128;
                        int i30 = i29 % 2;
                        String str6 = d5.AFKeystoreWrapper;
                        if (str6 != null) {
                            pair2 = AFe1ySDK.AFInAppEventParameterName(str6);
                        }
                    }
                    if (num != null) {
                        c11 = '[';
                    } else {
                        c11 = 7;
                    }
                    if (c11 == 7) {
                        int i31 = afRDLog + 105;
                        f7710i = i31 % 128;
                        if (i31 % 2 != 0) {
                            int i32 = 15 / 0;
                        }
                    } else if (num.intValue() != -1) {
                        c12 = 'B';
                    } else {
                        c12 = 'P';
                    }
                    if (pair == null) {
                        AFKeystoreWrapper().AFKeystoreWrapper(this.unregisterClient);
                    }
                    if (pair == null) {
                        AFKeystoreWrapper().valueOf(pair.f21784a.intValue(), pair.f21785b.intValue());
                    } else if (pair2 != null) {
                        AFKeystoreWrapper().valueOf(pair2.f21784a.intValue(), pair2.f21785b.intValue());
                    } else {
                        unregisterClient().AFInAppEventParameterName("af_send_exc_to_server_window");
                        AFKeystoreWrapper().AFKeystoreWrapper();
                    }
                }
            }
            pair = null;
            d5 = d();
            if (d5 == null) {
            }
            if (z11) {
            }
            if (num != null) {
            }
            if (c11 == 7) {
            }
            if (pair == null) {
            }
            if (pair == null) {
            }
        } else {
            unregisterClient().AFInAppEventParameterName("af_send_exc_to_server_window");
            AFKeystoreWrapper().AFKeystoreWrapper();
        }
        AFd1aSDK.AFa1zSDK aFa1zSDK = this.registerClient;
        if (aFa1zSDK != null) {
            AFh1eSDK d14 = d();
            if (d14 != null) {
                c10 = 'c';
            } else {
                c10 = 2;
            }
            if (c10 == 'c') {
                z13 = AFKeystoreWrapper(d14);
                int i33 = f7710i + 91;
                afRDLog = i33 % 128;
                int i34 = i33 % 2;
            }
            aFa1zSDK.onConfigurationChanged(z13);
        }
    }

    public static final /* synthetic */ AFd1fSDK valueOf(AFd1bSDK aFd1bSDK) {
        int i10 = f7710i + 7;
        int i11 = i10 % 128;
        afRDLog = i11;
        int i12 = i10 % 2;
        AFd1fSDK aFd1fSDK = aFd1bSDK.AFInAppEventType;
        int i13 = i11 + 63;
        f7710i = i13 % 128;
        int i14 = i13 % 2;
        return aFd1fSDK;
    }

    private final AFg1ySDK values() {
        int i10 = afRDLog + 125;
        f7710i = i10 % 128;
        if (i10 % 2 != 0) {
            throw null;
        }
        AFg1ySDK aFg1ySDK = (AFg1ySDK) this.AFKeystoreWrapper.getValue();
        int i11 = f7710i + 75;
        afRDLog = i11 % 128;
        if (i11 % 2 != 0) {
            return aFg1ySDK;
        }
        throw null;
    }

    @Override // com.appsflyer.internal.AFd1aSDK
    public final void AFInAppEventParameterName(@NotNull Throwable th2, @NotNull String str) {
        int i10 = f7710i + 75;
        afRDLog = i10 % 128;
        int i11 = i10 % 2;
        Intrinsics.checkNotNullParameter(th2, "");
        Intrinsics.checkNotNullParameter(str, "");
        AFLogger().execute(new p0(3, this, th2, str));
        int i12 = f7710i + 101;
        afRDLog = i12 % 128;
        if (i12 % 2 == 0) {
            throw null;
        }
    }

    @NotNull
    public final AFd1hSDK AFKeystoreWrapper() {
        int i10 = afRDLog + 91;
        f7710i = i10 % 128;
        int i11 = i10 % 2;
        AFd1hSDK aFd1hSDK = (AFd1hSDK) this.AFLogger.getValue();
        int i12 = f7710i + 79;
        afRDLog = i12 % 128;
        int i13 = i12 % 2;
        return aFd1hSDK;
    }

    /* JADX WARN: Code restructure failed: missing block: B:0:?, code lost:
    
        r12 = r12;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static void a(String str, int[] iArr, String str2, int i10, Object[] objArr) {
        char[] cArr;
        if (str2 != null) {
            cArr = str2.toCharArray();
        }
        char[] cArr2 = cArr;
        byte[] bArr = str;
        if (str != null) {
            int i11 = $10 + 35;
            $11 = i11 % 128;
            int i12 = i11 % 2;
            bArr = str.getBytes("ISO-8859-1");
        }
        byte[] bArr2 = bArr;
        AFk1wSDK aFk1wSDK = new AFk1wSDK();
        char[] cArr3 = f7711v;
        if (cArr3 != null) {
            int length = cArr3.length;
            char[] cArr4 = new char[length];
            int i13 = $10 + 105;
            $11 = i13 % 128;
            int i14 = i13 % 2;
            for (int i15 = 0; i15 < length; i15++) {
                cArr4[i15] = (char) (cArr3[i15] ^ 7803990084475239563L);
            }
            cArr3 = cArr4;
        }
        int i16 = (int) (7803990084475239563L ^ afInfoLog);
        if (f7712w) {
            int length2 = bArr2.length;
            aFk1wSDK.values = length2;
            char[] cArr5 = new char[length2];
            aFk1wSDK.AFInAppEventParameterName = 0;
            while (true) {
                int i17 = aFk1wSDK.AFInAppEventParameterName;
                int i18 = aFk1wSDK.values;
                if (i17 >= i18) {
                    objArr[0] = new String(cArr5);
                    return;
                } else {
                    cArr5[i17] = (char) (cArr3[bArr2[(i18 - 1) - i17] + i10] - i16);
                    aFk1wSDK.AFInAppEventParameterName = i17 + 1;
                }
            }
        } else if (!force) {
            int length3 = iArr.length;
            aFk1wSDK.values = length3;
            char[] cArr6 = new char[length3];
            aFk1wSDK.AFInAppEventParameterName = 0;
            while (true) {
                int i19 = aFk1wSDK.AFInAppEventParameterName;
                int i20 = aFk1wSDK.values;
                if (!(i19 >= i20)) {
                    cArr6[i19] = (char) (cArr3[iArr[(i20 - 1) - i19] - i10] - i16);
                    aFk1wSDK.AFInAppEventParameterName = i19 + 1;
                } else {
                    objArr[0] = new String(cArr6);
                    return;
                }
            }
        } else {
            int length4 = cArr2.length;
            aFk1wSDK.values = length4;
            char[] cArr7 = new char[length4];
            aFk1wSDK.AFInAppEventParameterName = 0;
            while (true) {
                int i21 = aFk1wSDK.AFInAppEventParameterName;
                int i22 = aFk1wSDK.values;
                if ((i21 < i22 ? '[' : 'b') != 'b') {
                    cArr7[i21] = (char) (cArr3[cArr2[(i22 - 1) - i21] - i10] - i16);
                    aFk1wSDK.AFInAppEventParameterName = i21 + 1;
                } else {
                    String str3 = new String(cArr7);
                    int i23 = $10 + 13;
                    $11 = i23 % 128;
                    int i24 = i23 % 2;
                    objArr[0] = str3;
                    return;
                }
            }
        }
    }

    private final AFh1eSDK d() {
        AFh1aSDK aFh1aSDK;
        int i10 = afRDLog + 85;
        f7710i = i10 % 128;
        if (i10 % 2 != 0) {
            aFh1aSDK = values().AFInAppEventType.AFKeystoreWrapper;
            int i11 = 9 / 0;
            if (aFh1aSDK == null) {
                return null;
            }
        } else {
            aFh1aSDK = values().AFInAppEventType.AFKeystoreWrapper;
            if ((aFh1aSDK != null ? (char) 15 : 'S') != 15) {
                return null;
            }
        }
        int i12 = f7710i + 57;
        int i13 = i12 % 128;
        afRDLog = i13;
        int i14 = i12 % 2;
        AFh1hSDK aFh1hSDK = aFh1aSDK.AFInAppEventParameterName;
        if (aFh1hSDK == null) {
            return null;
        }
        AFh1eSDK aFh1eSDK = aFh1hSDK.AFInAppEventParameterName;
        int i15 = i13 + 7;
        f7710i = i15 % 128;
        int i16 = i15 % 2;
        return aFh1eSDK;
    }

    private final AFd1sSDK valueOf() {
        AFd1sSDK aFd1sSDK;
        int i10 = f7710i + 45;
        afRDLog = i10 % 128;
        if (i10 % 2 != 0) {
            aFd1sSDK = (AFd1sSDK) this.values.getValue();
        } else {
            aFd1sSDK = (AFd1sSDK) this.values.getValue();
            int i11 = 31 / 0;
        }
        int i12 = f7710i + 59;
        afRDLog = i12 % 128;
        if ((i12 % 2 == 0 ? (char) 11 : (char) 4) != 11) {
            return aFd1sSDK;
        }
        throw null;
    }

    public static final void values(AFd1bSDK aFd1bSDK) {
        int i10 = f7710i + 35;
        afRDLog = i10 % 128;
        if ((i10 % 2 == 0 ? (char) 0 : '\\') != 0) {
            Intrinsics.checkNotNullParameter(aFd1bSDK, "");
            aFd1bSDK.v();
        } else {
            Intrinsics.checkNotNullParameter(aFd1bSDK, "");
            aFd1bSDK.v();
            throw null;
        }
    }

    @Override // com.appsflyer.internal.AFd1aSDK
    public final void AFKeystoreWrapper(AFd1aSDK.AFa1zSDK aFa1zSDK) {
        int i10 = afRDLog + 115;
        f7710i = i10 % 128;
        if (i10 % 2 == 0) {
            this.registerClient = aFa1zSDK;
            AFLogger().execute(new androidx.activity.n(this, 7));
            int i11 = afRDLog + 23;
            f7710i = i11 % 128;
            int i12 = i11 % 2;
            return;
        }
        this.registerClient = aFa1zSDK;
        AFLogger().execute(new n1.g(this, 11));
        throw null;
    }

    private final Map<String, String> valueOf(AFh1eSDK aFh1eSDK) {
        Object[] objArr = new Object[1];
        a("\u0085\u0084\u0083\u0082\u0081", null, null, 127 - View.resolveSizeAndState(0, 0, 0), objArr);
        AFd1sSDK valueOf = valueOf();
        Map<String, String> f10 = l0.f(new Pair(((String) objArr[0]).intern(), Build.BRAND), new Pair("model", Build.MODEL), new Pair("app_id", valueOf().valueOf.AFKeystoreWrapper.getPackageName()), new Pair("p_ex", new AFb1cSDK().AFKeystoreWrapper()), new Pair("api", String.valueOf(Build.VERSION.SDK_INT)), new Pair("sdk", this.unregisterClient), new Pair("uid", AFb1jSDK.AFInAppEventType(valueOf.valueOf, valueOf.values)), new Pair("exc_config", aFh1eSDK.AFInAppEventType()));
        int i10 = afRDLog + 65;
        f7710i = i10 % 128;
        if (i10 % 2 == 0) {
            return f10;
        }
        throw null;
    }

    @Override // com.appsflyer.internal.AFd1aSDK
    public final void AFInAppEventParameterName() {
        int i10 = afRDLog + 23;
        f7710i = i10 % 128;
        int i11 = i10 % 2;
        AFLogger().execute(new f(this, 2));
        int i12 = afRDLog + 83;
        f7710i = i12 % 128;
        int i13 = i12 % 2;
    }

    private final void AFInAppEventParameterName(AFh1eSDK aFh1eSDK) {
        int i10 = f7710i + 25;
        afRDLog = i10 % 128;
        int i11 = i10 % 2;
        int i12 = aFh1eSDK.AFInAppEventType;
        long millis = TimeUnit.DAYS.toMillis(aFh1eSDK.values) + System.currentTimeMillis();
        AFd1pSDK unregisterClient = unregisterClient();
        unregisterClient.values("af_send_exc_to_server_window", millis);
        unregisterClient.AFInAppEventParameterName("af_send_exc_min", i12);
        int i13 = f7710i + 89;
        afRDLog = i13 % 128;
        int i14 = i13 % 2;
    }

    private final boolean values(AFh1eSDK aFh1eSDK) {
        int i10 = f7710i + 5;
        afRDLog = i10 % 128;
        int i11 = i10 % 2;
        long currentTimeMillis = System.currentTimeMillis();
        long AFInAppEventParameterName = unregisterClient().AFInAppEventParameterName("af_send_exc_to_server_window", -1L);
        if ((aFh1eSDK.valueOf < TimeUnit.MILLISECONDS.toSeconds(currentTimeMillis) ? (char) 19 : (char) 20) == 19) {
            int i12 = afRDLog + 55;
            f7710i = i12 % 128;
            int i13 = i12 % 2;
            return false;
        }
        if (AFInAppEventParameterName != -1) {
            int i14 = afRDLog + 103;
            f7710i = i14 % 128;
            int i15 = i14 % 2;
            if ((AFInAppEventParameterName < currentTimeMillis ? 'R' : '0') == '0') {
                int valueOf = unregisterClient().valueOf("af_send_exc_min", -1);
                if (valueOf != -1) {
                    if (AFKeystoreWrapper().valueOf() >= valueOf) {
                        return AFInAppEventType(aFh1eSDK);
                    }
                }
                int i16 = f7710i + 19;
                afRDLog = i16 % 128;
                if (i16 % 2 != 0) {
                    return false;
                }
                throw null;
            }
        }
        return false;
    }

    @Override // com.appsflyer.internal.AFd1aSDK
    public final void AFInAppEventType() {
        int i10 = afRDLog + 71;
        f7710i = i10 % 128;
        int i11 = i10 % 2;
        AFLogger().execute(new androidx.activity.l(this, 12));
        int i12 = afRDLog + 53;
        f7710i = i12 % 128;
        int i13 = i12 % 2;
    }

    public static final void AFInAppEventType(AFd1bSDK aFd1bSDK) {
        int i10 = f7710i + 1;
        afRDLog = i10 % 128;
        int i11 = i10 % 2;
        Intrinsics.checkNotNullParameter(aFd1bSDK, "");
        aFd1bSDK.i();
        int i12 = f7710i + 55;
        afRDLog = i12 % 128;
        if ((i12 % 2 == 0 ? (char) 11 : (char) 23) != 11) {
        } else {
            throw null;
        }
    }

    public static final void AFKeystoreWrapper(AFd1bSDK aFd1bSDK) {
        int i10 = afRDLog + 87;
        f7710i = i10 % 128;
        int i11 = i10 % 2;
        Intrinsics.checkNotNullParameter(aFd1bSDK, "");
        aFd1bSDK.afInfoLog();
        int i12 = f7710i + 89;
        afRDLog = i12 % 128;
        if (!(i12 % 2 == 0)) {
        } else {
            throw null;
        }
    }

    private final boolean AFInAppEventType(AFh1eSDK aFh1eSDK) {
        new AFe1xSDK();
        String str = this.unregisterClient;
        String str2 = aFh1eSDK.AFKeystoreWrapper;
        Intrinsics.checkNotNullExpressionValue(str2, "");
        boolean valueOf = AFe1xSDK.valueOf(str, str2);
        int i10 = afRDLog + 87;
        f7710i = i10 % 128;
        if (i10 % 2 != 0) {
            throw null;
        }
        return valueOf;
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0050, code lost:
    
        if (r8 == (-1)) goto L50;
     */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x0053, code lost:
    
        r1 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x0054, code lost:
    
        if (r1 == false) goto L59;
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x0056, code lost:
    
        r0 = com.appsflyer.internal.AFd1bSDK.afRDLog + 7;
        com.appsflyer.internal.AFd1bSDK.f7710i = r0 % 128;
        r0 = r0 % 2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x0064, code lost:
    
        if (r8 >= r6) goto L55;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x0066, code lost:
    
        r0 = 'E';
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x006a, code lost:
    
        if (r0 == 'E') goto L59;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0070, code lost:
    
        return AFInAppEventType(r15);
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0068, code lost:
    
        r0 = 19;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0071, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x004d, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x004b, code lost:
    
        if (r15.valueOf < java.util.concurrent.TimeUnit.MILLISECONDS.toSeconds(r6)) goto L46;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x0030, code lost:
    
        if ((r15.valueOf < java.util.concurrent.TimeUnit.MILLISECONDS.toSeconds(r6)) != false) goto L46;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final boolean AFKeystoreWrapper(AFh1eSDK aFh1eSDK) {
        long currentTimeMillis;
        long AFInAppEventParameterName;
        int i10 = f7710i + 123;
        afRDLog = i10 % 128;
        boolean z10 = true;
        if (i10 % 2 == 0) {
            currentTimeMillis = System.currentTimeMillis();
            AFInAppEventParameterName = unregisterClient().AFInAppEventParameterName("af_send_exc_to_server_window", -1L);
            int i11 = 97 / 0;
        } else {
            currentTimeMillis = System.currentTimeMillis();
            AFInAppEventParameterName = unregisterClient().AFInAppEventParameterName("af_send_exc_to_server_window", -1L);
        }
    }

    private static Map<String, Object> valueOf(Map<String, ? extends Object> map, List<AFd1jSDK> list) {
        int i10 = f7710i + 19;
        afRDLog = i10 % 128;
        if ((i10 % 2 != 0 ? ']' : (char) 19) != ']') {
            Pair[] pairArr = new Pair[2];
            pairArr[1] = new Pair("deviceInfo", map);
            pairArr[1] = new Pair("excs", AFe1zSDK.AFInAppEventParameterName(list));
            return l0.f(pairArr);
        }
        return l0.f(new Pair("deviceInfo", map), new Pair("excs", AFe1zSDK.AFInAppEventParameterName(list)));
    }

    private final void valueOf(String str, String str2) {
        int i10 = afRDLog + 75;
        f7710i = i10 % 128;
        int i11 = i10 % 2;
        byte[] bytes = str.getBytes(Charsets.UTF_8);
        Intrinsics.checkNotNullExpressionValue(bytes, "");
        registerClient().AFInAppEventType(bytes, k0.b(new Pair("Authorization", AFb1mSDK.AFInAppEventParameterName(str, str2))), 2000);
        int i12 = f7710i + 21;
        afRDLog = i12 % 128;
        int i13 = i12 % 2;
    }
}
