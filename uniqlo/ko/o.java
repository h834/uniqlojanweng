package ko;

import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.uniqlo.sg.catalogue.R;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: ProductListItemDecoration.kt */
/* loaded from: classes2.dex */
public final class o extends RecyclerView.m {

    /* renamed from: a, reason: collision with root package name */
    public final d9.r f21689a;

    /* renamed from: b, reason: collision with root package name */
    public final boolean f21690b;

    /* renamed from: c, reason: collision with root package name */
    public int f21691c;

    /* renamed from: d, reason: collision with root package name */
    @NotNull
    public final Drawable f21692d;

    public o(RecyclerView recyclerView, d9.r rVar) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        this.f21689a = rVar;
        this.f21690b = true;
        Drawable drawable = recyclerView.getResources().getDrawable(R.drawable.divider_light);
        Intrinsics.checkNotNullExpressionValue(drawable, "getDrawable(...)");
        this.f21692d = drawable;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.m
    public final void f(@NotNull Canvas c10, @NotNull RecyclerView parent, @NotNull RecyclerView.a0 state) {
        RecyclerView recyclerView;
        View childAt;
        int J;
        View view;
        Intrinsics.checkNotNullParameter(c10, "c");
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(state, "state");
        if (this.f21690b) {
            int childCount = parent.getChildCount();
            Rect rect = new Rect();
            for (int i10 = 0; i10 < childCount; i10++) {
                View childAt2 = parent.getChildAt(i10);
                int J2 = RecyclerView.J(childAt2);
                if (J2 % 2 == 0 && J2 < this.f21691c - 1) {
                    ViewGroup.LayoutParams layoutParams = childAt2.getLayoutParams();
                    Intrinsics.d(layoutParams, "null cannot be cast to non-null type androidx.recyclerview.widget.RecyclerView.LayoutParams");
                    RecyclerView.N(childAt2, rect);
                    int i11 = rect.top;
                    int i12 = rect.bottom;
                    int right = childAt2.getRight() + ((ViewGroup.MarginLayoutParams) ((RecyclerView.o) layoutParams)).rightMargin;
                    Drawable drawable = this.f21692d;
                    drawable.setBounds(right, i11, drawable.getIntrinsicWidth() + right, i12);
                    drawable.draw(c10);
                }
            }
        }
        d9.r rVar = this.f21689a;
        if (rVar != null && (childAt = (recyclerView = rVar.f11811a).getChildAt(0)) != null && (J = RecyclerView.J(childAt)) != -1) {
            d9.q qVar = rVar.f11812b;
            int i13 = qVar.i(J);
            ViewGroup viewGroup = rVar.f11813c;
            if (i13 < 0) {
                if (rVar.f11814d != null) {
                    if (viewGroup != null) {
                        viewGroup.removeAllViews();
                    }
                    rVar.f11814d = null;
                    return;
                }
                return;
            }
            Integer b9 = qVar.b(i13);
            if (b9 != null) {
                View inflate = LayoutInflater.from(recyclerView.getContext()).inflate(b9.intValue(), (ViewGroup) recyclerView, false);
                Intrinsics.c(inflate);
                inflate.measure(ViewGroup.getChildMeasureSpec(View.MeasureSpec.makeMeasureSpec(recyclerView.getWidth(), 1073741824), recyclerView.getPaddingRight() + recyclerView.getPaddingLeft(), inflate.getLayoutParams().width), ViewGroup.getChildMeasureSpec(View.MeasureSpec.makeMeasureSpec(recyclerView.getHeight(), 0), recyclerView.getPaddingBottom() + recyclerView.getPaddingTop(), inflate.getLayoutParams().height));
                inflate.layout(0, 0, inflate.getMeasuredWidth(), inflate.getMeasuredHeight());
                int bottom = inflate.getBottom();
                int childCount2 = recyclerView.getChildCount();
                for (int i14 = 0; i14 < childCount2; i14++) {
                    view = recyclerView.getChildAt(i14);
                    if (view.getBottom() > bottom && view.getTop() <= bottom) {
                        break;
                    }
                }
            }
            view = null;
            if (view != null) {
                if (qVar.g(RecyclerView.J(view))) {
                    if (viewGroup != null) {
                        viewGroup.removeAllViews();
                    }
                    rVar.f11814d = null;
                } else if (rVar.f11814d == null) {
                    View h = qVar.h(recyclerView);
                    if (viewGroup != null) {
                        viewGroup.addView(h);
                    }
                    rVar.f11814d = h;
                }
            }
        }
    }
}
