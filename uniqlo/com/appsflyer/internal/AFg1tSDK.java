package com.appsflyer.internal;

import com.appsflyer.AFLogger;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import yr.h;

@Metadata
/* loaded from: classes.dex */
public final class AFg1tSDK {

    @NotNull
    private final AFg1sSDK AFInAppEventType;

    @NotNull
    private final yr.d AFKeystoreWrapper;

    @NotNull
    private final yr.d valueOf;

    @NotNull
    private final AFd1sSDK values;

    @NotNull
    public static final AFa1tSDK AFa1tSDK = new AFa1tSDK(null);
    private static final long AFInAppEventParameterName = TimeUnit.HOURS.toSeconds(24);

    @Metadata
    /* renamed from: com.appsflyer.internal.AFg1tSDK$4, reason: invalid class name */
    /* loaded from: classes.dex */
    public static final class AnonymousClass4 extends ms.j implements Function0<Boolean> {
        public AnonymousClass4() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        @NotNull
        /* renamed from: valueOf, reason: merged with bridge method [inline-methods] */
        public final Boolean invoke() {
            return Boolean.valueOf(Boolean.parseBoolean(AFg1tSDK.this.values.AFInAppEventType("com.appsflyer.rc.staging")));
        }
    }

    @Metadata
    /* renamed from: com.appsflyer.internal.AFg1tSDK$5, reason: invalid class name */
    /* loaded from: classes.dex */
    public static final class AnonymousClass5 extends ms.j implements Function0<Boolean> {
        public AnonymousClass5() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        @NotNull
        /* renamed from: values, reason: merged with bridge method [inline-methods] */
        public final Boolean invoke() {
            return Boolean.valueOf(Boolean.parseBoolean(AFg1tSDK.this.values.AFInAppEventType("com.appsflyer.rc.sandbox")));
        }
    }

    @Metadata
    /* loaded from: classes.dex */
    public static final class AFa1tSDK {
        private AFa1tSDK() {
        }

        public /* synthetic */ AFa1tSDK(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public AFg1tSDK(@NotNull AFd1sSDK aFd1sSDK, @NotNull AFg1sSDK aFg1sSDK) {
        Intrinsics.checkNotNullParameter(aFd1sSDK, "");
        Intrinsics.checkNotNullParameter(aFg1sSDK, "");
        this.values = aFd1sSDK;
        this.AFInAppEventType = aFg1sSDK;
        this.valueOf = yr.e.a(new AnonymousClass5());
        this.AFKeystoreWrapper = yr.e.a(new AnonymousClass4());
    }

    public final boolean AFInAppEventParameterName() {
        return ((Boolean) this.AFKeystoreWrapper.getValue()).booleanValue();
    }

    public final boolean valueOf() {
        boolean z10;
        AFh1dSDK aFh1dSDK;
        AFh1aSDK aFh1aSDK = this.AFInAppEventType.AFKeystoreWrapper;
        if (aFh1aSDK == null) {
            AFg1cSDK.i$default(AFLogger.INSTANCE, AFg1bSDK.REMOTE_CONTROL, "active config is missing - fetching from CDN", false, 4, null);
            return true;
        }
        AFh1hSDK aFh1hSDK = aFh1aSDK.AFInAppEventParameterName;
        if (aFh1hSDK != null && (aFh1dSDK = aFh1hSDK.values) != null) {
            z10 = aFh1dSDK.AFInAppEventType();
        } else {
            z10 = false;
        }
        long currentTimeMillis = System.currentTimeMillis();
        AFg1sSDK aFg1sSDK = this.AFInAppEventType;
        long j10 = currentTimeMillis - aFg1sSDK.valueOf;
        long millis = TimeUnit.SECONDS.toMillis(aFg1sSDK.values);
        if (z10 || j10 > millis) {
            return true;
        }
        return false;
    }

    public final long values() {
        Object a10;
        String AFInAppEventType = this.values.AFInAppEventType("com.appsflyer.rc.cache.max-age-fallback");
        if (AFInAppEventType != null) {
            try {
                h.a aVar = yr.h.f37737b;
                a10 = Long.valueOf(Long.parseLong(AFInAppEventType));
            } catch (Throwable th2) {
                h.a aVar2 = yr.h.f37737b;
                a10 = yr.i.a(th2);
            }
            Throwable a11 = yr.h.a(a10);
            if (a11 != null) {
                StringBuilder sb2 = new StringBuilder("Can't read maxAgeFallback from Manifest: ");
                sb2.append(a11.getMessage());
                AFLogger.afErrorLog(sb2.toString(), a11);
                a10 = Long.valueOf(AFInAppEventParameterName);
            }
            return ((Number) a10).longValue();
        }
        return AFInAppEventParameterName;
    }

    public final boolean AFKeystoreWrapper() {
        return ((Boolean) this.valueOf.getValue()).booleanValue();
    }
}
