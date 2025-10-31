package po;

import android.widget.LinearLayout;
import ij.io;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes2.dex */
public final /* synthetic */ class l implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f27801a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ p f27802b;

    public /* synthetic */ l(p pVar, int i10) {
        this.f27801a = i10;
        this.f27802b = pVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i10 = this.f27801a;
        p this$0 = this.f27802b;
        switch (i10) {
            case 0:
                int i11 = p.D0;
                Intrinsics.checkNotNullParameter(this$0, "this$0");
                dm.q qVar = this$0.f27819q0;
                if (qVar != null) {
                    qVar.B.k();
                    zl.n nVar = this$0.f27820r0;
                    if (nVar != null) {
                        nVar.f38819w1.k();
                        return;
                    } else {
                        Intrinsics.k("keywordProductListViewModel");
                        throw null;
                    }
                }
                Intrinsics.k("viewModel");
                throw null;
            default:
                int i12 = p.D0;
                Intrinsics.checkNotNullParameter(this$0, "this$0");
                io ioVar = this$0.f27825w0;
                if (ioVar != null) {
                    LinearLayout productSearchListContainer = ioVar.L;
                    Intrinsics.checkNotNullExpressionValue(productSearchListContainer, "productSearchListContainer");
                    productSearchListContainer.setVisibility(0);
                    zl.n nVar2 = this$0.f27820r0;
                    if (nVar2 != null) {
                        lj.g.c(nVar2.f38820x1, true);
                        return;
                    } else {
                        Intrinsics.k("keywordProductListViewModel");
                        throw null;
                    }
                }
                Intrinsics.k("binding");
                throw null;
        }
    }
}
