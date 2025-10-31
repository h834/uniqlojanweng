package com.appsflyer.internal;

import android.content.Context;
import com.appsflyer.AFLogger;
import com.appsflyer.AppsFlyerProperties;
import com.appsflyer.internal.AFb1zSDK;
import com.samsung.android.game.cloudgame.dev.sdk.CloudDevCallback;
import com.samsung.android.game.cloudgame.dev.sdk.CloudDevSdk;
import java.util.Map;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.r;
import org.jetbrains.annotations.NotNull;
import ra.a;

@Metadata
/* loaded from: classes.dex */
public final class AFf1pSDK extends AFf1xSDK<AFh1tSDK> {

    @NotNull
    public static final AFa1uSDK AFa1uSDK = new AFa1uSDK(null);

    @NotNull
    private final AFd1oSDK AFLogger;

    /* renamed from: d, reason: collision with root package name */
    @NotNull
    private final AFd1sSDK f7763d;

    /* renamed from: e, reason: collision with root package name */
    @NotNull
    private final AFh1tSDK f7764e;

    @NotNull
    private final yr.d force;

    @NotNull
    private final AFd1nSDK registerClient;

    @NotNull
    private final yr.d unregisterClient;

    @Metadata
    /* renamed from: com.appsflyer.internal.AFf1pSDK$3, reason: invalid class name */
    /* loaded from: classes.dex */
    public static final class AnonymousClass3 extends ms.j implements Function0<Long> {
        public AnonymousClass3() {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final Long invoke() {
            Long g4;
            String AFInAppEventType = AFf1pSDK.this.f7763d.AFInAppEventType("com.appsflyer.fetch_ids.timeout");
            return Long.valueOf((AFInAppEventType == null || (g4 = kotlin.text.m.g(AFInAppEventType)) == null) ? 1000L : g4.longValue());
        }
    }

    @Metadata
    /* renamed from: com.appsflyer.internal.AFf1pSDK$4, reason: invalid class name */
    /* loaded from: classes.dex */
    public static final class AnonymousClass4 extends ms.j implements Function0<Boolean> {
        public AnonymousClass4() {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final Boolean invoke() {
            return Boolean.valueOf(Boolean.parseBoolean(AFf1pSDK.this.f7763d.AFInAppEventType("com.appsflyer.enable_instant_plays")));
        }
    }

    @Metadata
    /* loaded from: classes.dex */
    public static final class AFa1uSDK {
        private AFa1uSDK() {
        }

        public /* synthetic */ AFa1uSDK(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    @Metadata
    /* loaded from: classes.dex */
    public static final class AFa1ySDK implements CloudDevCallback {
        final /* synthetic */ AFa1zSDK $fetchGaidData;
        final /* synthetic */ CountDownLatch $latch;

        public AFa1ySDK(AFa1zSDK aFa1zSDK, CountDownLatch countDownLatch) {
            this.$fetchGaidData = aFa1zSDK;
            this.$latch = countDownLatch;
        }

        public final void onError(@NotNull String reason) {
            Intrinsics.checkNotNullParameter(reason, "reason");
            AFLogger.afWarnLog("Could not fetch GAID using CloudDevSdk: " + reason);
            StringBuilder gaidError = this.$fetchGaidData.getGaidError();
            gaidError.append(reason);
            gaidError.append(" |");
            this.$latch.countDown();
        }

        public final void onSuccess(@NotNull Map<String, String> kinds) {
            Intrinsics.checkNotNullParameter(kinds, "kinds");
            AFLogger.afRDLog("CloudDevCallback received onSuccess");
            this.$fetchGaidData.setAdvertisingId(kinds.get("gaid"));
            this.$latch.countDown();
        }
    }

    @Metadata
    /* loaded from: classes.dex */
    public static final class AFa1zSDK {
        private String advertisingId;
        private boolean advertisingIdWithGps;

        @NotNull
        private final StringBuilder gaidError;
        private Boolean isLimitAdTrackingEnabled;

        public AFa1zSDK() {
            this(null, null, false, null, 15, null);
        }

        public static /* synthetic */ AFa1zSDK copy$default(AFa1zSDK aFa1zSDK, String str, Boolean bool, boolean z10, StringBuilder sb2, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                str = aFa1zSDK.advertisingId;
            }
            if ((i10 & 2) != 0) {
                bool = aFa1zSDK.isLimitAdTrackingEnabled;
            }
            if ((i10 & 4) != 0) {
                z10 = aFa1zSDK.advertisingIdWithGps;
            }
            if ((i10 & 8) != 0) {
                sb2 = aFa1zSDK.gaidError;
            }
            return aFa1zSDK.copy(str, bool, z10, sb2);
        }

        public final String component1() {
            return this.advertisingId;
        }

        public final Boolean component2() {
            return this.isLimitAdTrackingEnabled;
        }

        public final boolean component3() {
            return this.advertisingIdWithGps;
        }

        @NotNull
        public final StringBuilder component4() {
            return this.gaidError;
        }

        @NotNull
        public final AFa1zSDK copy(String str, Boolean bool, boolean z10, @NotNull StringBuilder gaidError) {
            Intrinsics.checkNotNullParameter(gaidError, "gaidError");
            return new AFa1zSDK(str, bool, z10, gaidError);
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof AFa1zSDK)) {
                return false;
            }
            AFa1zSDK aFa1zSDK = (AFa1zSDK) obj;
            if (Intrinsics.a(this.advertisingId, aFa1zSDK.advertisingId) && Intrinsics.a(this.isLimitAdTrackingEnabled, aFa1zSDK.isLimitAdTrackingEnabled) && this.advertisingIdWithGps == aFa1zSDK.advertisingIdWithGps && Intrinsics.a(this.gaidError, aFa1zSDK.gaidError)) {
                return true;
            }
            return false;
        }

        public final String getAdvertisingId() {
            return this.advertisingId;
        }

        public final boolean getAdvertisingIdWithGps() {
            return this.advertisingIdWithGps;
        }

        @NotNull
        public final StringBuilder getGaidError() {
            return this.gaidError;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public final int hashCode() {
            int hashCode;
            String str = this.advertisingId;
            int i10 = 0;
            if (str == null) {
                hashCode = 0;
            } else {
                hashCode = str.hashCode();
            }
            int i11 = hashCode * 31;
            Boolean bool = this.isLimitAdTrackingEnabled;
            if (bool != null) {
                i10 = bool.hashCode();
            }
            int i12 = (i11 + i10) * 31;
            boolean z10 = this.advertisingIdWithGps;
            int i13 = z10;
            if (z10 != 0) {
                i13 = 1;
            }
            return this.gaidError.hashCode() + ((i12 + i13) * 31);
        }

        public final Boolean isLimitAdTrackingEnabled() {
            return this.isLimitAdTrackingEnabled;
        }

        public final void setAdvertisingId(String str) {
            this.advertisingId = str;
        }

        public final void setAdvertisingIdWithGps(boolean z10) {
            this.advertisingIdWithGps = z10;
        }

        public final void setLimitAdTrackingEnabled(Boolean bool) {
            this.isLimitAdTrackingEnabled = bool;
        }

        @NotNull
        public final String toString() {
            return "AFa1zSDK(advertisingId=" + this.advertisingId + ", isLimitAdTrackingEnabled=" + this.isLimitAdTrackingEnabled + ", advertisingIdWithGps=" + this.advertisingIdWithGps + ", gaidError=" + ((Object) this.gaidError) + ')';
        }

        public AFa1zSDK(String str, Boolean bool, boolean z10, @NotNull StringBuilder gaidError) {
            Intrinsics.checkNotNullParameter(gaidError, "gaidError");
            this.advertisingId = str;
            this.isLimitAdTrackingEnabled = bool;
            this.advertisingIdWithGps = z10;
            this.gaidError = gaidError;
        }

        public /* synthetic */ AFa1zSDK(String str, Boolean bool, boolean z10, StringBuilder sb2, int i10, DefaultConstructorMarker defaultConstructorMarker) {
            this((i10 & 1) != 0 ? null : str, (i10 & 2) != 0 ? null : bool, (i10 & 4) != 0 ? false : z10, (i10 & 8) != 0 ? new StringBuilder() : sb2);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AFf1pSDK(@NotNull AFd1fSDK aFd1fSDK) {
        super(AFf1ySDK.FETCH_ADVERTISING_ID, new AFf1ySDK[0], "FetchAdvertisingIdTask");
        Intrinsics.checkNotNullParameter(aFd1fSDK, "");
        AFd1nSDK afInfoLog = aFd1fSDK.afInfoLog();
        Intrinsics.checkNotNullExpressionValue(afInfoLog, "");
        this.registerClient = afInfoLog;
        AFd1sSDK valueOf = aFd1fSDK.valueOf();
        Intrinsics.checkNotNullExpressionValue(valueOf, "");
        this.f7763d = valueOf;
        AFd1oSDK level = aFd1fSDK.getLevel();
        Intrinsics.checkNotNullExpressionValue(level, "");
        this.AFLogger = level;
        this.f7764e = new AFh1tSDK(null, null, null, null, null, null, null, null, 255, null);
        this.unregisterClient = yr.e.a(new AnonymousClass3());
        this.force = yr.e.a(new AnonymousClass4());
    }

    private static boolean AFLogger() {
        String obj;
        try {
            Class.forName("com.samsung.android.game.cloudgame.dev.sdk.CloudDevSdk");
            return true;
        } catch (Throwable th2) {
            if (th2 instanceof ClassNotFoundException) {
                obj = "CloudDevSdk not found";
            } else {
                StringBuilder sb2 = new StringBuilder("Unexpected exception while checking if running in cloud environment: ");
                sb2.append(th2.getMessage());
                obj = sb2.toString();
            }
            AFLogger.afErrorLog(obj, th2, true);
            return false;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x002d A[LOOP:0: B:2:0x0003->B:10:0x002d, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:11:0x0030 A[EDGE_INSN: B:11:0x0030->B:12:0x0030 BREAK  A[LOOP:0: B:2:0x0003->B:10:0x002d], SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final boolean afInfoLog() {
        boolean z10 = false;
        for (int i10 = 2; i10 > 0; i10--) {
            if (e() && values(i10)) {
                AFLogger.afRDLog("GAID fetched using Samsung Cloud dev SDK");
            } else if (AFKeystoreWrapper(i10)) {
                AFLogger.afRDLog("GAID fetched using GMS");
            } else {
                AFLogger.afRDLog("Failed to fetch GAID");
                z10 = false;
                if (!z10) {
                    break;
                }
            }
            z10 = true;
            if (!z10) {
            }
        }
        this.AFLogger.AFLogger = this.f7764e;
        return z10;
    }

    private final boolean e() {
        return ((Boolean) this.force.getValue()).booleanValue();
    }

    private static int valueOf(Context context) {
        try {
            return fb.e.f13684d.b(context);
        } catch (Throwable th2) {
            AFLogger.afErrorLogForExcManagerOnly("isGooglePlayServicesAvailable error", th2);
            return -1;
        }
    }

    @Override // com.appsflyer.internal.AFf1xSDK
    @NotNull
    public final AFe1fSDK AFInAppEventParameterName() {
        AFe1fSDK aFe1fSDK;
        if (this.AFLogger.AFKeystoreWrapper()) {
            AFLogger.afRDLog("QUEUE: Advertising ID collection is disabled. Skipping fetching... ");
            return AFe1fSDK.FAILURE;
        }
        long currentTimeMillis = System.currentTimeMillis();
        Boolean bool = Boolean.FALSE;
        if (zr.p.e(Boolean.valueOf(afInfoLog()), bool, bool).contains(Boolean.TRUE)) {
            aFe1fSDK = AFe1fSDK.SUCCESS;
        } else {
            aFe1fSDK = AFe1fSDK.FAILURE;
        }
        AFd1oSDK aFd1oSDK = this.AFLogger;
        AFe1mSDK aFe1mSDK = new AFe1mSDK(System.currentTimeMillis() - currentTimeMillis);
        StringBuilder sb2 = new StringBuilder("QUEUE: FetchAdvertisingIdTask: took ");
        sb2.append(aFe1mSDK.AFInAppEventParameterName);
        sb2.append("ms");
        AFLogger.afRDLog(sb2.toString());
        aFd1oSDK.values(aFe1mSDK);
        return aFe1fSDK;
    }

    @Override // com.appsflyer.internal.AFf1xSDK
    public final boolean values() {
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x005e  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0081 A[RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final boolean AFKeystoreWrapper(int i10) {
        boolean z10;
        String obj;
        AFLogger.afInfoLog("Trying to fetch GAID...");
        AFa1zSDK aFa1zSDK = new AFa1zSDK(null, null, false, null, 15, null);
        Context context = this.registerClient.AFKeystoreWrapper;
        Intrinsics.c(context);
        int valueOf = valueOf(context);
        Context context2 = this.registerClient.AFKeystoreWrapper;
        Intrinsics.c(context2);
        if (!AFInAppEventParameterName(context2, aFa1zSDK)) {
            if (AppsFlyerProperties.getInstance().getBoolean(AppsFlyerProperties.ENABLE_GPS_FALLBACK, true)) {
                Context context3 = this.registerClient.AFKeystoreWrapper;
                Intrinsics.c(context3);
                if (AFKeystoreWrapper(context3, aFa1zSDK)) {
                    z10 = true;
                    obj = aFa1zSDK.getGaidError().toString();
                    if (!(obj != null || kotlin.text.n.k(obj))) {
                        String obj2 = r.S(obj).toString();
                        StringBuilder sb2 = new StringBuilder();
                        sb2.append(valueOf);
                        sb2.append(": ");
                        sb2.append(obj2);
                        obj = sb2.toString();
                    }
                    AFKeystoreWrapper(this.f7764e, obj);
                    if (!z10) {
                        return false;
                    }
                }
            }
            z10 = false;
            obj = aFa1zSDK.getGaidError().toString();
            if (!(obj != null || kotlin.text.n.k(obj))) {
            }
            AFKeystoreWrapper(this.f7764e, obj);
            if (!z10) {
            }
        }
        AFh1tSDK aFh1tSDK = this.f7764e;
        aFh1tSDK.valueOf = aFa1zSDK.getAdvertisingId();
        aFh1tSDK.values = aFa1zSDK.isLimitAdTrackingEnabled();
        aFh1tSDK.AFKeystoreWrapper = aFa1zSDK.isLimitAdTrackingEnabled() != null ? Boolean.valueOf(!r2.booleanValue()) : null;
        aFh1tSDK.AFInAppEventParameterName = Boolean.valueOf(aFa1zSDK.getAdvertisingIdWithGps());
        aFh1tSDK.AFInAppEventType = Boolean.FALSE;
        aFh1tSDK.registerClient = Boolean.valueOf(i10 != 2);
        return true;
    }

    private final boolean values(int i10) {
        return valueOf(i10);
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x0067, code lost:
    
        if ((r0.getGaidError().length() > 0) != false) goto L14;
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x0069, code lost:
    
        AFKeystoreWrapper(r9.f7764e, r0.getGaidError().toString());
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x00bf, code lost:
    
        r2 = r0.getAdvertisingId();
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x00c3, code lost:
    
        if (r2 == null) goto L36;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x00c9, code lost:
    
        if (r2.length() != 0) goto L35;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x00cc, code lost:
    
        r2 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x00cf, code lost:
    
        if (r2 != false) goto L43;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x00d1, code lost:
    
        r2 = r9.f7764e;
        r2.valueOf = r0.getAdvertisingId();
        r0 = java.lang.Boolean.FALSE;
        r2.values = r0;
        r4 = java.lang.Boolean.TRUE;
        r2.AFKeystoreWrapper = r4;
        r2.AFInAppEventParameterName = r0;
        r2.AFInAppEventType = r4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x00e6, code lost:
    
        if (r10 == 2) goto L41;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x00e8, code lost:
    
        r1 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x00e9, code lost:
    
        r2.registerClient = java.lang.Boolean.valueOf(r1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x00ef, code lost:
    
        return true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x00f0, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x00ce, code lost:
    
        r2 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x00bc, code lost:
    
        if ((r0.getGaidError().length() > 0) != false) goto L14;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final boolean valueOf(int i10) {
        String obj;
        AFLogger.afInfoLog("Trying to fetch GAID using Samsung Cloud Dev...");
        if (AFLogger()) {
            CloudDevSdk cloudDevSdk = CloudDevSdk.INSTANCE;
            Context context = this.registerClient.AFKeystoreWrapper;
            Intrinsics.c(context);
            if (cloudDevSdk.isCloudEnvironment(context)) {
                AFa1zSDK aFa1zSDK = new AFa1zSDK(null, null, false, null, 15, null);
                CountDownLatch countDownLatch = new CountDownLatch(1);
                try {
                    CloudDevSdk cloudDevSdk2 = CloudDevSdk.INSTANCE;
                    Context context2 = this.registerClient.AFKeystoreWrapper;
                    Intrinsics.c(context2);
                    cloudDevSdk2.request(context2, zr.o.b("gaid"), new AFa1ySDK(aFa1zSDK, countDownLatch));
                    countDownLatch.await(((Number) this.unregisterClient.getValue()).longValue(), TimeUnit.MILLISECONDS);
                } catch (Throwable th2) {
                    try {
                        if (th2 instanceof InterruptedException) {
                            obj = "Fetch GAID using Samsung Cloud Dev interrupted or reached to timeout";
                        } else if (th2 instanceof ClassNotFoundException) {
                            obj = "CloudDevSdk not found";
                        } else {
                            StringBuilder sb2 = new StringBuilder("Unexpected exception while fetching GAID using Samsung Cloud Dev ");
                            sb2.append(th2.getMessage());
                            obj = sb2.toString();
                        }
                        AFLogger.afErrorLog(obj, th2, true);
                        StringBuilder gaidError = aFa1zSDK.getGaidError();
                        gaidError.append(th2.getClass().getSimpleName());
                        gaidError.append(" |");
                    } catch (Throwable th3) {
                        if (aFa1zSDK.getGaidError().length() > 0) {
                            AFKeystoreWrapper(this.f7764e, aFa1zSDK.getGaidError().toString());
                        }
                        throw th3;
                    }
                }
            }
        }
        AFLogger.afInfoLog("Not running in Samsung Cloud Environment. Try using GMS...");
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0029 A[Catch: all -> 0x004d, TryCatch #0 {all -> 0x004d, blocks: (B:3:0x0001, B:5:0x001d, B:10:0x0029, B:11:0x0032, B:16:0x0038, B:17:0x004c), top: B:2:0x0001 }] */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0036  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0038 A[Catch: all -> 0x004d, TryCatch #0 {all -> 0x004d, blocks: (B:3:0x0001, B:5:0x001d, B:10:0x0029, B:11:0x0032, B:16:0x0038, B:17:0x004c), top: B:2:0x0001 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final boolean AFInAppEventParameterName(Context context, AFa1zSDK aFa1zSDK) {
        boolean z10;
        try {
            a.C0408a a10 = ra.a.a(context);
            aFa1zSDK.setAdvertisingId(a10.f29601a);
            aFa1zSDK.setLimitAdTrackingEnabled(Boolean.valueOf(a10.f29602b));
            aFa1zSDK.setAdvertisingIdWithGps(true);
            String advertisingId = aFa1zSDK.getAdvertisingId();
            if (advertisingId != null && advertisingId.length() != 0) {
                z10 = false;
                if (z10) {
                    aFa1zSDK.getGaidError().append("emptyOrNull |");
                }
                if (Unit.f21786a == null) {
                    return true;
                }
                aFa1zSDK.getGaidError().append("gpsAdInfo-null |");
                throw new IllegalStateException("GpsAdIndo is null".toString());
            }
            z10 = true;
            if (z10) {
            }
            if (Unit.f21786a == null) {
            }
        } catch (Throwable th2) {
            StringBuilder sb2 = new StringBuilder("Google Play Services is missing ");
            sb2.append(th2.getMessage());
            AFLogger.afErrorLog(sb2.toString(), th2);
            StringBuilder gaidError = aFa1zSDK.getGaidError();
            gaidError.append(th2.getClass().getSimpleName());
            gaidError.append(" |");
            AFLogger.afInfoLog("WARNING: Google Play Services is missing.");
            return false;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0028 A[Catch: all -> 0x004b, TryCatch #0 {all -> 0x004b, blocks: (B:3:0x0002, B:5:0x001c, B:10:0x0028, B:11:0x0031, B:16:0x0036, B:17:0x004a), top: B:2:0x0002 }] */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0035  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0036 A[Catch: all -> 0x004b, TryCatch #0 {all -> 0x004b, blocks: (B:3:0x0002, B:5:0x001c, B:10:0x0028, B:11:0x0031, B:16:0x0036, B:17:0x004a), top: B:2:0x0002 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final boolean AFKeystoreWrapper(Context context, AFa1zSDK aFa1zSDK) {
        boolean z10;
        try {
            AFb1zSDK.AFa1uSDK valueOf = AFb1zSDK.valueOf(context);
            aFa1zSDK.setAdvertisingId(valueOf.valueOf);
            aFa1zSDK.setLimitAdTrackingEnabled(Boolean.valueOf(valueOf.AFInAppEventParameterName()));
            String advertisingId = aFa1zSDK.getAdvertisingId();
            if (advertisingId != null && advertisingId.length() != 0) {
                z10 = false;
                if (z10) {
                    aFa1zSDK.getGaidError().append("emptyOrNull (bypass) |");
                }
                if (Unit.f21786a == null) {
                    return true;
                }
                aFa1zSDK.getGaidError().append("gpsAdInfo-null (bypass) |");
                throw new IllegalStateException("GpsAdInfo is null (bypass)".toString());
            }
            z10 = true;
            if (z10) {
            }
            if (Unit.f21786a == null) {
            }
        } catch (Throwable th2) {
            StringBuilder sb2 = new StringBuilder("Failed to fetch GAID: ");
            sb2.append(th2.getMessage());
            AFLogger.afErrorLog(sb2.toString(), th2, true, false, false);
            StringBuilder gaidError = aFa1zSDK.getGaidError();
            gaidError.append(th2.getClass().getSimpleName());
            gaidError.append(" |");
            String localizedMessage = th2.getLocalizedMessage();
            if (localizedMessage == null) {
                localizedMessage = th2.toString();
            }
            AFLogger.afInfoLog(localizedMessage);
            return false;
        }
    }

    @Override // com.appsflyer.internal.AFf1xSDK
    public final long valueOf() {
        return ((Number) this.unregisterClient.getValue()).longValue();
    }

    private static void AFKeystoreWrapper(AFh1tSDK aFh1tSDK, String str) {
        if (str == null) {
            return;
        }
        String str2 = aFh1tSDK.AFLogger;
        if (str2 != null) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append(str2);
            sb2.append(" | ");
            sb2.append(str);
            String obj = sb2.toString();
            if (obj != null) {
                str = obj;
            }
        }
        aFh1tSDK.AFLogger = str;
    }
}
