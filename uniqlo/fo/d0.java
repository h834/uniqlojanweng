package fo;

import android.view.View;
import android.view.animation.AlphaAnimation;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.uniqlo.sg.catalogue.R;
import ij.la;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: ProductItems.kt */
/* loaded from: classes2.dex */
public final class d0 extends hp.a<la> {

    /* renamed from: j, reason: collision with root package name */
    public static final /* synthetic */ int f14050j = 0;

    /* renamed from: d, reason: collision with root package name */
    @NotNull
    public final wl.i1 f14051d;

    /* renamed from: e, reason: collision with root package name */
    @NotNull
    public final Function1<xl.e0, Unit> f14052e;

    /* renamed from: f, reason: collision with root package name */
    public la f14053f;

    /* renamed from: g, reason: collision with root package name */
    public boolean f14054g;

    @NotNull
    public final LinearLayoutManager h;

    /* renamed from: i, reason: collision with root package name */
    @NotNull
    public final AlphaAnimation f14055i;

    public d0(@NotNull wl.i1 viewModel, @NotNull m1 colorSelectedListener) {
        View view;
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(colorSelectedListener, "colorSelectedListener");
        this.f14051d = viewModel;
        this.f14052e = colorSelectedListener;
        la laVar = this.f14053f;
        if (laVar != null && (view = laVar.f15082e) != null) {
            view.getContext();
        }
        this.h = new LinearLayoutManager(0);
        AlphaAnimation alphaAnimation = new AlphaAnimation(0.0f, 1.0f);
        alphaAnimation.setDuration(300L);
        alphaAnimation.setStartOffset(700L);
        this.f14055i = alphaAnimation;
    }

    @Override // gp.i
    public final int e() {
        return R.layout.cell_product_item_colors;
    }

    @Override // gp.i
    public final boolean s(@NotNull gp.i<?> other) {
        Intrinsics.checkNotNullParameter(other, "other");
        return other instanceof d0;
    }

    @Override // hp.a
    public final void w(la laVar, int i10) {
        la viewBinding = laVar;
        Intrinsics.checkNotNullParameter(viewBinding, "viewBinding");
        viewBinding.n0(this.f14051d);
        gp.e eVar = new gp.e();
        eVar.f14956e = new i2.d(12, this, viewBinding);
        AlphaAnimation alphaAnimation = this.f14055i;
        RecyclerView recyclerView = viewBinding.C;
        recyclerView.startAnimation(alphaAnimation);
        recyclerView.setLayoutManager(this.h);
        recyclerView.setNestedScrollingEnabled(false);
        recyclerView.setAdapter(eVar);
        this.f14053f = viewBinding;
    }
}
