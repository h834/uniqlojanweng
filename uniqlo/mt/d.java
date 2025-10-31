package mt;

import java.io.IOException;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: AsyncTimeout.kt */
/* loaded from: classes2.dex */
public final class d implements b0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ c f23732a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ b0 f23733b;

    public d(c0 c0Var, v vVar) {
        this.f23732a = c0Var;
        this.f23733b = vVar;
    }

    @Override // mt.b0
    public final void A(@NotNull g source, long j10) {
        Intrinsics.checkNotNullParameter(source, "source");
        b.b(source.f23741b, 0L, j10);
        while (true) {
            long j11 = 0;
            if (j10 > 0) {
                y yVar = source.f23740a;
                Intrinsics.c(yVar);
                while (true) {
                    if (j11 >= 65536) {
                        break;
                    }
                    j11 += yVar.f23778c - yVar.f23777b;
                    if (j11 >= j10) {
                        j11 = j10;
                        break;
                    } else {
                        yVar = yVar.f23781f;
                        Intrinsics.c(yVar);
                    }
                }
                b0 b0Var = this.f23733b;
                c cVar = this.f23732a;
                cVar.h();
                try {
                    b0Var.A(source, j11);
                    Unit unit = Unit.f21786a;
                    if (!cVar.i()) {
                        j10 -= j11;
                    } else {
                        throw cVar.j(null);
                    }
                } catch (IOException e10) {
                    if (!cVar.i()) {
                        throw e10;
                    }
                    throw cVar.j(e10);
                } finally {
                    cVar.i();
                }
            } else {
                return;
            }
        }
    }

    @Override // mt.b0, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        b0 b0Var = this.f23733b;
        c cVar = this.f23732a;
        cVar.h();
        try {
            b0Var.close();
            Unit unit = Unit.f21786a;
            if (!cVar.i()) {
            } else {
                throw cVar.j(null);
            }
        } catch (IOException e10) {
            if (!cVar.i()) {
                throw e10;
            }
            throw cVar.j(e10);
        } finally {
            cVar.i();
        }
    }

    @Override // mt.b0
    public final e0 e() {
        return this.f23732a;
    }

    @Override // mt.b0, java.io.Flushable
    public final void flush() {
        b0 b0Var = this.f23733b;
        c cVar = this.f23732a;
        cVar.h();
        try {
            b0Var.flush();
            Unit unit = Unit.f21786a;
            if (!cVar.i()) {
            } else {
                throw cVar.j(null);
            }
        } catch (IOException e10) {
            if (!cVar.i()) {
                throw e10;
            }
            throw cVar.j(e10);
        } finally {
            cVar.i();
        }
    }

    @NotNull
    public final String toString() {
        return "AsyncTimeout.sink(" + this.f23733b + ')';
    }
}
