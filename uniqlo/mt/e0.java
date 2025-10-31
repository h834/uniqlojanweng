package mt;

import java.io.InterruptedIOException;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: Timeout.kt */
/* loaded from: classes2.dex */
public class e0 {

    /* renamed from: d, reason: collision with root package name */
    @NotNull
    public static final a f23736d = new a();

    /* renamed from: a, reason: collision with root package name */
    public boolean f23737a;

    /* renamed from: b, reason: collision with root package name */
    public long f23738b;

    /* renamed from: c, reason: collision with root package name */
    public long f23739c;

    @NotNull
    public e0 a() {
        this.f23737a = false;
        return this;
    }

    @NotNull
    public e0 b() {
        this.f23739c = 0L;
        return this;
    }

    public long c() {
        if (this.f23737a) {
            return this.f23738b;
        }
        throw new IllegalStateException("No deadline".toString());
    }

    @NotNull
    public e0 d(long j10) {
        this.f23737a = true;
        this.f23738b = j10;
        return this;
    }

    public boolean e() {
        return this.f23737a;
    }

    public void f() {
        if (!Thread.currentThread().isInterrupted()) {
            if (this.f23737a && this.f23738b - System.nanoTime() <= 0) {
                throw new InterruptedIOException("deadline reached");
            }
            return;
        }
        throw new InterruptedIOException("interrupted");
    }

    @NotNull
    public e0 g(long j10, @NotNull TimeUnit unit) {
        boolean z10;
        Intrinsics.checkNotNullParameter(unit, "unit");
        if (j10 >= 0) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10) {
            this.f23739c = unit.toNanos(j10);
            return this;
        }
        throw new IllegalArgumentException(a0.f.g("timeout < 0: ", j10).toString());
    }

    /* compiled from: Timeout.kt */
    /* loaded from: classes2.dex */
    public static final class a extends e0 {
        @Override // mt.e0
        @NotNull
        public final e0 g(long j10, @NotNull TimeUnit unit) {
            Intrinsics.checkNotNullParameter(unit, "unit");
            return this;
        }

        @Override // mt.e0
        public final void f() {
        }

        @Override // mt.e0
        @NotNull
        public final e0 d(long j10) {
            return this;
        }
    }
}
