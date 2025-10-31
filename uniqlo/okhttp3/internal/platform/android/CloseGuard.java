package okhttp3.internal.platform.android;

import java.lang.reflect.Method;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: CloseGuard.kt */
@Metadata
/* loaded from: classes2.dex */
public final class CloseGuard {

    /* renamed from: d, reason: collision with root package name */
    @NotNull
    public static final Companion f26606d = new Companion(0);

    /* renamed from: a, reason: collision with root package name */
    public final Method f26607a;

    /* renamed from: b, reason: collision with root package name */
    public final Method f26608b;

    /* renamed from: c, reason: collision with root package name */
    public final Method f26609c;

    /* compiled from: CloseGuard.kt */
    @Metadata
    /* loaded from: classes2.dex */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(int i10) {
            this();
        }
    }

    public CloseGuard(Method method, Method method2, Method method3) {
        this.f26607a = method;
        this.f26608b = method2;
        this.f26609c = method3;
    }
}
