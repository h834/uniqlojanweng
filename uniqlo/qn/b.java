package qn;

import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.uniqlo.sg.catalogue.R;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: FavoriteSelectionItemDecoration.kt */
/* loaded from: classes2.dex */
public final class b extends RecyclerView.m {

    /* renamed from: a, reason: collision with root package name */
    public final Drawable f28608a;

    public b(@NotNull RecyclerView recyclerView) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        this.f28608a = j0.a.getDrawable(recyclerView.getContext(), R.drawable.divider);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.m
    public final void f(@NotNull Canvas c10, @NotNull RecyclerView parent, @NotNull RecyclerView.a0 state) {
        Intrinsics.checkNotNullParameter(c10, "c");
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(state, "state");
        Drawable drawable = this.f28608a;
        if (drawable != null) {
            int dimensionPixelSize = parent.getContext().getResources().getDimensionPixelSize(R.dimen.s_spacing);
            int childCount = parent.getChildCount();
            Rect rect = new Rect();
            for (int i10 = 0; i10 < childCount; i10++) {
                View childAt = parent.getChildAt(i10);
                RecyclerView.N(childAt, rect);
                int i11 = rect.left + dimensionPixelSize;
                int i12 = rect.right - dimensionPixelSize;
                int bottom = childAt.getBottom();
                drawable.setBounds(i11, bottom - drawable.getIntrinsicHeight(), i12, bottom);
                drawable.draw(c10);
                if (i10 <= 1) {
                    int top = childAt.getTop();
                    drawable.setBounds(i11, top, i12, drawable.getIntrinsicHeight() + top);
                    drawable.draw(c10);
                }
            }
        }
    }
}
