package ug;

import com.google.firebase.perf.util.k;
import java.io.IOException;
import java.io.InputStream;
import yg.h;

/* compiled from: InstrHttpInputStream.java */
/* loaded from: classes2.dex */
public final class a extends InputStream {

    /* renamed from: a, reason: collision with root package name */
    public final InputStream f32565a;

    /* renamed from: b, reason: collision with root package name */
    public final sg.c f32566b;

    /* renamed from: c, reason: collision with root package name */
    public final k f32567c;

    /* renamed from: e, reason: collision with root package name */
    public long f32569e;

    /* renamed from: d, reason: collision with root package name */
    public long f32568d = -1;

    /* renamed from: f, reason: collision with root package name */
    public long f32570f = -1;

    public a(InputStream inputStream, sg.c cVar, k kVar) {
        this.f32567c = kVar;
        this.f32565a = inputStream;
        this.f32566b = cVar;
        this.f32569e = ((yg.h) cVar.f30804d.f10483b).c0();
    }

    @Override // java.io.InputStream
    public final int available() {
        try {
            return this.f32565a.available();
        } catch (IOException e10) {
            long a10 = this.f32567c.a();
            sg.c cVar = this.f32566b;
            cVar.o(a10);
            h.c(cVar);
            throw e10;
        }
    }

    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        sg.c cVar = this.f32566b;
        k kVar = this.f32567c;
        long a10 = kVar.a();
        if (this.f32570f == -1) {
            this.f32570f = a10;
        }
        try {
            this.f32565a.close();
            long j10 = this.f32568d;
            if (j10 != -1) {
                cVar.k(j10);
            }
            long j11 = this.f32569e;
            if (j11 != -1) {
                h.b bVar = cVar.f30804d;
                bVar.s();
                yg.h.N((yg.h) bVar.f10483b, j11);
            }
            cVar.o(this.f32570f);
            cVar.b();
        } catch (IOException e10) {
            a0.a.s(kVar, cVar, cVar);
            throw e10;
        }
    }

    @Override // java.io.InputStream
    public final void mark(int i10) {
        this.f32565a.mark(i10);
    }

    @Override // java.io.InputStream
    public final boolean markSupported() {
        return this.f32565a.markSupported();
    }

    @Override // java.io.InputStream
    public final int read() {
        k kVar = this.f32567c;
        sg.c cVar = this.f32566b;
        try {
            int read = this.f32565a.read();
            long a10 = kVar.a();
            if (this.f32569e == -1) {
                this.f32569e = a10;
            }
            if (read == -1 && this.f32570f == -1) {
                this.f32570f = a10;
                cVar.o(a10);
                cVar.b();
            } else {
                long j10 = this.f32568d + 1;
                this.f32568d = j10;
                cVar.k(j10);
            }
            return read;
        } catch (IOException e10) {
            a0.a.s(kVar, cVar, cVar);
            throw e10;
        }
    }

    @Override // java.io.InputStream
    public final void reset() {
        try {
            this.f32565a.reset();
        } catch (IOException e10) {
            long a10 = this.f32567c.a();
            sg.c cVar = this.f32566b;
            cVar.o(a10);
            h.c(cVar);
            throw e10;
        }
    }

    @Override // java.io.InputStream
    public final long skip(long j10) {
        k kVar = this.f32567c;
        sg.c cVar = this.f32566b;
        try {
            long skip = this.f32565a.skip(j10);
            long a10 = kVar.a();
            if (this.f32569e == -1) {
                this.f32569e = a10;
            }
            if (skip == -1 && this.f32570f == -1) {
                this.f32570f = a10;
                cVar.o(a10);
            } else {
                long j11 = this.f32568d + skip;
                this.f32568d = j11;
                cVar.k(j11);
            }
            return skip;
        } catch (IOException e10) {
            a0.a.s(kVar, cVar, cVar);
            throw e10;
        }
    }

    @Override // java.io.InputStream
    public final int read(byte[] bArr, int i10, int i11) {
        k kVar = this.f32567c;
        sg.c cVar = this.f32566b;
        try {
            int read = this.f32565a.read(bArr, i10, i11);
            long a10 = kVar.a();
            if (this.f32569e == -1) {
                this.f32569e = a10;
            }
            if (read == -1 && this.f32570f == -1) {
                this.f32570f = a10;
                cVar.o(a10);
                cVar.b();
            } else {
                long j10 = this.f32568d + read;
                this.f32568d = j10;
                cVar.k(j10);
            }
            return read;
        } catch (IOException e10) {
            a0.a.s(kVar, cVar, cVar);
            throw e10;
        }
    }

    @Override // java.io.InputStream
    public final int read(byte[] bArr) {
        k kVar = this.f32567c;
        sg.c cVar = this.f32566b;
        try {
            int read = this.f32565a.read(bArr);
            long a10 = kVar.a();
            if (this.f32569e == -1) {
                this.f32569e = a10;
            }
            if (read == -1 && this.f32570f == -1) {
                this.f32570f = a10;
                cVar.o(a10);
                cVar.b();
            } else {
                long j10 = this.f32568d + read;
                this.f32568d = j10;
                cVar.k(j10);
            }
            return read;
        } catch (IOException e10) {
            a0.a.s(kVar, cVar, cVar);
            throw e10;
        }
    }
}
