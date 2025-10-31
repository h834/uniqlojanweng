package gd;

import ag.x;
import an.o1;
import android.app.Activity;
import android.content.Context;
import android.view.View;
import ap.k;
import com.google.android.material.snackbar.Snackbar;
import gk.z;
import h1.l;
import ij.kg;
import ij.yg;
import kotlin.jvm.internal.Intrinsics;
import lj.i0;
import pm.r;
import pm.s;
import zo.p;
import zr.t;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes2.dex */
public final /* synthetic */ class h implements View.OnClickListener {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f14752a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f14753b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f14754c;

    public /* synthetic */ h(int i10, Object obj, Object obj2) {
        this.f14752a = i10;
        this.f14753b = obj;
        this.f14754c = obj2;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int i10 = this.f14752a;
        Object obj = this.f14754c;
        Object obj2 = this.f14753b;
        switch (i10) {
            case 0:
                Snackbar snackbar = (Snackbar) obj2;
                snackbar.getClass();
                ((View.OnClickListener) obj).onClick(view);
                snackbar.b(1);
                return;
            case 1:
                x.k(obj2);
                aj.h this$0 = (aj.h) obj;
                Intrinsics.checkNotNullParameter(this$0, "this$0");
                this$0.f1032b.getClass();
                return;
            case 2:
                View this_onClickKeyReleaseVibration = (View) obj2;
                Intrinsics.checkNotNullParameter(this_onClickKeyReleaseVibration, "$this_onClickKeyReleaseVibration");
                Intrinsics.checkNotNullParameter(this_onClickKeyReleaseVibration, "<this>");
                this_onClickKeyReleaseVibration.performHapticFeedback(8);
                ((View.OnClickListener) obj).onClick(this_onClickKeyReleaseVibration);
                return;
            case 3:
                kg viewBinding = (kg) obj2;
                p this$02 = (p) obj;
                int i11 = p.f39199f;
                Intrinsics.checkNotNullParameter(viewBinding, "$viewBinding");
                Intrinsics.checkNotNullParameter(this$02, "this$0");
                viewBinding.C.toggle();
                s sVar = this$02.f39200d;
                sVar.getClass();
                z item = this$02.f39201e;
                Intrinsics.checkNotNullParameter(item, "item");
                l<z> lVar = sVar.u;
                i0.b(item, lVar);
                if (lVar.size() > 1) {
                    t.k(lVar, new pm.z());
                }
                sVar.A.c(r.STORE_TYPE);
                sVar.y();
                sVar.x();
                return;
            default:
                k.a this$03 = (k.a) obj2;
                yg viewBinding2 = (yg) obj;
                int i12 = k.a.f6209f;
                Intrinsics.checkNotNullParameter(this$03, "this$0");
                Intrinsics.checkNotNullParameter(viewBinding2, "$viewBinding");
                um.z zVar = this$03.f6211e;
                zVar.getClass();
                qm.g storeListItem = this$03.f6210d;
                Intrinsics.checkNotNullParameter(storeListItem, "storeListItem");
                zVar.f32753p.s3(storeListItem);
                zVar.E.c(o1.f1589a);
                Context context = viewBinding2.f15082e.getContext();
                Intrinsics.d(context, "null cannot be cast to non-null type android.app.Activity");
                ((Activity) context).onBackPressed();
                return;
        }
    }
}
