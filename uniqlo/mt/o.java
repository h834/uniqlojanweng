package mt;

import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: ForwardingTimeout.kt */
/* loaded from: classes2.dex */
public final class o extends e0 {

    /* renamed from: e, reason: collision with root package name */
    @NotNull
    public e0 f23751e;

    public o(@NotNull e0 delegate) {
        Intrinsics.checkNotNullParameter(delegate, "delegate");
        this.f23751e = delegate;
    }

    @Override // mt.e0
    @NotNull
    public final e0 a() {
        return this.f23751e.a();
    }

    @Override // mt.e0
    @NotNull
    public final e0 b() {
        return this.f23751e.b();
    }

    @Override // mt.e0
    public final long c() {
        return this.f23751e.c();
    }

    @Override // mt.e0
    @NotNull
    public final e0 d(long j10) {
        return this.f23751e.d(j10);
    }

    @Override // mt.e0
    public final boolean e() {
        return this.f23751e.e();
    }

    @Override // mt.e0
    public final void f() {
        this.f23751e.f();
    }

    @Override // mt.e0
    @NotNull
    public final e0 g(long j10, @NotNull TimeUnit unit) {
        Intrinsics.checkNotNullParameter(unit, "unit");
        return this.f23751e.g(j10, unit);
    }
}
