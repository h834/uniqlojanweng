package com.google.protobuf;

import com.google.protobuf.q;
import com.google.protobuf.u;
import com.google.protobuf.z;
import java.util.Iterator;
import java.util.Map;

/* compiled from: MessageSetSchema.java */
/* loaded from: classes2.dex */
public final class r0<T> implements c1<T> {

    /* renamed from: a, reason: collision with root package name */
    public final n0 f10475a;

    /* renamed from: b, reason: collision with root package name */
    public final h1<?, ?> f10476b;

    /* renamed from: c, reason: collision with root package name */
    public final boolean f10477c;

    /* renamed from: d, reason: collision with root package name */
    public final n<?> f10478d;

    public r0(h1<?, ?> h1Var, n<?> nVar, n0 n0Var) {
        this.f10476b = h1Var;
        this.f10477c = nVar.e(n0Var);
        this.f10478d = nVar;
        this.f10475a = n0Var;
    }

    @Override // com.google.protobuf.c1
    public final void a(T t7, T t10) {
        Class<?> cls = d1.f10343a;
        h1<?, ?> h1Var = this.f10476b;
        h1Var.o(t7, h1Var.k(h1Var.g(t7), h1Var.g(t10)));
        if (this.f10477c) {
            d1.A(this.f10478d, t7, t10);
        }
    }

    @Override // com.google.protobuf.c1
    public final void b(T t7) {
        this.f10476b.j(t7);
        this.f10478d.f(t7);
    }

    @Override // com.google.protobuf.c1
    public final boolean c(T t7) {
        return this.f10478d.c(t7).i();
    }

    @Override // com.google.protobuf.c1
    public final boolean d(T t7, T t10) {
        h1<?, ?> h1Var = this.f10476b;
        if (!h1Var.g(t7).equals(h1Var.g(t10))) {
            return false;
        }
        if (this.f10477c) {
            n<?> nVar = this.f10478d;
            return nVar.c(t7).equals(nVar.c(t10));
        }
        return true;
    }

    @Override // com.google.protobuf.c1
    public final int e(T t7) {
        f1<?, Object> f1Var;
        h1<?, ?> h1Var = this.f10476b;
        int i10 = 0;
        int i11 = h1Var.i(h1Var.g(t7)) + 0;
        if (this.f10477c) {
            q<?> c10 = this.f10478d.c(t7);
            int i12 = 0;
            while (true) {
                f1Var = c10.f10450a;
                if (i10 >= f1Var.f()) {
                    break;
                }
                i12 += q.f(f1Var.e(i10));
                i10++;
            }
            Iterator<Map.Entry<?, Object>> it = f1Var.g().iterator();
            while (it.hasNext()) {
                i12 += q.f(it.next());
            }
            return i11 + i12;
        }
        return i11;
    }

    @Override // com.google.protobuf.c1
    public final int f(T t7) {
        int hashCode = this.f10476b.g(t7).hashCode();
        if (this.f10477c) {
            return (hashCode * 53) + this.f10478d.c(t7).hashCode();
        }
        return hashCode;
    }

    @Override // com.google.protobuf.c1
    public final void g(Object obj, j jVar) {
        Iterator<Map.Entry<?, Object>> k10 = this.f10478d.c(obj).k();
        while (k10.hasNext()) {
            Map.Entry<?, Object> next = k10.next();
            q.b bVar = (q.b) next.getKey();
            if (bVar.c() == p1.MESSAGE) {
                bVar.a();
                bVar.f();
                if (next instanceof z.a) {
                    bVar.getNumber();
                    jVar.l(0, ((z.a) next).f10495a.getValue().b());
                } else {
                    bVar.getNumber();
                    jVar.l(0, next.getValue());
                }
            } else {
                throw new IllegalStateException("Found invalid MessageSet item.");
            }
        }
        h1<?, ?> h1Var = this.f10476b;
        h1Var.r(h1Var.g(obj), jVar);
    }

    @Override // com.google.protobuf.c1
    public final void h(T t7, b1 b1Var, m mVar) {
        i iVar;
        h1 h1Var = this.f10476b;
        i1 f10 = h1Var.f(t7);
        n nVar = this.f10478d;
        q<ET> d5 = nVar.d(t7);
        do {
            try {
                iVar = (i) b1Var;
                if (iVar.a() == Integer.MAX_VALUE) {
                    break;
                }
            } finally {
                h1Var.n(t7, f10);
            }
        } while (i(iVar, mVar, nVar, d5, h1Var, f10));
    }

    public final <UT, UB, ET extends q.b<ET>> boolean i(b1 b1Var, m mVar, n<ET> nVar, q<ET> qVar, h1<UT, UB> h1Var, UB ub2) {
        i iVar = (i) b1Var;
        int i10 = iVar.f10412b;
        n0 n0Var = this.f10475a;
        if (i10 != 11) {
            if ((i10 & 7) == 2) {
                u.e b9 = nVar.b(mVar, n0Var, i10 >>> 3);
                if (b9 != null) {
                    nVar.h(b9);
                    return true;
                }
                return h1Var.l(0, b1Var, ub2);
            }
            return iVar.x();
        }
        u.e eVar = null;
        g gVar = null;
        int i11 = 0;
        while (iVar.a() != Integer.MAX_VALUE) {
            int i12 = iVar.f10412b;
            if (i12 == 16) {
                iVar.w(0);
                i11 = iVar.f10411a.w();
                eVar = nVar.b(mVar, n0Var, i11);
            } else if (i12 == 26) {
                if (eVar != null) {
                    nVar.h(eVar);
                } else {
                    gVar = iVar.e();
                }
            } else if (!iVar.x()) {
                break;
            }
        }
        if (iVar.f10412b == 12) {
            if (gVar != null) {
                if (eVar != null) {
                    nVar.i(eVar);
                } else {
                    h1Var.d(ub2, i11, gVar);
                }
            }
            return true;
        }
        throw new InvalidProtocolBufferException("Protocol message end-group tag did not match expected tag.");
    }

    @Override // com.google.protobuf.c1
    public final T newInstance() {
        n0 n0Var = this.f10475a;
        if (n0Var instanceof u) {
            u uVar = (u) n0Var;
            uVar.getClass();
            return (T) ((u) uVar.w(u.f.NEW_MUTABLE_INSTANCE));
        }
        return (T) n0Var.g().r();
    }
}
