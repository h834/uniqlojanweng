package com.appsflyer.internal;

import android.content.Intent;
import android.os.Parcelable;
import com.appsflyer.AFLogger;
import java.util.ConcurrentModificationException;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import ms.z;
import org.jetbrains.annotations.NotNull;
import yr.h;

/* loaded from: classes.dex */
public final class AFj1xSDK {

    @NotNull
    final Intent valueOf;

    @Metadata
    /* renamed from: com.appsflyer.internal.AFj1xSDK$1, reason: invalid class name */
    /* loaded from: classes.dex */
    public static final class AnonymousClass1 extends ms.j implements Function0<Boolean> {
        private /* synthetic */ String $AFInAppEventType;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(String str) {
            super(0);
            this.$AFInAppEventType = str;
        }

        @Override // kotlin.jvm.functions.Function0
        @NotNull
        /* renamed from: AFInAppEventType, reason: merged with bridge method [inline-methods] */
        public final Boolean invoke() {
            return Boolean.valueOf(AFj1xSDK.this.valueOf.hasExtra(this.$AFInAppEventType));
        }
    }

    @Metadata
    /* renamed from: com.appsflyer.internal.AFj1xSDK$2, reason: invalid class name */
    /* loaded from: classes.dex */
    public static final class AnonymousClass2 extends ms.j implements Function0<Intent> {
        private /* synthetic */ long $AFInAppEventType;
        private /* synthetic */ String $AFKeystoreWrapper;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(String str, long j10) {
            super(0);
            this.$AFKeystoreWrapper = str;
            this.$AFInAppEventType = j10;
        }

        @Override // kotlin.jvm.functions.Function0
        @NotNull
        /* renamed from: values, reason: merged with bridge method [inline-methods] */
        public final Intent invoke() {
            return AFj1xSDK.this.valueOf.putExtra(this.$AFKeystoreWrapper, this.$AFInAppEventType);
        }
    }

    @Metadata
    /* renamed from: com.appsflyer.internal.AFj1xSDK$4, reason: invalid class name */
    /* loaded from: classes.dex */
    public static final class AnonymousClass4 extends ms.j implements Function0 {
        private /* synthetic */ String $valueOf;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass4(String str) {
            super(0);
            this.$valueOf = str;
        }

        @Override // kotlin.jvm.functions.Function0
        /* renamed from: AFInAppEventParameterName, reason: merged with bridge method [inline-methods] */
        public final Parcelable invoke() {
            return AFj1xSDK.this.valueOf.getParcelableExtra(this.$valueOf);
        }
    }

    @Metadata
    /* renamed from: com.appsflyer.internal.AFj1xSDK$5, reason: invalid class name */
    /* loaded from: classes.dex */
    public static final class AnonymousClass5 extends ms.j implements Function0<String> {
        private /* synthetic */ String $AFKeystoreWrapper;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass5(String str) {
            super(0);
            this.$AFKeystoreWrapper = str;
        }

        @Override // kotlin.jvm.functions.Function0
        /* renamed from: AFInAppEventType, reason: merged with bridge method [inline-methods] */
        public final String invoke() {
            return AFj1xSDK.this.valueOf.getStringExtra(this.$AFKeystoreWrapper);
        }
    }

    public AFj1xSDK(@NotNull Intent intent) {
        Intrinsics.checkNotNullParameter(intent, "");
        this.valueOf = intent;
    }

    public final boolean AFInAppEventParameterName(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "");
        AnonymousClass1 anonymousClass1 = new AnonymousClass1(str);
        StringBuilder sb2 = new StringBuilder("Error while trying to check presence of ");
        sb2.append(str);
        sb2.append(" extra from intent");
        Boolean bool = (Boolean) AFInAppEventType(anonymousClass1, sb2.toString(), Boolean.TRUE, true);
        if (bool == null) {
            return true;
        }
        return bool.booleanValue();
    }

    public final <T> T AFInAppEventType(Function0<? extends T> function0, String str, T t7, boolean z10) {
        Object obj;
        Object a10;
        synchronized (this.valueOf) {
            try {
                h.a aVar = yr.h.f37737b;
                obj = (T) function0.invoke();
            } catch (Throwable th2) {
                h.a aVar2 = yr.h.f37737b;
                obj = (T) yr.i.a(th2);
            }
            ts.b[] bVarArr = {z.a(ConcurrentModificationException.class), z.a(ArrayIndexOutOfBoundsException.class)};
            Throwable a11 = yr.h.a(obj);
            if (a11 != null) {
                try {
                } catch (Throwable th3) {
                    h.a aVar3 = yr.h.f37737b;
                    a10 = yr.i.a(th3);
                }
                if (zr.m.g(z.a(a11.getClass()), bVarArr)) {
                    if (z10) {
                        a10 = AFInAppEventType(function0, str, t7, false);
                        obj = a10;
                    } else {
                        AFLogger.afErrorLog(str, a11, false, false);
                        obj = t7;
                    }
                } else {
                    throw a11;
                }
            }
            ts.b[] bVarArr2 = {z.a(RuntimeException.class)};
            Throwable a12 = yr.h.a(obj);
            if (a12 != null) {
                try {
                } catch (Throwable th4) {
                    h.a aVar4 = yr.h.f37737b;
                    t7 = (T) yr.i.a(th4);
                }
                if (zr.m.g(z.a(a12.getClass()), bVarArr2)) {
                    AFLogger.afErrorLog(str, a12, false, false);
                    obj = t7;
                } else {
                    throw a12;
                }
            }
            yr.i.b(obj);
        }
        return (T) obj;
    }

    public final String valueOf(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "");
        AnonymousClass5 anonymousClass5 = new AnonymousClass5(str);
        StringBuilder sb2 = new StringBuilder("Error while trying to read ");
        sb2.append(str);
        sb2.append(" extra from intent");
        return (String) AFInAppEventType(anonymousClass5, sb2.toString(), null, true);
    }

    public final Intent valueOf(@NotNull String str, long j10) {
        Intrinsics.checkNotNullParameter(str, "");
        AnonymousClass2 anonymousClass2 = new AnonymousClass2(str, j10);
        StringBuilder sb2 = new StringBuilder("Error while trying to write ");
        sb2.append(str);
        sb2.append(" extra to intent");
        return (Intent) AFInAppEventType(anonymousClass2, sb2.toString(), null, true);
    }
}
