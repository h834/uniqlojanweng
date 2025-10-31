package ui;

import an.o1;
import android.content.DialogInterface;
import android.os.Bundle;
import co.n;
import fo.k2;
import kotlin.jvm.internal.Intrinsics;
import rk.x0;
import wl.i1;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes2.dex */
public final /* synthetic */ class e implements DialogInterface.OnClickListener {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f32602a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f32603b;

    public /* synthetic */ e(Object obj, int i10) {
        this.f32602a = i10;
        this.f32603b = obj;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i10) {
        Object obj;
        int i11 = this.f32602a;
        Object obj2 = this.f32603b;
        hm.g gVar = null;
        switch (i11) {
            case 0:
                ((com.journeyapps.barcodescanner.b) obj2).f10549a.finish();
                return;
            case 1:
                co.n this$0 = (co.n) obj2;
                n.a aVar = co.n.f7598u0;
                Intrinsics.checkNotNullParameter(this$0, "this$0");
                dialogInterface.dismiss();
                tl.j jVar = this$0.f7606m0;
                if (jVar != null) {
                    jVar.A(true);
                    wi.a b9 = lj.o.b(this$0);
                    if (b9 != null) {
                        b9.f34280n.d(b9.f34271d);
                    }
                    x0 x0Var = this$0.f7607n0;
                    if (x0Var != null) {
                        x0Var.f29885e.c(o1.f1589a);
                        return;
                    } else {
                        Intrinsics.k("scanActionMenuViewModel");
                        throw null;
                    }
                }
                Intrinsics.k("viewModel");
                throw null;
            default:
                k2 this$02 = (k2) obj2;
                int i12 = k2.f14142x0;
                Intrinsics.checkNotNullParameter(this$02, "this$0");
                i1 i1Var = this$02.f14144w0;
                if (i1Var != null) {
                    Bundle bundle = this$02.f3302i;
                    if (bundle != null) {
                        obj = bundle.getSerializable("reportReviewItem");
                    } else {
                        obj = null;
                    }
                    if (obj instanceof hm.g) {
                        gVar = (hm.g) obj;
                    }
                    if (gVar != null) {
                        i1Var.K(gVar, gm.a.REPORT_ABUSE);
                        return;
                    }
                    throw new IllegalStateException("Required value was null.".toString());
                }
                Intrinsics.k("productViewModel");
                throw null;
        }
    }
}
