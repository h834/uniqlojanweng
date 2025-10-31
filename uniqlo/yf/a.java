package yf;

import ag.x;
import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.util.DisplayMetrics;
import android.view.View;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import java.util.ArrayList;
import java.util.List;
import mp.t;

/* compiled from: BaseModalLayout.java */
/* loaded from: classes2.dex */
public abstract class a extends FrameLayout {

    /* renamed from: a, reason: collision with root package name */
    public final float f37516a;

    /* renamed from: b, reason: collision with root package name */
    public final float f37517b;

    /* renamed from: c, reason: collision with root package name */
    public final DisplayMetrics f37518c;

    /* renamed from: d, reason: collision with root package name */
    public final ArrayList f37519d;

    public a(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f37519d = new ArrayList();
        TypedArray obtainStyledAttributes = context.getTheme().obtainStyledAttributes(attributeSet, t.f23578s0, 0, 0);
        try {
            this.f37516a = obtainStyledAttributes.getFloat(1, -1.0f);
            this.f37517b = obtainStyledAttributes.getFloat(0, -1.0f);
            obtainStyledAttributes.recycle();
            this.f37518c = context.getResources().getDisplayMetrics();
        } catch (Throwable th2) {
            obtainStyledAttributes.recycle();
            throw th2;
        }
    }

    public static int d(View view) {
        if (view.getVisibility() == 8) {
            return 0;
        }
        return view.getMeasuredHeight();
    }

    public static int e(View view) {
        if (view.getVisibility() == 8) {
            return 0;
        }
        return view.getMeasuredWidth();
    }

    public static void f(View view, int i10, int i11, int i12, int i13) {
        t.B("\tleft, right", i10, i12);
        t.B("\ttop, bottom", i11, i13);
        view.layout(i10, i11, i12, i13);
    }

    public final int a(int i10) {
        if (getMaxHeightPct() > 0.0f) {
            t.x("Height: restrict by pct");
            return Math.round(((int) (getMaxHeightPct() * getDisplayMetrics().heightPixels)) / 4) * 4;
        }
        t.x("Height: restrict by spec");
        return View.MeasureSpec.getSize(i10);
    }

    public final int b(int i10) {
        if (getMaxWidthPct() > 0.0f) {
            t.x("Width: restrict by pct");
            return Math.round(((int) (getMaxWidthPct() * getDisplayMetrics().widthPixels)) / 4) * 4;
        }
        t.x("Width: restrict by spec");
        return View.MeasureSpec.getSize(i10);
    }

    @NonNull
    public final View c(int i10) {
        View findViewById = findViewById(i10);
        if (findViewById != null) {
            return findViewById;
        }
        throw new IllegalStateException(x.f("No such child: ", i10));
    }

    public DisplayMetrics getDisplayMetrics() {
        return this.f37518c;
    }

    public float getMaxHeightPct() {
        return this.f37517b;
    }

    public float getMaxWidthPct() {
        return this.f37516a;
    }

    public List<View> getVisibleChildren() {
        return this.f37519d;
    }

    @Override // android.view.ViewGroup
    public final void measureChildWithMargins(View view, int i10, int i11, int i12, int i13) {
        t.B("\tdesired (w,h)", view.getMeasuredWidth(), view.getMeasuredHeight());
        super.measureChildWithMargins(view, i10, i11, i12, i13);
        t.B("\tactual  (w,h)", view.getMeasuredWidth(), view.getMeasuredHeight());
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        t.x("============ BEGIN LAYOUT ============");
        t.x("onLayout: l: " + i10 + ", t: " + i11 + ", r: " + i12 + ", b: " + i13);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public void onMeasure(int i10, int i11) {
        t.x("============ BEGIN MEASURE ============");
        t.B("Display", getDisplayMetrics().widthPixels, getDisplayMetrics().heightPixels);
        ArrayList arrayList = this.f37519d;
        arrayList.clear();
        for (int i12 = 0; i12 < getChildCount(); i12++) {
            View childAt = getChildAt(i12);
            if (childAt.getVisibility() != 8) {
                arrayList.add(childAt);
            } else {
                t.A("Skipping GONE child", i12);
            }
        }
    }
}
