package mt;

import java.io.IOException;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: AsyncTimeout.kt */
/* loaded from: classes2.dex */
public final class e implements d0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ c f23734a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ d0 f23735b;

    public e(c0 c0Var, r rVar) {
        this.f23734a = c0Var;
        this.f23735b = rVar;
    }

    @Override // mt.d0
    public final long N(@NotNull g sink, long j10) {
        Intrinsics.checkNotNullParameter(sink, "sink");
        d0 d0Var = this.f23735b;
        c cVar = this.f23734a;
        cVar.h();
        try {
            long N = d0Var.N(sink, j10);
            if (!cVar.i()) {
                return N;
            }
            throw cVar.j(null);
        } catch (IOException e10) {
            if (!cVar.i()) {
                throw e10;
            }
            throw cVar.j(e10);
        } finally {
            cVar.i();
        }
    }

    @Override // mt.d0, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        d0 d0Var = this.f23735b;
        c cVar = this.f23734a;
        cVar.h();
        try {
            d0Var.close();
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

    @Override // mt.d0
    public final e0 e() {
        return this.f23734a;
    }

    @NotNull
    public final String toString() {
        return "AsyncTimeout.source(" + this.f23735b + ')';
    }
}
