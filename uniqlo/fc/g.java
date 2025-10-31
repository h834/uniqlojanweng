package fc;

import android.content.Context;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.google.android.material.appbar.AppBarLayout;
import com.google.android.material.search.SearchBar;
import java.util.ArrayList;
import java.util.WeakHashMap;
import v0.e0;
import v0.p0;
import v0.v0;

/* compiled from: HeaderScrollingViewBehavior.java */
/* loaded from: classes2.dex */
public abstract class g extends h<View> {

    /* renamed from: c, reason: collision with root package name */
    public final Rect f13747c;

    /* renamed from: d, reason: collision with root package name */
    public final Rect f13748d;

    /* renamed from: e, reason: collision with root package name */
    public int f13749e;

    /* renamed from: f, reason: collision with root package name */
    public int f13750f;

    public g() {
        this.f13747c = new Rect();
        this.f13748d = new Rect();
        this.f13749e = 0;
    }

    public float A(View view) {
        return 1.0f;
    }

    public int B(@NonNull View view) {
        return view.getMeasuredHeight();
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public final boolean m(@NonNull CoordinatorLayout coordinatorLayout, @NonNull View view, int i10, int i11, int i12) {
        AppBarLayout z10;
        int i13;
        v0 lastWindowInsets;
        int i14 = view.getLayoutParams().height;
        if ((i14 == -1 || i14 == -2) && (z10 = z(coordinatorLayout.e(view))) != null) {
            int size = View.MeasureSpec.getSize(i12);
            if (size > 0) {
                WeakHashMap<View, p0> weakHashMap = e0.f32846a;
                if (e0.d.b(z10) && (lastWindowInsets = coordinatorLayout.getLastWindowInsets()) != null) {
                    size += lastWindowInsets.b() + lastWindowInsets.e();
                }
            } else {
                size = coordinatorLayout.getHeight();
            }
            int B = B(z10) + size;
            int measuredHeight = z10.getMeasuredHeight();
            if (this instanceof SearchBar.ScrollingViewBehavior) {
                view.setTranslationY(-measuredHeight);
            } else {
                view.setTranslationY(0.0f);
                B -= measuredHeight;
            }
            if (i14 == -1) {
                i13 = 1073741824;
            } else {
                i13 = Integer.MIN_VALUE;
            }
            coordinatorLayout.s(view, i10, i11, View.MeasureSpec.makeMeasureSpec(B, i13));
            return true;
        }
        return false;
    }

    @Override // fc.h
    public final void y(@NonNull CoordinatorLayout coordinatorLayout, @NonNull View view, int i10) {
        AppBarLayout z10 = z(coordinatorLayout.e(view));
        int i11 = 0;
        if (z10 != null) {
            CoordinatorLayout.f fVar = (CoordinatorLayout.f) view.getLayoutParams();
            int paddingLeft = coordinatorLayout.getPaddingLeft() + ((ViewGroup.MarginLayoutParams) fVar).leftMargin;
            int bottom = z10.getBottom() + ((ViewGroup.MarginLayoutParams) fVar).topMargin;
            int width = (coordinatorLayout.getWidth() - coordinatorLayout.getPaddingRight()) - ((ViewGroup.MarginLayoutParams) fVar).rightMargin;
            int bottom2 = ((z10.getBottom() + coordinatorLayout.getHeight()) - coordinatorLayout.getPaddingBottom()) - ((ViewGroup.MarginLayoutParams) fVar).bottomMargin;
            Rect rect = this.f13747c;
            rect.set(paddingLeft, bottom, width, bottom2);
            v0 lastWindowInsets = coordinatorLayout.getLastWindowInsets();
            if (lastWindowInsets != null) {
                WeakHashMap<View, p0> weakHashMap = e0.f32846a;
                if (e0.d.b(coordinatorLayout) && !e0.d.b(view)) {
                    rect.left = lastWindowInsets.c() + rect.left;
                    rect.right -= lastWindowInsets.d();
                }
            }
            Rect rect2 = this.f13748d;
            int i12 = fVar.f2992c;
            if (i12 == 0) {
                i12 = 8388659;
            }
            v0.e.b(i12, view.getMeasuredWidth(), view.getMeasuredHeight(), rect, rect2, i10);
            if (this.f13750f != 0) {
                float A = A(z10);
                int i13 = this.f13750f;
                i11 = fe.b.j((int) (A * i13), 0, i13);
            }
            view.layout(rect2.left, rect2.top - i11, rect2.right, rect2.bottom - i11);
            this.f13749e = rect2.top - z10.getBottom();
            return;
        }
        coordinatorLayout.r(view, i10);
        this.f13749e = 0;
    }

    public abstract AppBarLayout z(ArrayList arrayList);

    public g(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f13747c = new Rect();
        this.f13748d = new Rect();
        this.f13749e = 0;
    }
}
