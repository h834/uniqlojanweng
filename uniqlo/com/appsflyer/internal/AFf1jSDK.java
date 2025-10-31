package com.appsflyer.internal;

import android.adservices.measurement.MeasurementManager;
import android.content.Context;
import android.net.Uri;
import android.os.OutcomeReceiver;
import com.appsflyer.AFLogger;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import ms.y;
import org.jetbrains.annotations.NotNull;
import zr.l0;

/* loaded from: classes.dex */
public final class AFf1jSDK extends AFf1xSDK<Unit> {

    @NotNull
    private final AFd1nSDK AFLogger;

    /* renamed from: d, reason: collision with root package name */
    @NotNull
    private final AFd1sSDK f7753d;

    /* renamed from: e, reason: collision with root package name */
    @NotNull
    private final AFg1wSDK f7754e;

    @NotNull
    private final String registerClient;

    @NotNull
    private final AFg1mSDK unregisterClient;

    /* loaded from: classes.dex */
    public static final class AFa1tSDK implements OutcomeReceiver<Object, Exception> {
        private /* synthetic */ CountDownLatch AFInAppEventParameterName;
        private /* synthetic */ AFf1jSDK AFInAppEventType;
        private /* synthetic */ y<AFe1fSDK> values;

        public AFa1tSDK(y<AFe1fSDK> yVar, CountDownLatch countDownLatch, AFf1jSDK aFf1jSDK) {
            this.values = yVar;
            this.AFInAppEventParameterName = countDownLatch;
            this.AFInAppEventType = aFf1jSDK;
        }

        @Override // android.os.OutcomeReceiver
        public final /* synthetic */ void onError(Exception exc) {
            Exception exc2 = exc;
            Intrinsics.checkNotNullParameter(exc2, "");
            AFf1jSDK.values(exc2);
            this.AFInAppEventParameterName.countDown();
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [T, com.appsflyer.internal.AFe1fSDK] */
        @Override // android.os.OutcomeReceiver
        public final void onResult(@NotNull Object obj) {
            Intrinsics.checkNotNullParameter(obj, "");
            this.values.f23716a = AFe1fSDK.SUCCESS;
            this.AFInAppEventParameterName.countDown();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AFf1jSDK(@NotNull AFd1fSDK aFd1fSDK, @NotNull String str) {
        super(AFf1ySDK.REGISTER_TRIGGER, new AFf1ySDK[]{AFf1ySDK.RC_CDN, AFf1ySDK.CONVERSION}, "RegisterTrigger");
        Intrinsics.checkNotNullParameter(aFd1fSDK, "");
        Intrinsics.checkNotNullParameter(str, "");
        this.registerClient = str;
        AFd1sSDK valueOf = aFd1fSDK.valueOf();
        Intrinsics.checkNotNullExpressionValue(valueOf, "");
        this.f7753d = valueOf;
        AFd1nSDK afInfoLog = aFd1fSDK.afInfoLog();
        Intrinsics.checkNotNullExpressionValue(afInfoLog, "");
        this.AFLogger = afInfoLog;
        AFg1mSDK AFLogger = aFd1fSDK.AFLogger();
        Intrinsics.checkNotNullExpressionValue(AFLogger, "");
        this.unregisterClient = AFLogger;
        AFg1wSDK v4 = aFd1fSDK.v();
        Intrinsics.checkNotNullExpressionValue(v4, "");
        this.f7754e = v4;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [T, com.appsflyer.internal.AFe1fSDK] */
    @Override // com.appsflyer.internal.AFf1xSDK
    @NotNull
    public final AFe1fSDK AFInAppEventParameterName() {
        MeasurementManager measurementManager;
        y yVar = new y();
        yVar.f23716a = AFe1fSDK.FAILURE;
        CountDownLatch countDownLatch = new CountDownLatch(1);
        try {
            Context context = this.AFLogger.AFKeystoreWrapper;
            if (context != null && (measurementManager = (MeasurementManager) context.getSystemService(MeasurementManager.class)) != null) {
                new AFj1uSDK(this.f7753d, null, 2, null);
                Uri.Builder buildUpon = Uri.parse(AFj1uSDK.AFInAppEventParameterName()).buildUpon();
                Context context2 = this.f7753d.valueOf.AFKeystoreWrapper;
                LinkedHashMap g4 = l0.g(yr.m.a("event_name", this.registerClient), yr.m.a("app_id", this.f7753d.valueOf.AFKeystoreWrapper.getPackageName()), yr.m.a("app_version", AFb1vSDK.values(context2, context2.getPackageName())), yr.m.a("sdk_version", AFd1sSDK.AFKeystoreWrapper()), yr.m.a("api_version", AFd1sSDK.valueOf()), yr.m.a("timestamp", String.valueOf(this.unregisterClient.AFInAppEventType())), yr.m.a("request_id", AFd1sSDK.values()));
                AFd1sSDK aFd1sSDK = this.f7753d;
                String AFInAppEventType = AFb1jSDK.AFInAppEventType(aFd1sSDK.valueOf, aFd1sSDK.values);
                if (AFInAppEventType != null) {
                    g4.put("appsflyer_id", AFInAppEventType);
                }
                Long values = this.unregisterClient.values();
                if (values != null) {
                    g4.put("install_time", String.valueOf(values.longValue()));
                }
                for (Map.Entry entry : g4.entrySet()) {
                    buildUpon.appendQueryParameter((String) entry.getKey(), (String) entry.getValue());
                }
                Uri build = buildUpon.build();
                Intrinsics.checkNotNullExpressionValue(build, "");
                measurementManager.registerTrigger(build, AFd1rSDK.AFInAppEventParameterName(), new AFa1tSDK(yVar, countDownLatch, this));
            }
            countDownLatch.await(4L, TimeUnit.SECONDS);
        } catch (Throwable th2) {
            values(th2);
        }
        return (AFe1fSDK) yVar.f23716a;
    }

    @Override // com.appsflyer.internal.AFf1xSDK
    public final long valueOf() {
        return 20000L;
    }

    @Override // com.appsflyer.internal.AFf1xSDK
    public final boolean values() {
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void values(Throwable th2) {
        AFLogger aFLogger = AFLogger.INSTANCE;
        AFg1bSDK aFg1bSDK = AFg1bSDK.PRIVACY_SANDBOX;
        StringBuilder sb2 = new StringBuilder("Error occurred: ");
        sb2.append(th2.getMessage());
        aFLogger.e(aFg1bSDK, sb2.toString(), th2, false, false, true, true);
    }
}
