package cp;

import android.graphics.Color;
import android.view.View;
import android.widget.ImageView;
import com.uniqlo.sg.catalogue.R;
import ij.th;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: StyleHintFilterColorItem.kt */
/* loaded from: classes2.dex */
public final class f extends hp.a<th> {

    /* renamed from: g, reason: collision with root package name */
    public static final /* synthetic */ int f11199g = 0;

    /* renamed from: d, reason: collision with root package name */
    @NotNull
    public final wm.d f11200d;

    /* renamed from: e, reason: collision with root package name */
    @NotNull
    public final vm.f f11201e;

    /* renamed from: f, reason: collision with root package name */
    public final boolean f11202f;

    public f(@NotNull wm.d item, @NotNull vm.f viewModel, boolean z10) {
        Intrinsics.checkNotNullParameter(item, "item");
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        this.f11200d = item;
        this.f11201e = viewModel;
        this.f11202f = z10;
    }

    @Override // gp.i
    public final int e() {
        return R.layout.cell_style_hint_filter_color;
    }

    @Override // hp.a
    public final void w(th thVar, int i10) {
        boolean z10;
        int color;
        th viewBinding = thVar;
        Intrinsics.checkNotNullParameter(viewBinding, "viewBinding");
        wm.d dVar = this.f11200d;
        viewBinding.o0(dVar);
        viewBinding.p0(this.f11201e);
        viewBinding.n0(Boolean.valueOf(this.f11202f));
        int parseColor = Color.parseColor(dVar.f34811b.getHex());
        ImageView imageView = viewBinding.C;
        imageView.setBackgroundColor(parseColor);
        wm.c cVar = wm.c.WHITE;
        wm.c cVar2 = dVar.f34811b;
        if (cVar2 == cVar) {
            z10 = true;
        } else {
            z10 = false;
        }
        View view = viewBinding.f15082e;
        if (z10) {
            imageView.setBackground(j0.a.getDrawable(view.getContext(), R.drawable.white_checkbox_border));
        }
        if (zr.p.e(cVar, wm.c.GRAY, wm.c.PINK, wm.c.ORANGE, wm.c.BEIGE, wm.c.YELLOW).contains(cVar2)) {
            color = view.getContext().getColor(R.color.primary_black);
        } else {
            color = view.getContext().getColor(R.color.primary_white);
        }
        viewBinding.F.setColorFilter(color);
        view.setOnClickListener(new f4.e(this, 14));
    }

    @Override // hp.a, gp.i
    @NotNull
    /* renamed from: x */
    public final hp.b<th> n(@NotNull View itemView) {
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        hp.b<th> n10 = super.n(itemView);
        n10.o(false);
        Intrinsics.checkNotNullExpressionValue(n10, "apply(...)");
        return n10;
    }
}
