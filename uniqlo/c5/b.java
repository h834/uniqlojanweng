package c5;

import android.graphics.Rect;
import android.view.View;
import androidx.viewpager.widget.ViewPager;
import v0.e0;
import v0.u;
import v0.v0;

/* compiled from: ViewPager.java */
/* loaded from: classes.dex */
public final class b implements u {

    /* renamed from: a, reason: collision with root package name */
    public final Rect f7142a = new Rect();

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ ViewPager f7143b;

    public b(ViewPager viewPager) {
        this.f7143b = viewPager;
    }

    @Override // v0.u
    public final v0 b(View view, v0 v0Var) {
        v0 h = e0.h(view, v0Var);
        if (h.f32913a.m()) {
            return h;
        }
        int c10 = h.c();
        Rect rect = this.f7142a;
        rect.left = c10;
        rect.top = h.e();
        rect.right = h.d();
        rect.bottom = h.b();
        ViewPager viewPager = this.f7143b;
        int childCount = viewPager.getChildCount();
        for (int i10 = 0; i10 < childCount; i10++) {
            v0 b9 = e0.b(viewPager.getChildAt(i10), h);
            rect.left = Math.min(b9.c(), rect.left);
            rect.top = Math.min(b9.e(), rect.top);
            rect.right = Math.min(b9.d(), rect.right);
            rect.bottom = Math.min(b9.b(), rect.bottom);
        }
        return h.g(rect.left, rect.top, rect.right, rect.bottom);
    }
}
