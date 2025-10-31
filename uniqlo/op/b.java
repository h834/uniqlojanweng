package op;

import aj.t;
import java.io.IOException;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;
import op.a;
import op.k;

/* compiled from: ExceptionHandlingFrameWriter.java */
/* loaded from: classes2.dex */
public final class b implements pp.c {

    /* renamed from: d, reason: collision with root package name */
    public static final Logger f26767d = Logger.getLogger(j.class.getName());

    /* renamed from: a, reason: collision with root package name */
    public final a f26768a;

    /* renamed from: b, reason: collision with root package name */
    public final pp.c f26769b;

    /* renamed from: c, reason: collision with root package name */
    public final k f26770c = new k(Level.FINE);

    /* compiled from: ExceptionHandlingFrameWriter.java */
    /* loaded from: classes2.dex */
    public interface a {
        void a(Exception exc);
    }

    public b(a aVar, a.d dVar) {
        t.t(aVar, "transportExceptionHandler");
        this.f26768a = aVar;
        this.f26769b = dVar;
    }

    @Override // pp.c
    public final void B() {
        try {
            this.f26769b.B();
        } catch (IOException e10) {
            this.f26768a.a(e10);
        }
    }

    @Override // pp.c
    public final void E(boolean z10, int i10, List list) {
        try {
            this.f26769b.E(z10, i10, list);
        } catch (IOException e10) {
            this.f26768a.a(e10);
        }
    }

    @Override // pp.c
    public final void Z(int i10, pp.a aVar) {
        this.f26770c.e(k.a.OUTBOUND, i10, aVar);
        try {
            this.f26769b.Z(i10, aVar);
        } catch (IOException e10) {
            this.f26768a.a(e10);
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        Level level;
        try {
            this.f26769b.close();
        } catch (IOException e10) {
            if (e10.getClass().equals(IOException.class)) {
                level = Level.FINE;
            } else {
                level = Level.INFO;
            }
            f26767d.log(level, "Failed closing connection", (Throwable) e10);
        }
    }

    @Override // pp.c
    public final void f(int i10, long j10) {
        this.f26770c.g(k.a.OUTBOUND, i10, j10);
        try {
            this.f26769b.f(i10, j10);
        } catch (IOException e10) {
            this.f26768a.a(e10);
        }
    }

    @Override // pp.c
    public final void flush() {
        try {
            this.f26769b.flush();
        } catch (IOException e10) {
            this.f26768a.a(e10);
        }
    }

    @Override // pp.c
    public final void g(int i10, int i11, boolean z10) {
        k kVar = this.f26770c;
        if (z10) {
            k.a aVar = k.a.OUTBOUND;
            long j10 = (4294967295L & i11) | (i10 << 32);
            if (kVar.a()) {
                kVar.f26859a.log(kVar.f26860b, aVar + " PING: ack=true bytes=" + j10);
            }
        } else {
            kVar.d(k.a.OUTBOUND, (4294967295L & i11) | (i10 << 32));
        }
        try {
            this.f26769b.g(i10, i11, z10);
        } catch (IOException e10) {
            this.f26768a.a(e10);
        }
    }

    @Override // pp.c
    public final void q(pp.i iVar) {
        k.a aVar = k.a.OUTBOUND;
        k kVar = this.f26770c;
        if (kVar.a()) {
            kVar.f26859a.log(kVar.f26860b, aVar + " SETTINGS: ack=true");
        }
        try {
            this.f26769b.q(iVar);
        } catch (IOException e10) {
            this.f26768a.a(e10);
        }
    }

    @Override // pp.c
    public final void r0(pp.i iVar) {
        this.f26770c.f(k.a.OUTBOUND, iVar);
        try {
            this.f26769b.r0(iVar);
        } catch (IOException e10) {
            this.f26768a.a(e10);
        }
    }

    @Override // pp.c
    public final void v(pp.a aVar, byte[] bArr) {
        pp.c cVar = this.f26769b;
        this.f26770c.c(k.a.OUTBOUND, 0, aVar, mt.k.n(bArr));
        try {
            cVar.v(aVar, bArr);
            cVar.flush();
        } catch (IOException e10) {
            this.f26768a.a(e10);
        }
    }

    @Override // pp.c
    public final void w(boolean z10, int i10, mt.g gVar, int i11) {
        k kVar = this.f26770c;
        k.a aVar = k.a.OUTBOUND;
        gVar.getClass();
        kVar.b(aVar, i10, gVar, i11, z10);
        try {
            this.f26769b.w(z10, i10, gVar, i11);
        } catch (IOException e10) {
            this.f26768a.a(e10);
        }
    }

    @Override // pp.c
    public final int w0() {
        return this.f26769b.w0();
    }
}
