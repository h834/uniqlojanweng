package ug;

import com.google.firebase.perf.util.k;
import java.io.IOException;
import java.io.OutputStream;
import yg.h;

/* compiled from: InstrHttpOutputStream.java */
/* loaded from: classes2.dex */
public final class b extends OutputStream {

    /* renamed from: a, reason: collision with root package name */
    public final OutputStream f32571a;

    /* renamed from: b, reason: collision with root package name */
    public final k f32572b;

    /* renamed from: c, reason: collision with root package name */
    public final sg.c f32573c;

    /* renamed from: d, reason: collision with root package name */
    public long f32574d = -1;

    public b(OutputStream outputStream, sg.c cVar, k kVar) {
        this.f32571a = outputStream;
        this.f32573c = cVar;
        this.f32572b = kVar;
    }

    @Override // java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        long j10 = this.f32574d;
        sg.c cVar = this.f32573c;
        if (j10 != -1) {
            cVar.f(j10);
        }
        k kVar = this.f32572b;
        long a10 = kVar.a();
        h.b bVar = cVar.f30804d;
        bVar.s();
        yg.h.M((yg.h) bVar.f10483b, a10);
        try {
            this.f32571a.close();
        } catch (IOException e10) {
            a0.a.s(kVar, cVar, cVar);
            throw e10;
        }
    }

    @Override // java.io.OutputStream, java.io.Flushable
    public final void flush() {
        try {
            this.f32571a.flush();
        } catch (IOException e10) {
            long a10 = this.f32572b.a();
            sg.c cVar = this.f32573c;
            cVar.o(a10);
            h.c(cVar);
            throw e10;
        }
    }

    @Override // java.io.OutputStream
    public final void write(int i10) {
        sg.c cVar = this.f32573c;
        try {
            this.f32571a.write(i10);
            long j10 = this.f32574d + 1;
            this.f32574d = j10;
            cVar.f(j10);
        } catch (IOException e10) {
            a0.a.s(this.f32572b, cVar, cVar);
            throw e10;
        }
    }

    @Override // java.io.OutputStream
    public final void write(byte[] bArr) {
        sg.c cVar = this.f32573c;
        try {
            this.f32571a.write(bArr);
            long length = this.f32574d + bArr.length;
            this.f32574d = length;
            cVar.f(length);
        } catch (IOException e10) {
            a0.a.s(this.f32572b, cVar, cVar);
            throw e10;
        }
    }

    @Override // java.io.OutputStream
    public final void write(byte[] bArr, int i10, int i11) {
        sg.c cVar = this.f32573c;
        try {
            this.f32571a.write(bArr, i10, i11);
            long j10 = this.f32574d + i11;
            this.f32574d = j10;
            cVar.f(j10);
        } catch (IOException e10) {
            a0.a.s(this.f32572b, cVar, cVar);
            throw e10;
        }
    }
}
