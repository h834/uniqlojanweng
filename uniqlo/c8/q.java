package c8;

import an.o1;
import com.fastretailing.data.product.entity.local.ProductCache;
import com.fastretailing.data.product.entity.local.ProductCacheCursor;
import com.fastretailing.data.product.entity.local.ProductSkuCache;
import com.uniqlo.ja.catalogue.screen.storelist.StoreListUseCaseImpl;
import g9.h;
import io.objectbox.query.QueryBuilder;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import r8.s0;
import r8.t0;
import r8.u0;
import u9.x0;
import wl.e0;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes.dex */
public final /* synthetic */ class q implements yq.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f7267a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f7268b;

    public /* synthetic */ q(Object obj, int i10) {
        this.f7267a = i10;
        this.f7268b = obj;
    }

    @Override // yq.a
    public final void run() {
        int i10 = this.f7267a;
        Object obj = this.f7268b;
        switch (i10) {
            case 0:
                t this$0 = (t) obj;
                Intrinsics.checkNotNullParameter(this$0, "this$0");
                this$0.f7279f.b();
                this$0.h.c(this$0.f7278e.a(zr.b0.f39229a));
                return;
            case 1:
                n8.f this$02 = (n8.f) obj;
                Intrinsics.checkNotNullParameter(this$02, "this$0");
                this$02.f24290b.f24295a.m();
                return;
            case 2:
                s0 this$03 = (s0) obj;
                Intrinsics.checkNotNullParameter(this$03, "this$0");
                long currentTimeMillis = System.currentTimeMillis() - 604800000;
                QueryBuilder<ProductCache> i11 = this$03.f29391a.i();
                ProductCacheCursor.a aVar = com.fastretailing.data.product.entity.local.h.f8100a;
                i11.g(currentTimeMillis);
                List<ProductCache> M = i11.a().M();
                Intrinsics.checkNotNullExpressionValue(M, "find(...)");
                ArrayList other = new ArrayList();
                Iterator<T> it = M.iterator();
                while (it.hasNext()) {
                    other.add(Long.valueOf(((ProductCache) it.next()).m()));
                }
                io.objectbox.a<ProductSkuCache> aVar2 = this$03.f29392b;
                QueryBuilder<ProductSkuCache> i12 = aVar2.i();
                i12.f(com.fastretailing.data.product.entity.local.l.f8127e, true);
                List<ProductSkuCache> M2 = i12.a().M();
                Intrinsics.checkNotNullExpressionValue(M2, "find(...)");
                List e10 = us.p.e(us.p.c(us.p.b(zr.z.o(M2), t0.f29448a), u0.f29456a));
                Intrinsics.checkNotNullParameter(e10, "<this>");
                Intrinsics.checkNotNullParameter(other, "other");
                Set Q = zr.z.Q(e10);
                zr.u.l(other, Q);
                long[] N = zr.z.N(Q);
                QueryBuilder<ProductSkuCache> i13 = aVar2.i();
                i13.k(com.fastretailing.data.product.entity.local.l.f8130p, N);
                i13.a().e0();
                QueryBuilder<ProductCache> i14 = this$03.f29391a.i();
                i14.k(com.fastretailing.data.product.entity.local.h.f8103d, N);
                i14.a().e0();
                return;
            case 3:
                g9.h this$04 = (g9.h) obj;
                Intrinsics.checkNotNullParameter(this$04, "this$0");
                h.a aVar3 = this$04.f14694b;
                if (aVar3 != null) {
                    aVar3.a("uniqlo_pay", "uniqlo_pay_withdrawal", "withdrawal_by_customer");
                    return;
                }
                return;
            case 4:
                p9.t this$05 = (p9.t) obj;
                Intrinsics.checkNotNullParameter(this$05, "this$0");
                this$05.u();
                return;
            case 5:
                x0 this$06 = (x0) obj;
                Intrinsics.checkNotNullParameter(this$06, "this$0");
                this$06.u();
                return;
            case 6:
                gk.a this$07 = (gk.a) obj;
                Intrinsics.checkNotNullParameter(this$07, "this$0");
                this$07.E5();
                return;
            case 7:
                rk.o this$08 = (rk.o) obj;
                Intrinsics.checkNotNullParameter(this$08, "this$0");
                this$08.E5();
                return;
            case 8:
                il.b this$09 = (il.b) obj;
                Intrinsics.checkNotNullParameter(this$09, "this$0");
                this$09.f17051j.l0();
                return;
            case 9:
                e0 this$010 = (e0) obj;
                Intrinsics.checkNotNullParameter(this$010, "this$0");
                this$010.X.c(o1.f1589a);
                return;
            default:
                StoreListUseCaseImpl this$011 = (StoreListUseCaseImpl) obj;
                Pair<Double, Double> pair = StoreListUseCaseImpl.f10666y;
                Intrinsics.checkNotNullParameter(this$011, "this$0");
                this$011.E5();
                return;
        }
    }
}
