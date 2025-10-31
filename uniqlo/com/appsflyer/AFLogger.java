package com.appsflyer;

import androidx.activity.l;
import androidx.appcompat.widget.d1;
import com.appsflyer.internal.AFg1bSDK;
import com.appsflyer.internal.AFg1cSDK;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Set;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.n;
import ms.j;
import n1.g;
import org.jetbrains.annotations.NotNull;
import yr.d;
import yr.e;
import zr.m;
import zr.u;

@Metadata
/* loaded from: classes.dex */
public final class AFLogger extends AFg1cSDK {

    @NotNull
    public static final AFLogger INSTANCE = new AFLogger();

    @NotNull
    private static final d values = e.a(AnonymousClass9.AFKeystoreWrapper);

    @NotNull
    private static final d AFInAppEventParameterName = e.a(AnonymousClass5.AFInAppEventType);

    @Metadata
    /* renamed from: com.appsflyer.AFLogger$1 */
    /* loaded from: classes.dex */
    public static final class AnonymousClass1 extends j implements Function1<AFg1cSDK, Unit> {
        private /* synthetic */ AFg1bSDK $AFInAppEventType;
        private /* synthetic */ String $valueOf;
        private /* synthetic */ boolean $values;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(AFg1bSDK aFg1bSDK, String str, boolean z10) {
            super(1);
            this.$AFInAppEventType = aFg1bSDK;
            this.$valueOf = str;
            this.$values = z10;
        }

        public final void AFInAppEventType(@NotNull AFg1cSDK aFg1cSDK) {
            Intrinsics.checkNotNullParameter(aFg1cSDK, "");
            aFg1cSDK.i(this.$AFInAppEventType, this.$valueOf, this.$values);
        }

        @Override // kotlin.jvm.functions.Function1
        public final /* synthetic */ Unit invoke(AFg1cSDK aFg1cSDK) {
            AFInAppEventType(aFg1cSDK);
            return Unit.f21786a;
        }
    }

    @Metadata
    /* renamed from: com.appsflyer.AFLogger$10 */
    /* loaded from: classes.dex */
    public static final class AnonymousClass10 extends j implements Function1<AFg1cSDK, Unit> {
        private /* synthetic */ AFg1bSDK $AFInAppEventType;
        private /* synthetic */ String $valueOf;
        private /* synthetic */ boolean $values;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass10(AFg1bSDK aFg1bSDK, String str, boolean z10) {
            super(1);
            this.$AFInAppEventType = aFg1bSDK;
            this.$valueOf = str;
            this.$values = z10;
        }

        public final void AFInAppEventType(@NotNull AFg1cSDK aFg1cSDK) {
            Intrinsics.checkNotNullParameter(aFg1cSDK, "");
            aFg1cSDK.v(this.$AFInAppEventType, this.$valueOf, this.$values);
        }

        @Override // kotlin.jvm.functions.Function1
        public final /* synthetic */ Unit invoke(AFg1cSDK aFg1cSDK) {
            AFInAppEventType(aFg1cSDK);
            return Unit.f21786a;
        }
    }

    @Metadata
    /* renamed from: com.appsflyer.AFLogger$2 */
    /* loaded from: classes.dex */
    public static final class AnonymousClass2 extends j implements Function1<AFg1cSDK, Unit> {
        private /* synthetic */ boolean $AFInAppEventParameterName;
        private /* synthetic */ AFg1bSDK $AFInAppEventType;
        private /* synthetic */ String $AFKeystoreWrapper;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(AFg1bSDK aFg1bSDK, String str, boolean z10) {
            super(1);
            this.$AFInAppEventType = aFg1bSDK;
            this.$AFKeystoreWrapper = str;
            this.$AFInAppEventParameterName = z10;
        }

        public final void AFInAppEventParameterName(@NotNull AFg1cSDK aFg1cSDK) {
            Intrinsics.checkNotNullParameter(aFg1cSDK, "");
            aFg1cSDK.d(this.$AFInAppEventType, this.$AFKeystoreWrapper, this.$AFInAppEventParameterName);
        }

        @Override // kotlin.jvm.functions.Function1
        public final /* synthetic */ Unit invoke(AFg1cSDK aFg1cSDK) {
            AFInAppEventParameterName(aFg1cSDK);
            return Unit.f21786a;
        }
    }

    @Metadata
    /* renamed from: com.appsflyer.AFLogger$3 */
    /* loaded from: classes.dex */
    public static final class AnonymousClass3 extends j implements Function1<AFg1cSDK, Unit> {
        private /* synthetic */ AFg1bSDK $AFInAppEventParameterName;
        private /* synthetic */ String $AFKeystoreWrapper;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass3(AFg1bSDK aFg1bSDK, String str) {
            super(1);
            this.$AFInAppEventParameterName = aFg1bSDK;
            this.$AFKeystoreWrapper = str;
        }

        public final void AFInAppEventParameterName(@NotNull AFg1cSDK aFg1cSDK) {
            Intrinsics.checkNotNullParameter(aFg1cSDK, "");
            aFg1cSDK.force(this.$AFInAppEventParameterName, this.$AFKeystoreWrapper);
        }

        @Override // kotlin.jvm.functions.Function1
        public final /* synthetic */ Unit invoke(AFg1cSDK aFg1cSDK) {
            AFInAppEventParameterName(aFg1cSDK);
            return Unit.f21786a;
        }
    }

    @Metadata
    /* renamed from: com.appsflyer.AFLogger$4 */
    /* loaded from: classes.dex */
    public static final class AnonymousClass4 extends j implements Function1<AFg1cSDK, Unit> {
        private /* synthetic */ String $AFInAppEventParameterName;
        private /* synthetic */ Throwable $AFInAppEventType;
        private /* synthetic */ boolean $AFKeystoreWrapper;
        private /* synthetic */ boolean $e;
        private /* synthetic */ boolean $registerClient;
        private /* synthetic */ boolean $valueOf;
        private /* synthetic */ AFg1bSDK $values;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass4(AFg1bSDK aFg1bSDK, String str, Throwable th2, boolean z10, boolean z11, boolean z12, boolean z13) {
            super(1);
            this.$values = aFg1bSDK;
            this.$AFInAppEventParameterName = str;
            this.$AFInAppEventType = th2;
            this.$AFKeystoreWrapper = z10;
            this.$valueOf = z11;
            this.$registerClient = z12;
            this.$e = z13;
        }

        public final void AFInAppEventParameterName(@NotNull AFg1cSDK aFg1cSDK) {
            Intrinsics.checkNotNullParameter(aFg1cSDK, "");
            aFg1cSDK.e(this.$values, this.$AFInAppEventParameterName, this.$AFInAppEventType, this.$AFKeystoreWrapper, this.$valueOf, this.$registerClient, this.$e);
        }

        @Override // kotlin.jvm.functions.Function1
        public final /* synthetic */ Unit invoke(AFg1cSDK aFg1cSDK) {
            AFInAppEventParameterName(aFg1cSDK);
            return Unit.f21786a;
        }
    }

    @Metadata
    /* renamed from: com.appsflyer.AFLogger$5 */
    /* loaded from: classes.dex */
    public static final class AnonymousClass5 extends j implements Function0<ExecutorService> {
        public static final AnonymousClass5 AFInAppEventType = new AnonymousClass5();

        public AnonymousClass5() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* renamed from: AFInAppEventParameterName */
        public final ExecutorService invoke() {
            return Executors.newSingleThreadExecutor();
        }
    }

    @Metadata
    /* renamed from: com.appsflyer.AFLogger$7 */
    /* loaded from: classes.dex */
    public static final class AnonymousClass7 extends j implements Function1<AFg1cSDK, Unit> {
        private /* synthetic */ boolean $AFInAppEventType;
        private /* synthetic */ AFg1bSDK $valueOf;
        private /* synthetic */ String $values;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass7(AFg1bSDK aFg1bSDK, String str, boolean z10) {
            super(1);
            this.$valueOf = aFg1bSDK;
            this.$values = str;
            this.$AFInAppEventType = z10;
        }

        public final void AFKeystoreWrapper(@NotNull AFg1cSDK aFg1cSDK) {
            Intrinsics.checkNotNullParameter(aFg1cSDK, "");
            aFg1cSDK.w(this.$valueOf, this.$values, this.$AFInAppEventType);
        }

        @Override // kotlin.jvm.functions.Function1
        public final /* synthetic */ Unit invoke(AFg1cSDK aFg1cSDK) {
            AFKeystoreWrapper(aFg1cSDK);
            return Unit.f21786a;
        }
    }

    @Metadata
    /* renamed from: com.appsflyer.AFLogger$9 */
    /* loaded from: classes.dex */
    public static final class AnonymousClass9 extends j implements Function0<Set<AFg1cSDK>> {
        public static final AnonymousClass9 AFKeystoreWrapper = new AnonymousClass9();

        public AnonymousClass9() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* renamed from: AFInAppEventParameterName */
        public final Set<AFg1cSDK> invoke() {
            return Collections.synchronizedSet(new LinkedHashSet());
        }
    }

    @Metadata
    /* loaded from: classes.dex */
    public enum LogLevel {
        NONE(0),
        ERROR(1),
        WARNING(2),
        INFO(3),
        DEBUG(4),
        VERBOSE(5);

        private final int AFInAppEventType;

        LogLevel(int i10) {
            this.AFInAppEventType = i10;
        }

        public final int getLevel() {
            return this.AFInAppEventType;
        }
    }

    private AFLogger() {
    }

    public static final void AFKeystoreWrapper(AFg1cSDK[] aFg1cSDKArr) {
        Intrinsics.checkNotNullParameter(aFg1cSDKArr, "");
        d dVar = values;
        Object value = dVar.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "");
        synchronized (((Set) value)) {
            Object value2 = dVar.getValue();
            Intrinsics.checkNotNullExpressionValue(value2, "");
            ((Set) value2).removeAll(m.n(aFg1cSDKArr));
            Unit unit = Unit.f21786a;
        }
    }

    public static final void afDebugLog(@NotNull String str, boolean z10) {
        Intrinsics.checkNotNullParameter(str, "");
        INSTANCE.d(AFg1bSDK.OTHER, str, z10);
    }

    public static final void afErrorLog(@NotNull String str, @NotNull Throwable th2, boolean z10, boolean z11, boolean z12) {
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(th2, "");
        AFg1cSDK.e$default(INSTANCE, AFg1bSDK.OTHER, str, th2, z10, z11, z12, false, 64, null);
    }

    public static final void afErrorLogForExcManagerOnly(String str, Throwable th2) {
        AFLogger aFLogger = INSTANCE;
        AFg1bSDK aFg1bSDK = AFg1bSDK.OTHER;
        if (str == null || n.k(str)) {
            str = "null";
        }
        String str2 = str;
        if (th2 == null) {
            th2 = new NullPointerException("Invoked with null Throwable");
        }
        AFg1cSDK.e$default(aFLogger, aFg1bSDK, str2, th2, false, false, true, false, 64, null);
    }

    public static final void afInfoLog(@NotNull String str, boolean z10) {
        Intrinsics.checkNotNullParameter(str, "");
        INSTANCE.i(AFg1bSDK.OTHER, str, z10);
    }

    public static final void afLogForce(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "");
        INSTANCE.force(AFg1bSDK.OTHER, str);
    }

    public static final void afRDLog(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "");
        INSTANCE.v(AFg1bSDK.OTHER, str, true);
    }

    public static final void afVerboseLog(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "");
        INSTANCE.v(AFg1bSDK.OTHER, str, false);
    }

    public static final void afWarnLog(@NotNull String str, boolean z10) {
        Intrinsics.checkNotNullParameter(str, "");
        INSTANCE.w(AFg1bSDK.OTHER, str, z10);
    }

    public static final void valueOf(AFg1cSDK[] aFg1cSDKArr) {
        Intrinsics.checkNotNullParameter(aFg1cSDKArr, "");
        d dVar = values;
        Object value = dVar.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "");
        synchronized (((Set) value)) {
            Object value2 = dVar.getValue();
            Intrinsics.checkNotNullExpressionValue(value2, "");
            u.m((Set) value2, aFg1cSDKArr);
            Unit unit = Unit.f21786a;
        }
    }

    public static final void values(Function1 function1) {
        Intrinsics.checkNotNullParameter(function1, "");
        d dVar = values;
        Object value = dVar.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "");
        synchronized (((Set) value)) {
            Object value2 = dVar.getValue();
            Intrinsics.checkNotNullExpressionValue(value2, "");
            Iterator it = ((Set) value2).iterator();
            while (it.hasNext()) {
                function1.invoke((AFg1cSDK) it.next());
            }
            Unit unit = Unit.f21786a;
        }
    }

    @Override // com.appsflyer.internal.AFg1cSDK
    public final void d(@NotNull AFg1bSDK aFg1bSDK, @NotNull String str, boolean z10) {
        Intrinsics.checkNotNullParameter(aFg1bSDK, "");
        Intrinsics.checkNotNullParameter(str, "");
        ((ExecutorService) AFInAppEventParameterName.getValue()).execute(new a(1, new AnonymousClass2(aFg1bSDK, str, z10)));
    }

    @Override // com.appsflyer.internal.AFg1cSDK
    public final void e(@NotNull AFg1bSDK aFg1bSDK, @NotNull String str, @NotNull Throwable th2, boolean z10, boolean z11, boolean z12, boolean z13) {
        Intrinsics.checkNotNullParameter(aFg1bSDK, "");
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(th2, "");
        ((ExecutorService) AFInAppEventParameterName.getValue()).execute(new g(new AnonymousClass4(aFg1bSDK, str, th2, z10, z11, z12, z13), 10));
    }

    @Override // com.appsflyer.internal.AFg1cSDK
    public final void force(@NotNull AFg1bSDK aFg1bSDK, @NotNull String str) {
        Intrinsics.checkNotNullParameter(aFg1bSDK, "");
        Intrinsics.checkNotNullParameter(str, "");
        ((ExecutorService) AFInAppEventParameterName.getValue()).execute(new a(1, new AnonymousClass3(aFg1bSDK, str)));
    }

    @Override // com.appsflyer.internal.AFg1cSDK
    public final void i(@NotNull AFg1bSDK aFg1bSDK, @NotNull String str, boolean z10) {
        Intrinsics.checkNotNullParameter(aFg1bSDK, "");
        Intrinsics.checkNotNullParameter(str, "");
        ((ExecutorService) AFInAppEventParameterName.getValue()).execute(new a(0, new AnonymousClass1(aFg1bSDK, str, z10)));
    }

    public final void registerClient(@NotNull AFg1cSDK... aFg1cSDKArr) {
        Intrinsics.checkNotNullParameter(aFg1cSDKArr, "");
        ((ExecutorService) AFInAppEventParameterName.getValue()).execute(new l(aFg1cSDKArr, 11));
    }

    public final void unregisterClient(@NotNull AFg1cSDK... aFg1cSDKArr) {
        Intrinsics.checkNotNullParameter(aFg1cSDKArr, "");
        ((ExecutorService) AFInAppEventParameterName.getValue()).execute(new g(aFg1cSDKArr, 9));
    }

    @Override // com.appsflyer.internal.AFg1cSDK
    public final void v(@NotNull AFg1bSDK aFg1bSDK, @NotNull String str, boolean z10) {
        Intrinsics.checkNotNullParameter(aFg1bSDK, "");
        Intrinsics.checkNotNullParameter(str, "");
        ((ExecutorService) AFInAppEventParameterName.getValue()).execute(new d1(new AnonymousClass10(aFg1bSDK, str, z10), 13));
    }

    @Override // com.appsflyer.internal.AFg1cSDK
    public final void w(@NotNull AFg1bSDK aFg1bSDK, @NotNull String str, boolean z10) {
        Intrinsics.checkNotNullParameter(aFg1bSDK, "");
        Intrinsics.checkNotNullParameter(str, "");
        ((ExecutorService) AFInAppEventParameterName.getValue()).execute(new a(0, new AnonymousClass7(aFg1bSDK, str, z10)));
    }

    public static final void afDebugLog(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "");
        INSTANCE.d(AFg1bSDK.OTHER, str, true);
    }

    public static final void afInfoLog(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "");
        INSTANCE.i(AFg1bSDK.OTHER, str, true);
    }

    public static final void afWarnLog(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "");
        AFg1cSDK.w$default(INSTANCE, AFg1bSDK.OTHER, str, false, 4, null);
    }

    public static final void afErrorLog(String str, Throwable th2) {
        AFLogger aFLogger = INSTANCE;
        AFg1bSDK aFg1bSDK = AFg1bSDK.OTHER;
        if (str == null || n.k(str)) {
            str = "null";
        }
        String str2 = str;
        if (th2 == null) {
            th2 = new NullPointerException("Invoked with null Throwable");
        }
        AFg1cSDK.e$default(aFLogger, aFg1bSDK, str2, th2, false, false, false, false, 120, null);
    }

    public static final void afErrorLogForExcManagerOnly(String str, Throwable th2, boolean z10) {
        AFLogger aFLogger = INSTANCE;
        AFg1bSDK aFg1bSDK = AFg1bSDK.OTHER;
        if (str == null || n.k(str)) {
            str = "null";
        }
        if (th2 == null) {
            th2 = new NullPointerException("Invoked with null Throwable");
        }
        AFg1cSDK.e$default(aFLogger, aFg1bSDK, str, th2, false, false, !z10, false, 64, null);
    }

    public static final void afErrorLog(String str, Throwable th2, boolean z10) {
        AFLogger aFLogger = INSTANCE;
        AFg1bSDK aFg1bSDK = AFg1bSDK.OTHER;
        if (str == null || n.k(str)) {
            str = "null";
        }
        String str2 = str;
        if (th2 == null) {
            th2 = new NullPointerException("Invoked with null Throwable");
        }
        AFg1cSDK.e$default(aFLogger, aFg1bSDK, str2, th2, false, z10, false, false, 104, null);
    }

    public static final void afErrorLog(String str, Throwable th2, boolean z10, boolean z11) {
        AFLogger aFLogger = INSTANCE;
        AFg1bSDK aFg1bSDK = AFg1bSDK.OTHER;
        if (str == null || n.k(str)) {
            str = "null";
        }
        String str2 = str;
        if (th2 == null) {
            th2 = new NullPointerException("Invoked with null Throwable");
        }
        AFg1cSDK.e$default(aFLogger, aFg1bSDK, str2, th2, false, z10, z11, false, 72, null);
    }
}
