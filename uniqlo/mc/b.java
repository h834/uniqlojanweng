package mc;

import android.view.View;
import androidx.activity.l;
import com.google.android.material.carousel.CarouselLayoutManager;
import kotlin.jvm.internal.Intrinsics;
import rk.u0;
import sn.j;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes2.dex */
public final /* synthetic */ class b implements View.OnLayoutChangeListener {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f23167a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f23168b;

    public /* synthetic */ b(Object obj, int i10) {
        this.f23167a = i10;
        this.f23168b = obj;
    }

    @Override // android.view.View.OnLayoutChangeListener
    public final void onLayoutChange(View view, int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17) {
        int i18 = this.f23167a;
        Object obj = this.f23168b;
        switch (i18) {
            case 0:
                CarouselLayoutManager carouselLayoutManager = (CarouselLayoutManager) obj;
                carouselLayoutManager.getClass();
                if (i10 != i14 || i11 != i15 || i12 != i16 || i13 != i17) {
                    view.post(new l(carouselLayoutManager, 15));
                    return;
                }
                return;
            default:
                j this$0 = (j) obj;
                int i19 = j.J0;
                Intrinsics.checkNotNullParameter(this$0, "this$0");
                u0 u0Var = this$0.f31193w0;
                if (u0Var != null) {
                    this$0.B0(u0Var.y());
                    return;
                } else {
                    Intrinsics.k("viewModel");
                    throw null;
                }
        }
    }
}
