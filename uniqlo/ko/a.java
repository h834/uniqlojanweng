package ko;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.view.View;
import android.view.animation.AccelerateDecelerateInterpolator;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.uniqlo.sg.catalogue.R;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: PagerItemDecoration.kt */
/* loaded from: classes2.dex */
public final class a extends RecyclerView.m {

    /* renamed from: g, reason: collision with root package name */
    public static final float f21492g = Resources.getSystem().getDisplayMetrics().density;

    /* renamed from: a, reason: collision with root package name */
    public final int f21493a;

    /* renamed from: b, reason: collision with root package name */
    public final float f21494b;

    /* renamed from: c, reason: collision with root package name */
    public final float f21495c;

    /* renamed from: d, reason: collision with root package name */
    @NotNull
    public final AccelerateDecelerateInterpolator f21496d;

    /* renamed from: e, reason: collision with root package name */
    @NotNull
    public final Paint f21497e;

    /* renamed from: f, reason: collision with root package name */
    public RecyclerView f21498f;

    public a() {
        float f10 = f21492g;
        this.f21493a = (int) (32 * f10);
        float f11 = 2 * f10;
        this.f21494b = 10 * f10;
        this.f21495c = f11;
        this.f21496d = new AccelerateDecelerateInterpolator();
        Paint paint = new Paint();
        this.f21497e = paint;
        paint.setStrokeCap(Paint.Cap.ROUND);
        paint.setStrokeWidth(f11);
        paint.setStyle(Paint.Style.FILL);
        paint.setAntiAlias(true);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.m
    public final void d(@NotNull Rect outRect, @NotNull View view, @NotNull RecyclerView parent, @NotNull RecyclerView.a0 state) {
        Intrinsics.checkNotNullParameter(outRect, "outRect");
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(state, "state");
        this.f21498f = parent;
        super.d(outRect, view, parent, state);
        outRect.bottom = this.f21493a;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.m
    public final void f(@NotNull Canvas c10, @NotNull RecyclerView parent, @NotNull RecyclerView.a0 state) {
        Integer num;
        Integer num2;
        Context context;
        Resources resources;
        Context context2;
        Float f10;
        Context context3;
        Resources resources2;
        Context context4;
        Intrinsics.checkNotNullParameter(c10, "c");
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(state, "state");
        RecyclerView.f adapter = parent.getAdapter();
        Intrinsics.c(adapter);
        int m4 = adapter.m();
        float f11 = this.f21494b;
        boolean z10 = false;
        float max = Math.max(0, m4 - 1);
        float f12 = this.f21495c;
        float width = (parent.getWidth() - ((max * f12) + (m4 * f11))) / 2.0f;
        float height = parent.getHeight() - (this.f21493a / 2.0f);
        Paint paint = this.f21497e;
        RecyclerView recyclerView = this.f21498f;
        Float f13 = null;
        if (recyclerView != null && (context4 = recyclerView.getContext()) != null) {
            num = Integer.valueOf(context4.getColor(R.color.unselected_indicator));
        } else {
            num = null;
        }
        Intrinsics.c(num);
        paint.setColor(num.intValue());
        float f14 = f11 + f12;
        float f15 = width;
        for (int i10 = 0; i10 < m4; i10++) {
            RecyclerView recyclerView2 = this.f21498f;
            if (recyclerView2 != null && (context3 = recyclerView2.getContext()) != null && (resources2 = context3.getResources()) != null) {
                f10 = Float.valueOf(resources2.getDimension(R.dimen.circle_radius));
            } else {
                f10 = null;
            }
            Intrinsics.c(f10);
            c10.drawCircle(f15, height, f10.floatValue(), paint);
            f15 += f14;
        }
        LinearLayoutManager linearLayoutManager = (LinearLayoutManager) parent.getLayoutManager();
        Intrinsics.c(linearLayoutManager);
        int Z0 = linearLayoutManager.Z0();
        if (Z0 == -1) {
            return;
        }
        Intrinsics.c(linearLayoutManager.B(Z0));
        float interpolation = this.f21496d.getInterpolation((r12.getLeft() * (-1)) / r12.getWidth());
        RecyclerView recyclerView3 = this.f21498f;
        if (recyclerView3 != null && (context2 = recyclerView3.getContext()) != null) {
            num2 = Integer.valueOf(context2.getColor(R.color.selected_indicator));
        } else {
            num2 = null;
        }
        Intrinsics.c(num2);
        paint.setColor(num2.intValue());
        float f16 = (f14 * Z0) + width;
        if (interpolation == 0.0f) {
            z10 = true;
        }
        if (z10) {
            RecyclerView recyclerView4 = this.f21498f;
            if (recyclerView4 != null && (context = recyclerView4.getContext()) != null && (resources = context.getResources()) != null) {
                f13 = Float.valueOf(resources.getDimension(R.dimen.circle_radius));
            }
            Intrinsics.c(f13);
            c10.drawCircle(f16, height, f13.floatValue(), paint);
        }
    }
}
