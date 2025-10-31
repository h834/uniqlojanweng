package fo;

import android.view.ViewTreeObserver;
import ij.mn;
import ij.un;
import ko.w;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes2.dex */
public final /* synthetic */ class o0 implements ViewTreeObserver.OnGlobalLayoutListener {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f14174a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ h1.v f14175b;

    public /* synthetic */ o0(h1.v vVar, int i10) {
        this.f14174a = i10;
        this.f14175b = vVar;
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public final void onGlobalLayout() {
        int i10 = this.f14174a;
        h1.v vVar = this.f14175b;
        switch (i10) {
            case 0:
                mn this_apply = (mn) vVar;
                int i11 = t0.f14230b1;
                Intrinsics.checkNotNullParameter(this_apply, "$this_apply");
                if (this_apply.H.D.getVisibility() == 0) {
                    this_apply.H.G.setSelected(true);
                    return;
                }
                return;
            default:
                un this_apply2 = (un) vVar;
                w.a aVar = ko.w.O0;
                Intrinsics.checkNotNullParameter(this_apply2, "$this_apply");
                if (this_apply2.D.D.getVisibility() == 0) {
                    this_apply2.D.G.setSelected(true);
                    return;
                }
                return;
        }
    }
}
