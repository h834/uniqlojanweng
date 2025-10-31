package f4;

import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.widget.d1;
import com.google.android.material.carousel.CarouselLayoutManager;
import jn.a;
import ko.w;
import kotlin.jvm.internal.Intrinsics;
import zl.k3;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes.dex */
public final /* synthetic */ class n implements View.OnLayoutChangeListener {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f13524a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f13525b;

    public /* synthetic */ n(Object obj, int i10) {
        this.f13524a = i10;
        this.f13525b = obj;
    }

    @Override // android.view.View.OnLayoutChangeListener
    public final void onLayoutChange(View view, int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17) {
        int i18;
        int height;
        int i19;
        int height2;
        boolean z10;
        int i20 = this.f13524a;
        int i21 = 1;
        Object obj = this.f13525b;
        switch (i20) {
            case 0:
                q qVar = (q) obj;
                androidx.media3.ui.c cVar = qVar.f13529a;
                int width = (cVar.getWidth() - cVar.getPaddingLeft()) - cVar.getPaddingRight();
                int height3 = (cVar.getHeight() - cVar.getPaddingBottom()) - cVar.getPaddingTop();
                ViewGroup viewGroup = qVar.f13531c;
                int d5 = q.d(viewGroup);
                boolean z11 = false;
                if (viewGroup != null) {
                    i18 = viewGroup.getPaddingRight() + viewGroup.getPaddingLeft();
                } else {
                    i18 = 0;
                }
                int i22 = d5 - i18;
                if (viewGroup == null) {
                    height = 0;
                } else {
                    height = viewGroup.getHeight();
                    ViewGroup.LayoutParams layoutParams = viewGroup.getLayoutParams();
                    if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
                        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                        height += marginLayoutParams.topMargin + marginLayoutParams.bottomMargin;
                    }
                }
                if (viewGroup != null) {
                    i19 = viewGroup.getPaddingBottom() + viewGroup.getPaddingTop();
                } else {
                    i19 = 0;
                }
                int i23 = height - i19;
                int max = Math.max(i22, q.d(qVar.f13538k) + q.d(qVar.f13536i));
                ViewGroup viewGroup2 = qVar.f13532d;
                if (viewGroup2 == null) {
                    height2 = 0;
                } else {
                    height2 = viewGroup2.getHeight();
                    ViewGroup.LayoutParams layoutParams2 = viewGroup2.getLayoutParams();
                    if (layoutParams2 instanceof ViewGroup.MarginLayoutParams) {
                        ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) layoutParams2;
                        height2 += marginLayoutParams2.topMargin + marginLayoutParams2.bottomMargin;
                    }
                }
                int i24 = (height2 * 2) + i23;
                if (width > max && height3 > i24) {
                    z10 = false;
                } else {
                    z10 = true;
                }
                if (qVar.A != z10) {
                    qVar.A = z10;
                    view.post(new d1(qVar, 6));
                }
                if (i12 - i10 != i16 - i14) {
                    z11 = true;
                }
                if (!qVar.A && z11) {
                    view.post(new m(qVar, i21));
                    return;
                }
                return;
            case 1:
                CarouselLayoutManager carouselLayoutManager = (CarouselLayoutManager) obj;
                carouselLayoutManager.getClass();
                if (i10 != i14 || i11 != i15 || i12 != i16 || i13 != i17) {
                    view.post(new androidx.activity.l(carouselLayoutManager, 15));
                    return;
                }
                return;
            case 2:
                jn.a this$0 = (jn.a) obj;
                a.C0260a c0260a = jn.a.f20449n0;
                Intrinsics.checkNotNullParameter(this$0, "this$0");
                if (i13 > i17) {
                    rk.d dVar = this$0.f20455k0;
                    if (dVar != null) {
                        dVar.t(1);
                        return;
                    } else {
                        Intrinsics.k("bottomNavigationViewModel");
                        throw null;
                    }
                }
                return;
            default:
                w this$02 = (w) obj;
                w.a aVar = w.O0;
                Intrinsics.checkNotNullParameter(this$02, "this$0");
                k3 k3Var = this$02.f21757y0;
                if (k3Var != null) {
                    this$02.B0(k3Var.y());
                    return;
                } else {
                    Intrinsics.k("tabListVm");
                    throw null;
                }
        }
    }
}
