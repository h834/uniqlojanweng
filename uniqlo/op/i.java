package op;

import aj.t;
import com.google.common.io.BaseEncoding;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedList;
import java.util.logging.Level;
import java.util.logging.Logger;
import mp.a0;
import mp.b0;
import mp.f0;
import mp.g0;
import mp.l0;
import np.a;
import np.a3;
import np.d;
import np.e3;
import np.g3;
import np.k2;
import np.m1;
import np.t;
import np.v0;
import np.y0;
import op.q;

/* compiled from: OkHttpClientStream.java */
/* loaded from: classes2.dex */
public final class i extends np.a {

    /* renamed from: x, reason: collision with root package name */
    public static final mt.g f26813x = new mt.g();

    /* renamed from: p, reason: collision with root package name */
    public final g0<?, ?> f26814p;

    /* renamed from: q, reason: collision with root package name */
    public final String f26815q;

    /* renamed from: r, reason: collision with root package name */
    public final a3 f26816r;

    /* renamed from: s, reason: collision with root package name */
    public String f26817s;

    /* renamed from: t, reason: collision with root package name */
    public final b f26818t;
    public final a u;

    /* renamed from: v, reason: collision with root package name */
    public final io.grpc.a f26819v;

    /* renamed from: w, reason: collision with root package name */
    public boolean f26820w;

    /* compiled from: OkHttpClientStream.java */
    /* loaded from: classes2.dex */
    public class a {
        public a() {
        }

        public final void a(f0 f0Var, byte[] bArr) {
            aq.b.c();
            try {
                String str = "/" + i.this.f26814p.f23488b;
                if (bArr != null) {
                    i.this.f26820w = true;
                    str = str + "?" + BaseEncoding.f9810a.c(bArr);
                }
                synchronized (i.this.f26818t.f26823x) {
                    b.m(i.this.f26818t, f0Var, str);
                }
                aq.b.f6223a.getClass();
            } catch (Throwable th2) {
                try {
                    aq.b.f6223a.getClass();
                } catch (Throwable th3) {
                    th2.addSuppressed(th3);
                }
                throw th2;
            }
        }
    }

    /* compiled from: OkHttpClientStream.java */
    /* loaded from: classes2.dex */
    public class b extends y0 implements q.a {
        public boolean A;
        public boolean B;
        public boolean C;
        public int D;
        public int E;
        public final op.b F;
        public final q G;
        public final j H;
        public boolean I;
        public final aq.c J;
        public q.b K;
        public int L;

        /* renamed from: w, reason: collision with root package name */
        public final int f26822w;

        /* renamed from: x, reason: collision with root package name */
        public final Object f26823x;

        /* renamed from: y, reason: collision with root package name */
        public ArrayList f26824y;

        /* renamed from: z, reason: collision with root package name */
        public final mt.g f26825z;

        public b(int i10, a3 a3Var, Object obj, op.b bVar, q qVar, j jVar, int i11) {
            super(i10, a3Var, i.this.f24617a);
            this.f26825z = new mt.g();
            this.A = false;
            this.B = false;
            this.C = false;
            this.I = true;
            this.L = -1;
            t.t(obj, "lock");
            this.f26823x = obj;
            this.F = bVar;
            this.G = qVar;
            this.H = jVar;
            this.D = i11;
            this.E = i11;
            this.f26822w = i11;
            aq.b.f6223a.getClass();
            this.J = aq.a.f6221a;
        }

        public static void m(b bVar, f0 f0Var, String str) {
            boolean z10;
            boolean z11;
            i iVar = i.this;
            String str2 = iVar.f26817s;
            boolean z12 = iVar.f26820w;
            j jVar = bVar.H;
            if (jVar.B == null) {
                z10 = true;
            } else {
                z10 = false;
            }
            pp.d dVar = d.f26772a;
            t.t(f0Var, "headers");
            t.t(str, "defaultPath");
            t.t(str2, "authority");
            f0Var.a(v0.f25290i);
            f0Var.a(v0.f25291j);
            f0.b bVar2 = v0.f25292k;
            f0Var.a(bVar2);
            ArrayList arrayList = new ArrayList(f0Var.f23480b + 7);
            if (z10) {
                arrayList.add(d.f26773b);
            } else {
                arrayList.add(d.f26772a);
            }
            if (z12) {
                arrayList.add(d.f26775d);
            } else {
                arrayList.add(d.f26774c);
            }
            arrayList.add(new pp.d(pp.d.h, str2));
            arrayList.add(new pp.d(pp.d.f27900f, str));
            arrayList.add(new pp.d(bVar2.f23483a, iVar.f26815q));
            arrayList.add(d.f26776e);
            arrayList.add(d.f26777f);
            Logger logger = e3.f24788a;
            Charset charset = a0.f23469a;
            int i10 = f0Var.f23480b * 2;
            byte[][] bArr = new byte[i10];
            Object[] objArr = f0Var.f23479a;
            if (objArr instanceof byte[][]) {
                System.arraycopy(objArr, 0, bArr, 0, i10);
            } else {
                for (int i11 = 0; i11 < f0Var.f23480b; i11++) {
                    int i12 = i11 * 2;
                    bArr[i12] = (byte[]) f0Var.f23479a[i12];
                    bArr[i12 + 1] = f0Var.f(i11);
                }
            }
            int i13 = 0;
            for (int i14 = 0; i14 < i10; i14 += 2) {
                byte[] bArr2 = bArr[i14];
                byte[] bArr3 = bArr[i14 + 1];
                if (e3.a(bArr2, e3.f24789b)) {
                    bArr[i13] = bArr2;
                    bArr[i13 + 1] = a0.f23470b.c(bArr3).getBytes(wd.d.f34168a);
                } else {
                    for (byte b9 : bArr3) {
                        if (b9 < 32 || b9 > 126) {
                            z11 = false;
                            break;
                        }
                    }
                    z11 = true;
                    if (z11) {
                        bArr[i13] = bArr2;
                        bArr[i13 + 1] = bArr3;
                    } else {
                        StringBuilder o10 = a0.f.o("Metadata key=", new String(bArr2, wd.d.f34168a), ", value=");
                        o10.append(Arrays.toString(bArr3));
                        o10.append(" contains invalid ASCII characters");
                        e3.f24788a.warning(o10.toString());
                    }
                }
                i13 += 2;
            }
            if (i13 != i10) {
                bArr = (byte[][]) Arrays.copyOfRange(bArr, 0, i13);
            }
            for (int i15 = 0; i15 < bArr.length; i15 += 2) {
                mt.k n10 = mt.k.n(bArr[i15]);
                byte[] bArr4 = n10.f23746a;
                if (bArr4.length != 0 && bArr4[0] != 58) {
                    arrayList.add(new pp.d(n10, mt.k.n(bArr[i15 + 1])));
                }
            }
            bVar.f26824y = arrayList;
            l0 l0Var = jVar.f26845v;
            if (l0Var != null) {
                iVar.f26818t.j(l0Var, t.a.MISCARRIED, true, new f0());
            } else {
                if (jVar.f26838n.size() >= jVar.D) {
                    jVar.E.add(iVar);
                    if (!jVar.f26849z) {
                        jVar.f26849z = true;
                        m1 m1Var = jVar.G;
                        if (m1Var != null) {
                            m1Var.b();
                        }
                    }
                    if (iVar.f24619c) {
                        jVar.P.d(iVar, true);
                        return;
                    }
                    return;
                }
                jVar.u(iVar);
            }
        }

        public static void n(b bVar, mt.g gVar, boolean z10, boolean z11) {
            boolean z12;
            if (!bVar.C) {
                if (bVar.I) {
                    bVar.f26825z.A(gVar, (int) gVar.f23741b);
                    bVar.A |= z10;
                    bVar.B |= z11;
                    return;
                }
                if (bVar.L != -1) {
                    z12 = true;
                } else {
                    z12 = false;
                }
                aj.t.D("streamId should be set", z12);
                bVar.G.a(z10, bVar.K, gVar, z11);
            }
        }

        @Override // np.z1.b
        public final void c(boolean z10) {
            if (!this.f24634o) {
                this.H.l(this.L, null, t.a.PROCESSED, false, pp.a.CANCEL, null);
            } else {
                this.H.l(this.L, null, t.a.PROCESSED, false, null, null);
            }
            aj.t.D("status should have been reported on deframer closed", this.f24635p);
            this.f24632m = true;
            if (this.f24636q && z10) {
                i(new f0(), l0.f23507m.h("Encountered end-of-stream mid-frame"), true);
            }
            a.b.RunnableC0333a runnableC0333a = this.f24633n;
            if (runnableC0333a != null) {
                runnableC0333a.run();
                this.f24633n = null;
            }
        }

        @Override // np.z1.b
        public final void d(int i10) {
            int i11 = this.E - i10;
            this.E = i11;
            float f10 = i11;
            int i12 = this.f26822w;
            if (f10 <= i12 * 0.5f) {
                int i13 = i12 - i11;
                this.D += i13;
                this.E = i11 + i13;
                this.F.f(this.L, i13);
            }
        }

        @Override // np.z1.b
        public final void e(Throwable th2) {
            o(new f0(), l0.e(th2), true);
        }

        @Override // np.g.d
        public final void f(Runnable runnable) {
            synchronized (this.f26823x) {
                runnable.run();
            }
        }

        public final void o(f0 f0Var, l0 l0Var, boolean z10) {
            if (this.C) {
                return;
            }
            this.C = true;
            if (this.I) {
                j jVar = this.H;
                LinkedList linkedList = jVar.E;
                i iVar = i.this;
                linkedList.remove(iVar);
                jVar.p(iVar);
                this.f26824y = null;
                this.f26825z.M();
                this.I = false;
                if (f0Var == null) {
                    f0Var = new f0();
                }
                i(f0Var, l0Var, true);
                return;
            }
            this.H.l(this.L, l0Var, t.a.PROCESSED, z10, pp.a.CANCEL, f0Var);
        }

        public final void p(int i10, mt.g gVar, boolean z10) {
            long j10 = gVar.f23741b;
            int i11 = this.D - (((int) j10) + i10);
            this.D = i11;
            this.E -= i10;
            if (i11 < 0) {
                this.F.Z(this.L, pp.a.FLOW_CONTROL_ERROR);
                this.H.l(this.L, l0.f23507m.h("Received data size exceeded our receiving window size"), t.a.PROCESSED, false, null, null);
                return;
            }
            m mVar = new m(gVar);
            l0 l0Var = this.f25396r;
            boolean z11 = false;
            if (l0Var != null) {
                Charset charset = this.f25398t;
                k2.b bVar = k2.f24971a;
                aj.t.t(charset, "charset");
                int i12 = (int) gVar.f23741b;
                byte[] bArr = new byte[i12];
                mVar.W(bArr, 0, i12);
                this.f25396r = l0Var.b("DATA-----------------------------\n".concat(new String(bArr, charset)));
                mVar.close();
                if (this.f25396r.f23512b.length() > 1000 || z10) {
                    o(this.f25397s, this.f25396r, false);
                    return;
                }
                return;
            }
            if (!this.u) {
                o(new f0(), l0.f23507m.h("headers not received before payload"), false);
                return;
            }
            int i13 = (int) j10;
            try {
                if (this.f24635p) {
                    np.a.f24616i.log(Level.INFO, "Received data on closed stream");
                    mVar.close();
                } else {
                    try {
                        this.f24718a.C(mVar);
                    } catch (Throwable th2) {
                        try {
                            e(th2);
                        } catch (Throwable th3) {
                            th = th3;
                            if (z11) {
                                mVar.close();
                            }
                            throw th;
                        }
                    }
                }
                if (z10) {
                    if (i13 > 0) {
                        this.f25396r = l0.f23507m.h("Received unexpected EOS on non-empty DATA frame from server");
                    } else {
                        this.f25396r = l0.f23507m.h("Received unexpected EOS on empty DATA frame from server");
                    }
                    f0 f0Var = new f0();
                    this.f25397s = f0Var;
                    i(f0Var, this.f25396r, false);
                }
            } catch (Throwable th4) {
                th = th4;
                z11 = true;
            }
        }

        /* JADX WARN: Finally extract failed */
        public final void q(ArrayList arrayList, boolean z10) {
            l0 l10;
            StringBuilder sb2;
            l0 h;
            l0 b9;
            f0.f fVar = y0.f25395v;
            if (z10) {
                byte[][] a10 = r.a(arrayList);
                Charset charset = a0.f23469a;
                f0 f0Var = new f0(a10);
                if (this.f25396r == null && !this.u) {
                    l0 l11 = y0.l(f0Var);
                    this.f25396r = l11;
                    if (l11 != null) {
                        this.f25397s = f0Var;
                    }
                }
                l0 l0Var = this.f25396r;
                if (l0Var != null) {
                    l0 b10 = l0Var.b("trailers: " + f0Var);
                    this.f25396r = b10;
                    o(this.f25397s, b10, false);
                    return;
                }
                f0.f fVar2 = b0.f23472b;
                l0 l0Var2 = (l0) f0Var.c(fVar2);
                if (l0Var2 != null) {
                    b9 = l0Var2.h((String) f0Var.c(b0.f23471a));
                } else if (this.u) {
                    b9 = l0.f23502g.h("missing GRPC status in response");
                } else {
                    Integer num = (Integer) f0Var.c(fVar);
                    if (num != null) {
                        h = v0.f(num.intValue());
                    } else {
                        h = l0.f23507m.h("missing HTTP status code");
                    }
                    b9 = h.b("missing GRPC status, inferred error from HTTP status code");
                }
                f0Var.a(fVar);
                f0Var.a(fVar2);
                f0Var.a(b0.f23471a);
                if (this.f24635p) {
                    np.a.f24616i.log(Level.INFO, "Received trailers on closed stream:\n {1}\n {2}", new Object[]{b9, f0Var});
                    return;
                }
                for (androidx.datastore.preferences.protobuf.f fVar3 : this.h.f24657a) {
                    ((io.grpc.c) fVar3).g0(f0Var);
                }
                i(f0Var, b9, false);
                return;
            }
            byte[][] a11 = r.a(arrayList);
            Charset charset2 = a0.f23469a;
            f0 f0Var2 = new f0(a11);
            l0 l0Var3 = this.f25396r;
            if (l0Var3 != null) {
                this.f25396r = l0Var3.b("headers: " + f0Var2);
                return;
            }
            try {
                if (this.u) {
                    l10 = l0.f23507m.h("Received headers twice");
                    this.f25396r = l10;
                    sb2 = new StringBuilder("headers: ");
                } else {
                    Integer num2 = (Integer) f0Var2.c(fVar);
                    if (num2 != null && num2.intValue() >= 100 && num2.intValue() < 200) {
                        l10 = this.f25396r;
                        if (l10 != null) {
                            sb2 = new StringBuilder("headers: ");
                        } else {
                            return;
                        }
                    } else {
                        this.u = true;
                        l10 = y0.l(f0Var2);
                        this.f25396r = l10;
                        if (l10 != null) {
                            sb2 = new StringBuilder("headers: ");
                        } else {
                            f0Var2.a(fVar);
                            f0Var2.a(b0.f23472b);
                            f0Var2.a(b0.f23471a);
                            h(f0Var2);
                            l10 = this.f25396r;
                            if (l10 != null) {
                                sb2 = new StringBuilder("headers: ");
                            } else {
                                return;
                            }
                        }
                    }
                }
                sb2.append(f0Var2);
                this.f25396r = l10.b(sb2.toString());
                this.f25397s = f0Var2;
                this.f25398t = y0.k(f0Var2);
            } catch (Throwable th2) {
                l0 l0Var4 = this.f25396r;
                if (l0Var4 != null) {
                    this.f25396r = l0Var4.b("headers: " + f0Var2);
                    this.f25397s = f0Var2;
                    this.f25398t = y0.k(f0Var2);
                }
                throw th2;
            }
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public i(g0<?, ?> g0Var, f0 f0Var, op.b bVar, j jVar, q qVar, Object obj, int i10, int i11, String str, String str2, a3 a3Var, g3 g3Var, io.grpc.b bVar2, boolean z10) {
        super(r1, a3Var, g3Var, f0Var, bVar2, r6);
        boolean z11;
        a7.g gVar = new a7.g();
        if (z10 && g0Var.h) {
            z11 = true;
        } else {
            z11 = false;
        }
        this.u = new a();
        this.f26820w = false;
        this.f26816r = a3Var;
        this.f26814p = g0Var;
        this.f26817s = str;
        this.f26815q = str2;
        this.f26819v = jVar.u;
        String str3 = g0Var.f23488b;
        this.f26818t = new b(i10, a3Var, obj, bVar, qVar, jVar, i11);
    }

    @Override // np.a, np.d
    public final d.a e() {
        return this.f26818t;
    }

    @Override // np.a
    public final a f() {
        return this.u;
    }

    @Override // np.a
    /* renamed from: g */
    public final b e() {
        return this.f26818t;
    }

    @Override // np.s
    public final void m(String str) {
        aj.t.t(str, "authority");
        this.f26817s = str;
    }
}
