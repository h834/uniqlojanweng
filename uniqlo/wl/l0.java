package wl;

import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import v8.a;

/* compiled from: ProductUseCaseImpl.kt */
/* loaded from: classes2.dex */
public final class l0<T, R> implements yq.j {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ e0 f34730a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f34731b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f34732c;

    public l0(e0 e0Var, String str, String str2) {
        this.f34730a = e0Var;
        this.f34731b = str;
        this.f34732c = str2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // yq.j
    public final Object apply(Object obj) {
        a.b bVar;
        String str;
        Pair it = (Pair) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        e0 e0Var = this.f34730a;
        v8.a<am.f, jm.c, jm.b, qm.f> aVar = e0Var.f34410n;
        String str2 = this.f34731b;
        String str3 = this.f34732c;
        a.b.C0473a c0473a = a.b.Companion;
        boolean E = e0Var.f34417v.E();
        c0473a.getClass();
        if (E) {
            bVar = a.b.KILOMETERS;
        } else {
            bVar = a.b.MILES;
        }
        a.b bVar2 = bVar;
        String valueOf = String.valueOf(((Number) it.f21784a).doubleValue());
        String valueOf2 = String.valueOf(((Number) it.f21785b).doubleValue());
        String str4 = this.f34731b;
        if (str4 != null) {
            str = lj.o0.k(str4);
        } else {
            str = null;
        }
        return a.C0472a.c(aVar, str2, str2, str3, bVar2, valueOf, valueOf2, null, null, null, null, null, 1, 0, str, 2359232).o(e0Var.f14800a);
    }
}
