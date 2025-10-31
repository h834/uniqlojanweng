package op;

import aj.t;
import java.util.List;

/* compiled from: ForwardingFrameWriter.java */
/* loaded from: classes2.dex */
public abstract class c implements pp.c {

    /* renamed from: a, reason: collision with root package name */
    public final pp.c f26771a;

    public c(pp.c cVar) {
        t.t(cVar, "delegate");
        this.f26771a = cVar;
    }

    @Override // pp.c
    public final void B() {
        this.f26771a.B();
    }

    @Override // pp.c
    public final void E(boolean z10, int i10, List list) {
        this.f26771a.E(z10, i10, list);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        this.f26771a.close();
    }

    @Override // pp.c
    public final void f(int i10, long j10) {
        this.f26771a.f(i10, j10);
    }

    @Override // pp.c
    public final void flush() {
        this.f26771a.flush();
    }

    @Override // pp.c
    public final void r0(pp.i iVar) {
        this.f26771a.r0(iVar);
    }

    @Override // pp.c
    public final void v(pp.a aVar, byte[] bArr) {
        this.f26771a.v(aVar, bArr);
    }

    @Override // pp.c
    public final void w(boolean z10, int i10, mt.g gVar, int i11) {
        this.f26771a.w(z10, i10, gVar, i11);
    }

    @Override // pp.c
    public final int w0() {
        return this.f26771a.w0();
    }
}
