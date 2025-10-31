package ir;

import ir.n;
import ir.w;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.NoSuchElementException;
import java.util.Objects;
import s7.d;

/* compiled from: SingleZipIterable.java */
/* loaded from: classes2.dex */
public final class x<T, R> extends wq.p<R> {

    /* renamed from: a, reason: collision with root package name */
    public final Iterable<? extends wq.t<? extends T>> f17542a;

    /* renamed from: b, reason: collision with root package name */
    public final yq.j<? super Object[], ? extends R> f17543b;

    /* compiled from: SingleZipIterable.java */
    /* loaded from: classes2.dex */
    public final class a implements yq.j<T, R> {
        public a() {
        }

        /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.Object[], java.lang.Object] */
        @Override // yq.j
        public final R apply(T t7) {
            R apply = x.this.f17543b.apply(new Object[]{t7});
            Objects.requireNonNull(apply, "The zipper returned a null value");
            return apply;
        }
    }

    public x(ArrayList arrayList, d.C0428d c0428d) {
        this.f17542a = arrayList;
        this.f17543b = c0428d;
    }

    @Override // wq.p
    public final void j(wq.r<? super R> rVar) {
        wq.t[] tVarArr = new wq.t[8];
        try {
            int i10 = 0;
            for (wq.t<? extends T> tVar : this.f17542a) {
                if (tVar == null) {
                    zq.c.error(new NullPointerException("One of the sources is null"), rVar);
                    return;
                }
                if (i10 == tVarArr.length) {
                    tVarArr = (wq.t[]) Arrays.copyOf(tVarArr, (i10 >> 2) + i10);
                }
                int i11 = i10 + 1;
                tVarArr[i10] = tVar;
                i10 = i11;
            }
            if (i10 == 0) {
                zq.c.error(new NoSuchElementException(), rVar);
                return;
            }
            if (i10 == 1) {
                tVarArr[0].c(new n.a(rVar, new a()));
                return;
            }
            w.b bVar = new w.b(rVar, i10, this.f17543b);
            rVar.b(bVar);
            for (int i12 = 0; i12 < i10 && !bVar.b(); i12++) {
                tVarArr[i12].c(bVar.f17538c[i12]);
            }
        } catch (Throwable th2) {
            fe.b.o(th2);
            zq.c.error(th2, rVar);
        }
    }
}
