package s7;

import an.o1;
import android.util.Log;
import com.uniqlo.ja.catalogue.screen.storelist.StoreListUseCaseImpl;
import hr.m;
import java.util.concurrent.Executor;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import p9.n;
import q8.o;
import wl.e0;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes.dex */
public final /* synthetic */ class c implements yq.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f30517a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f30518b;

    public /* synthetic */ c(Object obj, int i10) {
        this.f30517a = i10;
        this.f30518b = obj;
    }

    @Override // yq.a
    public final void run() {
        int i10 = this.f30517a;
        Object obj = this.f30518b;
        switch (i10) {
            case 0:
                d this$0 = (d) obj;
                Intrinsics.checkNotNullParameter(this$0, "this$0");
                androidx.activity.b.m(this$0.f30525g, "key_show_home_tutorial", false);
                return;
            case 1:
                h8.d this$02 = (h8.d) obj;
                Intrinsics.checkNotNullParameter(this$02, "this$0");
                Log.i(this$02.getClass().getSimpleName(), "Dispose CurrentLocationStream, so we remove locationUpdates and create new Obvervable.");
                vb.e eVar = this$02.f15627d;
                if (eVar != null) {
                    h8.b bVar = this$02.f15628e;
                    if (bVar != null) {
                        eVar.doUnregisterEventListener(com.google.android.gms.common.api.internal.k.b(bVar, vb.i.class.getSimpleName()), 2418).continueWith(new Executor() { // from class: vb.s
                            @Override // java.util.concurrent.Executor
                            public final void execute(Runnable runnable) {
                                runnable.run();
                            }
                        }, cl.c.f7501b);
                        m mVar = new m(new hr.h(new a1.g(this$02, 4)), ar.a.f6229d, new c(this$02, 1));
                        Intrinsics.checkNotNullExpressionValue(mVar, "doOnDispose(...)");
                        this$02.f15626c = mVar;
                        return;
                    }
                    Intrinsics.k("locationCallback");
                    throw null;
                }
                Intrinsics.k("locationClient");
                throw null;
            case 2:
                p8.f this$03 = (p8.f) obj;
                Intrinsics.checkNotNullParameter(this$03, "this$0");
                this$03.e().clear();
                this$03.f(this$03.e());
                return;
            case 3:
                o this$04 = (o) obj;
                Intrinsics.checkNotNullParameter(this$04, "this$0");
                this$04.f28243a.g("");
                return;
            case 4:
                n this$05 = (n) obj;
                int i11 = n.f27277m0;
                Intrinsics.checkNotNullParameter(this$05, "this$0");
                this$05.t0().G.setRefreshing(false);
                return;
            case 5:
                s9.k this$06 = (s9.k) obj;
                Intrinsics.checkNotNullParameter(this$06, "this$0");
                this$06.f30614y.s(false);
                vt.a.f33658a.a("[PaymentCardViewModel] getPaymentQrCode refreshed", new Object[0]);
                return;
            case 6:
                wj.g this$07 = (wj.g) obj;
                Intrinsics.checkNotNullParameter(this$07, "this$0");
                this$07.f34319n.c(o1.f1589a);
                return;
            case 7:
                yj.h this$08 = (yj.h) obj;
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
                this$010.E5();
                return;
            default:
                StoreListUseCaseImpl this$011 = (StoreListUseCaseImpl) obj;
                Pair<Double, Double> pair = StoreListUseCaseImpl.f10666y;
                Intrinsics.checkNotNullParameter(this$011, "this$0");
                this$011.f10679s.c(o1.f1589a);
                this$011.f10681v.c(Boolean.FALSE);
                return;
        }
    }
}
