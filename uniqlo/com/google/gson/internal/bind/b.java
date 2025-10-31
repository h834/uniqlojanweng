package com.google.gson.internal.bind;

import java.io.IOException;
import java.io.Writer;
import java.util.ArrayList;
import java.util.Objects;
import jh.j;
import jh.m;
import jh.n;
import jh.o;
import jh.p;

/* compiled from: JsonTreeWriter.java */
/* loaded from: classes2.dex */
public final class b extends ph.c {

    /* renamed from: x, reason: collision with root package name */
    public static final a f10285x = new a();

    /* renamed from: y, reason: collision with root package name */
    public static final p f10286y = new p("closed");
    public final ArrayList u;

    /* renamed from: v, reason: collision with root package name */
    public String f10287v;

    /* renamed from: w, reason: collision with root package name */
    public m f10288w;

    /* compiled from: JsonTreeWriter.java */
    /* loaded from: classes2.dex */
    public class a extends Writer {
        @Override // java.io.Writer, java.io.Closeable, java.lang.AutoCloseable
        public final void close() {
            throw new AssertionError();
        }

        @Override // java.io.Writer, java.io.Flushable
        public final void flush() {
            throw new AssertionError();
        }

        @Override // java.io.Writer
        public final void write(char[] cArr, int i10, int i11) {
            throw new AssertionError();
        }
    }

    public b() {
        super(f10285x);
        this.u = new ArrayList();
        this.f10288w = n.f18056a;
    }

    @Override // ph.c
    public final void B0(Number number) {
        if (number == null) {
            K0(n.f18056a);
            return;
        }
        if (!this.f27515f) {
            double doubleValue = number.doubleValue();
            if (Double.isNaN(doubleValue) || Double.isInfinite(doubleValue)) {
                throw new IllegalArgumentException("JSON forbids NaN and infinities: " + number);
            }
        }
        K0(new p(number));
    }

    @Override // ph.c
    public final void C() {
        o oVar = new o();
        K0(oVar);
        this.u.add(oVar);
    }

    @Override // ph.c
    public final void G0(String str) {
        if (str == null) {
            K0(n.f18056a);
        } else {
            K0(new p(str));
        }
    }

    @Override // ph.c
    public final void H0(boolean z10) {
        K0(new p(Boolean.valueOf(z10)));
    }

    public final m J0() {
        return (m) this.u.get(r0.size() - 1);
    }

    public final void K0(m mVar) {
        if (this.f10287v != null) {
            mVar.getClass();
            if (!(mVar instanceof n) || this.f27518q) {
                o oVar = (o) J0();
                oVar.f18057a.put(this.f10287v, mVar);
            }
            this.f10287v = null;
            return;
        }
        if (this.u.isEmpty()) {
            this.f10288w = mVar;
            return;
        }
        m J0 = J0();
        if (J0 instanceof j) {
            j jVar = (j) J0;
            if (mVar == null) {
                jVar.getClass();
                mVar = n.f18056a;
            }
            jVar.f18055a.add(mVar);
            return;
        }
        throw new IllegalStateException();
    }

    @Override // ph.c, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        ArrayList arrayList = this.u;
        if (arrayList.isEmpty()) {
            arrayList.add(f10286y);
            return;
        }
        throw new IOException("Incomplete document");
    }

    @Override // ph.c
    public final void d0() {
        ArrayList arrayList = this.u;
        if (!arrayList.isEmpty() && this.f10287v == null) {
            if (J0() instanceof j) {
                arrayList.remove(arrayList.size() - 1);
                return;
            }
            throw new IllegalStateException();
        }
        throw new IllegalStateException();
    }

    @Override // ph.c
    public final void e0() {
        ArrayList arrayList = this.u;
        if (!arrayList.isEmpty() && this.f10287v == null) {
            if (J0() instanceof o) {
                arrayList.remove(arrayList.size() - 1);
                return;
            }
            throw new IllegalStateException();
        }
        throw new IllegalStateException();
    }

    @Override // ph.c
    public final void h() {
        j jVar = new j();
        K0(jVar);
        this.u.add(jVar);
    }

    @Override // ph.c
    public final void h0(String str) {
        Objects.requireNonNull(str, "name == null");
        if (!this.u.isEmpty() && this.f10287v == null) {
            if (J0() instanceof o) {
                this.f10287v = str;
                return;
            }
            throw new IllegalStateException();
        }
        throw new IllegalStateException();
    }

    @Override // ph.c
    public final ph.c m0() {
        K0(n.f18056a);
        return this;
    }

    @Override // ph.c
    public final void t0(double d5) {
        if (!this.f27515f && (Double.isNaN(d5) || Double.isInfinite(d5))) {
            throw new IllegalArgumentException("JSON forbids NaN and infinities: " + d5);
        }
        K0(new p(Double.valueOf(d5)));
    }

    @Override // ph.c
    public final void u0(long j10) {
        K0(new p(Long.valueOf(j10)));
    }

    @Override // ph.c
    public final void y0(Boolean bool) {
        if (bool == null) {
            K0(n.f18056a);
        } else {
            K0(new p(bool));
        }
    }

    @Override // ph.c, java.io.Flushable
    public final void flush() {
    }
}
