package androidx.recyclerview.widget;

import android.R;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.Log;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: DividerItemDecoration.java */
/* loaded from: classes.dex */
public final class n extends RecyclerView.m {

    /* renamed from: d, reason: collision with root package name */
    public static final int[] f5764d = {R.attr.listDivider};

    /* renamed from: a, reason: collision with root package name */
    public final Drawable f5765a;

    /* renamed from: b, reason: collision with root package name */
    public int f5766b;

    /* renamed from: c, reason: collision with root package name */
    public final Rect f5767c = new Rect();

    public n(Context context) {
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(f5764d);
        Drawable drawable = obtainStyledAttributes.getDrawable(0);
        this.f5765a = drawable;
        if (drawable == null) {
            Log.w("DividerItem", "@android:attr/listDivider was not set in the theme used for this DividerItemDecoration. Please set that attribute all call setDrawable()");
        }
        obtainStyledAttributes.recycle();
        this.f5766b = 1;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.m
    public final void d(Rect rect, View view, RecyclerView recyclerView, RecyclerView.a0 a0Var) {
        Drawable drawable = this.f5765a;
        if (drawable == null) {
            rect.set(0, 0, 0, 0);
        } else if (this.f5766b == 1) {
            rect.set(0, 0, 0, drawable.getIntrinsicHeight());
        } else {
            rect.set(0, 0, drawable.getIntrinsicWidth(), 0);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.m
    public final void e(Canvas canvas, RecyclerView recyclerView) {
        Drawable drawable;
        int height;
        int i10;
        int width;
        int i11;
        if (recyclerView.getLayoutManager() != null && (drawable = this.f5765a) != null) {
            int i12 = this.f5766b;
            Rect rect = this.f5767c;
            int i13 = 0;
            if (i12 == 1) {
                canvas.save();
                if (recyclerView.getClipToPadding()) {
                    i11 = recyclerView.getPaddingLeft();
                    width = recyclerView.getWidth() - recyclerView.getPaddingRight();
                    canvas.clipRect(i11, recyclerView.getPaddingTop(), width, recyclerView.getHeight() - recyclerView.getPaddingBottom());
                } else {
                    width = recyclerView.getWidth();
                    i11 = 0;
                }
                int childCount = recyclerView.getChildCount();
                while (i13 < childCount) {
                    View childAt = recyclerView.getChildAt(i13);
                    RecyclerView.N(childAt, rect);
                    int round = Math.round(childAt.getTranslationY()) + rect.bottom;
                    drawable.setBounds(i11, round - drawable.getIntrinsicHeight(), width, round);
                    drawable.draw(canvas);
                    i13++;
                }
                canvas.restore();
                return;
            }
            canvas.save();
            if (recyclerView.getClipToPadding()) {
                i10 = recyclerView.getPaddingTop();
                height = recyclerView.getHeight() - recyclerView.getPaddingBottom();
                canvas.clipRect(recyclerView.getPaddingLeft(), i10, recyclerView.getWidth() - recyclerView.getPaddingRight(), height);
            } else {
                height = recyclerView.getHeight();
                i10 = 0;
            }
            int childCount2 = recyclerView.getChildCount();
            while (i13 < childCount2) {
                View childAt2 = recyclerView.getChildAt(i13);
                recyclerView.getLayoutManager().K(childAt2, rect);
                int round2 = Math.round(childAt2.getTranslationX()) + rect.right;
                drawable.setBounds(round2 - drawable.getIntrinsicWidth(), i10, round2, height);
                drawable.draw(canvas);
                i13++;
            }
            canvas.restore();
        }
    }
}
