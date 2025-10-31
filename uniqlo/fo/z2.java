package fo;

import android.content.Context;
import android.view.View;
import android.widget.CompoundButton;
import com.uniqlo.ja.catalogue.view.widget.FavoriteCheckBox;
import com.uniqlo.sg.catalogue.R;
import ij.tu;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: ProductItems.kt */
/* loaded from: classes2.dex */
public final class z2 extends hp.a<tu> {

    /* renamed from: d, reason: collision with root package name */
    @NotNull
    public final wl.i1 f14419d;

    /* renamed from: e, reason: collision with root package name */
    @NotNull
    public final xl.p f14420e;

    /* renamed from: f, reason: collision with root package name */
    public final boolean f14421f;

    /* renamed from: g, reason: collision with root package name */
    public final boolean f14422g;

    @NotNull
    public final String h;

    public z2(wl.i1 viewModel, xl.p item, boolean z10, boolean z11, String imageRatio, int i10) {
        z10 = (i10 & 4) != 0 ? false : z10;
        z11 = (i10 & 8) != 0 ? false : z11;
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(item, "item");
        Intrinsics.checkNotNullParameter(imageRatio, "imageRatio");
        this.f14419d = viewModel;
        this.f14420e = item;
        this.f14421f = z10;
        this.f14422g = z11;
        this.h = imageRatio;
    }

    @Override // gp.i
    public final int e() {
        return R.layout.view_home_new_recommendation_item;
    }

    @Override // gp.i
    public final Object o(@NotNull gp.i<?> newItem) {
        Intrinsics.checkNotNullParameter(newItem, "newItem");
        return ((z2) newItem).f14420e.h;
    }

    @Override // gp.i
    public final boolean r(@NotNull gp.i<?> other) {
        Intrinsics.checkNotNullParameter(other, "other");
        if (other instanceof z2) {
            if (Intrinsics.a(this.f14420e, ((z2) other).f14420e)) {
                return true;
            }
        }
        return false;
    }

    @Override // gp.i
    public final boolean s(@NotNull gp.i<?> other) {
        Intrinsics.checkNotNullParameter(other, "other");
        return other instanceof z2;
    }

    @Override // hp.a
    public final void w(tu tuVar, int i10) {
        final tu viewBinding = tuVar;
        Intrinsics.checkNotNullParameter(viewBinding, "viewBinding");
        viewBinding.r0(this.f14420e);
        wl.i1 i1Var = this.f14419d;
        viewBinding.s0(i1Var);
        viewBinding.o0(this.h);
        viewBinding.n0(Boolean.FALSE);
        viewBinding.q0(Boolean.valueOf(this.f14421f));
        viewBinding.p0(Boolean.valueOf(this.f14422g));
        View view = viewBinding.f15082e;
        Context context = view.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        float d5 = lj.i.d(context);
        view.getLayoutParams().width = os.b.a((d5 - ((0.016f * d5) * 4)) / 2.5f);
        viewBinding.H();
        boolean B1 = i1Var.B1();
        FavoriteCheckBox favoriteCheckBox = viewBinding.D;
        if (B1) {
            favoriteCheckBox.setChecked(false);
        }
        favoriteCheckBox.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: fo.y2
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public final void onCheckedChanged(CompoundButton compoundButton, boolean z10) {
                z2 this$0 = z2.this;
                Intrinsics.checkNotNullParameter(this$0, "this$0");
                tu viewBinding2 = viewBinding;
                Intrinsics.checkNotNullParameter(viewBinding2, "$viewBinding");
                if (this$0.f14419d.B1()) {
                    viewBinding2.D.setChecked(false);
                }
            }
        });
    }

    @Override // hp.a, gp.i
    @NotNull
    /* renamed from: x */
    public final hp.b<tu> n(@NotNull View itemView) {
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        hp.b<tu> n10 = super.n(itemView);
        n10.o(false);
        Intrinsics.checkNotNullExpressionValue(n10, "apply(...)");
        return n10;
    }
}
