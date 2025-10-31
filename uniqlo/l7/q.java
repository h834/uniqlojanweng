package l7;

import an.i2;
import an.o1;
import android.webkit.WebView;
import com.fastretailing.data.product.entity.local.ProductCache;
import com.fastretailing.data.product.entity.local.ProductCacheCursor;
import com.fastretailing.data.product.entity.local.ProductColorCache;
import io.objectbox.query.QueryBuilder;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.Pair;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import r8.k0;
import r8.l0;
import r8.o0;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes.dex */
public final /* synthetic */ class q implements yq.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f22306a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f22307b;

    public /* synthetic */ q(Object obj, int i10) {
        this.f22306a = i10;
        this.f22307b = obj;
    }

    @Override // yq.a
    public final void run() {
        int i10 = this.f22306a;
        Object obj = this.f22307b;
        switch (i10) {
            case 0:
                e0 this$0 = (e0) obj;
                Intrinsics.checkNotNullParameter(this$0, "this$0");
                this$0.f22257i.c(new Pair<>(Boolean.FALSE, null));
                return;
            case 1:
                a8.i this$02 = (a8.i) obj;
                Intrinsics.checkNotNullParameter(this$02, "this$0");
                this$02.f408c.a();
                return;
            case 2:
                Function0 tmp0 = (Function0) obj;
                te.c cVar = b8.d.f6664a;
                Intrinsics.checkNotNullParameter(tmp0, "$tmp0");
                tmp0.invoke();
                return;
            case 3:
                q8.o this$03 = (q8.o) obj;
                Intrinsics.checkNotNullParameter(this$03, "this$0");
                this$03.f28243a.v();
                this$03.f28245c.c(0);
                return;
            case 4:
                o0 this$04 = (o0) obj;
                Intrinsics.checkNotNullParameter(this$04, "this$0");
                long currentTimeMillis = System.currentTimeMillis() - 604800000;
                QueryBuilder<ProductCache> i11 = this$04.f29354a.i();
                ProductCacheCursor.a aVar = com.fastretailing.data.product.entity.local.h.f8100a;
                i11.g(currentTimeMillis);
                List<ProductCache> M = i11.a().M();
                Intrinsics.checkNotNullExpressionValue(M, "find(...)");
                List<ProductCache> list = M;
                ArrayList other = new ArrayList(zr.q.i(list));
                Iterator<T> it = list.iterator();
                while (it.hasNext()) {
                    other.add(Long.valueOf(((ProductCache) it.next()).m()));
                }
                io.objectbox.a<ProductColorCache> aVar2 = this$04.f29355b;
                QueryBuilder<ProductColorCache> i12 = aVar2.i();
                i12.f(com.fastretailing.data.product.entity.local.i.f8114d, true);
                List<ProductColorCache> M2 = i12.a().M();
                Intrinsics.checkNotNullExpressionValue(M2, "find(...)");
                List e10 = us.p.e(us.p.c(us.p.b(zr.z.o(M2), k0.f29254a), l0.f29263a));
                Intrinsics.checkNotNullParameter(e10, "<this>");
                Intrinsics.checkNotNullParameter(other, "other");
                Set Q = zr.z.Q(e10);
                zr.u.l(other, Q);
                long[] N = zr.z.N(Q);
                QueryBuilder<ProductColorCache> i13 = aVar2.i();
                i13.k(com.fastretailing.data.product.entity.local.i.f8117i, N);
                i13.a().e0();
                QueryBuilder<ProductCache> i14 = this$04.f29354a.i();
                i14.k(com.fastretailing.data.product.entity.local.h.f8103d, N);
                i14.a().e0();
                return;
            case 5:
                p9.t this$05 = (p9.t) obj;
                Intrinsics.checkNotNullParameter(this$05, "this$0");
                this$05.F.c(Boolean.FALSE);
                return;
            case 6:
                q9.g this$06 = (q9.g) obj;
                Intrinsics.checkNotNullParameter(this$06, "this$0");
                this$06.f28303w.c(Boolean.TRUE);
                String str = this$06.u;
                if (str != null) {
                    this$06.f28298q.I(str, n9.c.D_PAY);
                    return;
                } else {
                    Intrinsics.k("dPayDesignatedCode");
                    throw null;
                }
            case 7:
                u9.i0 this$07 = (u9.i0) obj;
                Intrinsics.checkNotNullParameter(this$07, "this$0");
                this$07.u();
                return;
            case 8:
                v9.d0 this$08 = (v9.d0) obj;
                Intrinsics.checkNotNullParameter(this$08, "this$0");
                this$08.u();
                return;
            case 9:
                pk.e this$09 = (pk.e) obj;
                Intrinsics.checkNotNullParameter(this$09, "this$0");
                this$09.f27555j.c(o1.f1589a);
                return;
            case 10:
                wl.e0 this$010 = (wl.e0) obj;
                Intrinsics.checkNotNullParameter(this$010, "this$0");
                this$010.E5();
                return;
            case 11:
                um.b this$011 = (um.b) obj;
                Intrinsics.checkNotNullParameter(this$011, "this$0");
                this$011.E5();
                return;
            case 12:
                zm.e this$012 = (zm.e) obj;
                Intrinsics.checkNotNullParameter(this$012, "this$0");
                this$012.f39086s = Boolean.FALSE;
                this$012.f39087t.c(Boolean.TRUE);
                return;
            default:
                i2 this$013 = (i2) obj;
                Intrinsics.checkNotNullParameter(this$013, "this$0");
                new WebView(this$013.f1519a).clearCache(true);
                return;
        }
    }
}
