package zf;

import android.view.View;
import android.widget.ScrollView;

/* compiled from: ViewMeasure.java */
/* loaded from: classes2.dex */
public final class e {

    /* renamed from: a, reason: collision with root package name */
    public final View f38371a;

    /* renamed from: b, reason: collision with root package name */
    public final boolean f38372b;

    /* renamed from: c, reason: collision with root package name */
    public int f38373c;

    public e(View view, boolean z10) {
        this.f38371a = view;
        this.f38372b = z10;
    }

    public final int a() {
        View view = this.f38371a;
        if (view.getVisibility() == 8) {
            return 0;
        }
        if (view instanceof ScrollView) {
            ScrollView scrollView = (ScrollView) view;
            return scrollView.getChildAt(0).getMeasuredHeight() + scrollView.getPaddingTop() + scrollView.getPaddingBottom();
        }
        return view.getMeasuredHeight();
    }
}
