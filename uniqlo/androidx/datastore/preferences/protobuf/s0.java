package androidx.datastore.preferences.protobuf;

import androidx.datastore.preferences.protobuf.a0;
import androidx.datastore.preferences.protobuf.s;
import androidx.datastore.preferences.protobuf.w;
import java.util.Iterator;
import java.util.Map;

/* compiled from: MessageSetSchema.java */
/* loaded from: classes.dex */
public final class s0<T> implements d1<T> {

    /* renamed from: a, reason: collision with root package name */
    public final o0 f3224a;

    /* renamed from: b, reason: collision with root package name */
    public final i1<?, ?> f3225b;

    /* renamed from: c, reason: collision with root package name */
    public final boolean f3226c;

    /* renamed from: d, reason: collision with root package name */
    public final p<?> f3227d;

    public s0(i1<?, ?> i1Var, p<?> pVar, o0 o0Var) {
        this.f3225b = i1Var;
        this.f3226c = pVar.e(o0Var);
        this.f3227d = pVar;
        this.f3224a = o0Var;
    }

    @Override // androidx.datastore.preferences.protobuf.d1
    public final void a(T t7, T t10) {
        Class<?> cls = e1.f3098a;
        i1<?, ?> i1Var = this.f3225b;
        i1Var.o(t7, i1Var.k(i1Var.g(t7), i1Var.g(t10)));
        if (this.f3226c) {
            e1.B(this.f3227d, t7, t10);
        }
    }

    @Override // androidx.datastore.preferences.protobuf.d1
    public final void b(T t7) {
        this.f3225b.j(t7);
        this.f3227d.f(t7);
    }

    @Override // androidx.datastore.preferences.protobuf.d1
    public final boolean c(T t7) {
        return this.f3227d.c(t7).i();
    }

    @Override // androidx.datastore.preferences.protobuf.d1
    public final boolean d(T t7, T t10) {
        i1<?, ?> i1Var = this.f3225b;
        if (!i1Var.g(t7).equals(i1Var.g(t10))) {
            return false;
        }
        if (this.f3226c) {
            p<?> pVar = this.f3227d;
            return pVar.c(t7).equals(pVar.c(t10));
        }
        return true;
    }

    @Override // androidx.datastore.preferences.protobuf.d1
    public final int e(T t7) {
        g1<?, Object> g1Var;
        i1<?, ?> i1Var = this.f3225b;
        int i10 = 0;
        int i11 = i1Var.i(i1Var.g(t7)) + 0;
        if (this.f3226c) {
            s<?> c10 = this.f3227d.c(t7);
            int i12 = 0;
            while (true) {
                g1Var = c10.f3219a;
                if (i10 >= g1Var.f()) {
                    break;
                }
                i12 += s.f(g1Var.e(i10));
                i10++;
            }
            Iterator<Map.Entry<?, Object>> it = g1Var.g().iterator();
            while (it.hasNext()) {
                i12 += s.f(it.next());
            }
            return i11 + i12;
        }
        return i11;
    }

    @Override // androidx.datastore.preferences.protobuf.d1
    public final int f(T t7) {
        int hashCode = this.f3225b.g(t7).hashCode();
        if (this.f3226c) {
            return (hashCode * 53) + this.f3227d.c(t7).hashCode();
        }
        return hashCode;
    }

    @Override // androidx.datastore.preferences.protobuf.d1
    public final void g(T t7, c1 c1Var, o oVar) {
        i1 i1Var = this.f3225b;
        j1 f10 = i1Var.f(t7);
        p pVar = this.f3227d;
        s<ET> d5 = pVar.d(t7);
        do {
            try {
                if (c1Var.y() == Integer.MAX_VALUE) {
                    break;
                }
            } finally {
                i1Var.n(t7, f10);
            }
        } while (i(c1Var, oVar, pVar, d5, i1Var, f10));
    }

    @Override // androidx.datastore.preferences.protobuf.d1
    public final void h(Object obj, k kVar) {
        Iterator<Map.Entry<?, Object>> k10 = this.f3227d.c(obj).k();
        while (k10.hasNext()) {
            Map.Entry<?, Object> next = k10.next();
            s.b bVar = (s.b) next.getKey();
            if (bVar.c() == q1.MESSAGE) {
                bVar.a();
                bVar.f();
                if (next instanceof a0.a) {
                    bVar.getNumber();
                    kVar.l(0, ((a0.a) next).f3078a.getValue().b());
                } else {
                    bVar.getNumber();
                    kVar.l(0, next.getValue());
                }
            } else {
                throw new IllegalStateException("Found invalid MessageSet item.");
            }
        }
        i1<?, ?> i1Var = this.f3225b;
        i1Var.r(i1Var.g(obj), kVar);
    }

    public final <UT, UB, ET extends s.b<ET>> boolean i(c1 c1Var, o oVar, p<ET> pVar, s<ET> sVar, i1<UT, UB> i1Var, UB ub2) {
        int a10 = c1Var.a();
        o0 o0Var = this.f3224a;
        if (a10 != 11) {
            if ((a10 & 7) == 2) {
                w.e b9 = pVar.b(oVar, o0Var, a10 >>> 3);
                if (b9 != null) {
                    pVar.h(b9);
                    return true;
                }
                return i1Var.l(ub2, c1Var);
            }
            return c1Var.F();
        }
        w.e eVar = null;
        int i10 = 0;
        h hVar = null;
        while (c1Var.y() != Integer.MAX_VALUE) {
            int a11 = c1Var.a();
            if (a11 == 16) {
                i10 = c1Var.m();
                eVar = pVar.b(oVar, o0Var, i10);
            } else if (a11 == 26) {
                if (eVar != null) {
                    pVar.h(eVar);
                } else {
                    hVar = c1Var.B();
                }
            } else if (!c1Var.F()) {
                break;
            }
        }
        if (c1Var.a() == 12) {
            if (hVar != null) {
                if (eVar != null) {
                    pVar.i(eVar);
                } else {
                    i1Var.d(ub2, i10, hVar);
                }
            }
            return true;
        }
        throw new InvalidProtocolBufferException("Protocol message end-group tag did not match expected tag.");
    }

    @Override // androidx.datastore.preferences.protobuf.d1
    public final T newInstance() {
        return (T) this.f3224a.g().k();
    }
}
