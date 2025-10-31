package i2;

import ag.i;
import ag.n0;
import ag.o0;
import ag.q0;
import androidx.media3.common.PlaybackException;
import com.fastretailing.data.product.entity.local.ProductCache;
import com.fastretailing.data.product.entity.local.ProductSkuCache;
import com.google.android.gms.tasks.OnSuccessListener;
import d2.j;
import h2.t0;
import io.objectbox.relation.ToMany;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import ma.a;
import qf.a;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes.dex */
public final /* synthetic */ class e implements j.a, wp.b, a.InterfaceC0310a, fq.a, fq.c {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f16796a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f16797b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f16798c;

    public /* synthetic */ e(int i10, Object obj, Object obj2) {
        this.f16796a = i10;
        this.f16797b = obj;
        this.f16798c = obj2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v11, types: [zr.b0] */
    /* JADX WARN: Type inference failed for: r0v12, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r0v3 */
    /* JADX WARN: Type inference failed for: r0v4 */
    /* JADX WARN: Type inference failed for: r0v5 */
    @Override // wp.b
    public final boolean a(Object obj) {
        ?? r02;
        boolean z10;
        List l1ids = (List) this.f16797b;
        List l2ids = (List) this.f16798c;
        ProductCache productCache = (ProductCache) obj;
        Intrinsics.checkNotNullParameter(l1ids, "$l1ids");
        Intrinsics.checkNotNullParameter(l2ids, "$l2ids");
        if (!l1ids.contains(productCache.o())) {
            return true;
        }
        ToMany<ProductSkuCache> toMany = productCache.skus;
        if (toMany != null) {
            r02 = new ArrayList(zr.q.i(toMany));
            Iterator<ProductSkuCache> it = toMany.iterator();
            while (it.hasNext()) {
                r02.add(it.next().i());
            }
        } else {
            r02 = 0;
        }
        if (r02 == 0) {
            r02 = zr.b0.f39229a;
        }
        Iterable iterable = (Iterable) r02;
        if (!(iterable instanceof Collection) || !((Collection) iterable).isEmpty()) {
            Iterator it2 = iterable.iterator();
            while (it2.hasNext()) {
                if (l2ids.contains((String) it2.next())) {
                    z10 = true;
                    break;
                }
            }
        }
        z10 = false;
        if (!z10) {
            return true;
        }
        return false;
    }

    @Override // fq.c, ba.g
    public final Object apply(Object obj) {
        o0 o0Var = (o0) this.f16797b;
        eg.n nVar = (eg.n) this.f16798c;
        n0 n0Var = (n0) obj;
        o0 o0Var2 = q0.f942d;
        n0.a N = n0.N(n0Var);
        N.s();
        n0.H((n0) N.f10483b);
        long L = n0Var.L() + 1;
        N.s();
        n0.G((n0) N.f10483b, L);
        n0 q10 = N.q();
        o0.a J = o0.J(o0Var);
        String b9 = nVar.b();
        b9.getClass();
        J.s();
        o0.G((o0) J.f10483b).put(b9, q10);
        return J.q();
    }

    @Override // ma.a.InterfaceC0310a
    public final Object execute() {
        ka.h hVar = (ka.h) this.f16797b;
        return hVar.f20769c.G((ea.s) this.f16798c);
    }

    @Override // d2.j.a
    public final void invoke(Object obj) {
        switch (this.f16796a) {
            case 0:
                ((b) obj).getClass();
                return;
            case 1:
                ((b) obj).getClass();
                return;
            default:
                ((b) obj).h((PlaybackException) this.f16798c);
                return;
        }
    }

    @Override // fq.a
    public final void run() {
        ag.m mVar = (ag.m) this.f16797b;
        eg.a aVar = (eg.a) this.f16798c;
        final ag.g0 g0Var = mVar.f926f;
        g0Var.getClass();
        final eg.i iVar = mVar.h;
        if (!iVar.f12938b.f12926c) {
            g0Var.f884c.getId().addOnSuccessListener(g0Var.f888g, new OnSuccessListener() { // from class: ag.d0
                @Override // com.google.android.gms.tasks.OnSuccessListener
                public final void onSuccess(Object obj) {
                    g0 g0Var2 = g0.this;
                    g0Var2.getClass();
                    qf.j jVar = qf.j.CLICK_EVENT_TYPE;
                    a.b a10 = g0Var2.a(iVar, (String) obj);
                    a10.s();
                    qf.a.H((qf.a) a10.f10483b, jVar);
                    ((a1.g) g0Var2.f882a).d(a10.q().p());
                }
            });
            g0Var.c(iVar, "fiam_action", true);
        }
        ag.i iVar2 = g0Var.f887f;
        for (i.a aVar2 : iVar2.f893b.values()) {
            aVar2.getClass();
            iVar2.f892a.execute(new t0(4, aVar2, iVar, aVar));
        }
    }
}
