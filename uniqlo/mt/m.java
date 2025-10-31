package mt;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: ForwardingSink.kt */
/* loaded from: classes2.dex */
public abstract class m implements b0 {

    /* renamed from: a, reason: collision with root package name */
    @NotNull
    public final b0 f23749a;

    public m(@NotNull b0 delegate) {
        Intrinsics.checkNotNullParameter(delegate, "delegate");
        this.f23749a = delegate;
    }

    @Override // mt.b0
    public void A(@NotNull g source, long j10) {
        Intrinsics.checkNotNullParameter(source, "source");
        this.f23749a.A(source, j10);
    }

    @Override // mt.b0, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.f23749a.close();
    }

    @Override // mt.b0
    @NotNull
    public final e0 e() {
        return this.f23749a.e();
    }

    @Override // mt.b0, java.io.Flushable
    public void flush() {
        this.f23749a.flush();
    }

    @NotNull
    public final String toString() {
        return getClass().getSimpleName() + '(' + this.f23749a + ')';
    }
}
