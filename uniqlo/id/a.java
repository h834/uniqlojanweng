package id;

import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.view.View;
import androidx.annotation.NonNull;
import com.google.android.material.tabs.TabLayout;

/* compiled from: ElasticTabIndicatorInterpolator.java */
/* loaded from: classes2.dex */
public final class a extends com.google.android.material.tabs.a {
    @Override // com.google.android.material.tabs.a
    public final void b(TabLayout tabLayout, View view, View view2, float f10, @NonNull Drawable drawable) {
        boolean z10;
        float cos;
        float f11;
        RectF a10 = com.google.android.material.tabs.a.a(tabLayout, view);
        RectF a11 = com.google.android.material.tabs.a.a(tabLayout, view2);
        if (a10.left < a11.left) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10) {
            double d5 = (f10 * 3.141592653589793d) / 2.0d;
            f11 = (float) (1.0d - Math.cos(d5));
            cos = (float) Math.sin(d5);
        } else {
            double d10 = (f10 * 3.141592653589793d) / 2.0d;
            float sin = (float) Math.sin(d10);
            cos = (float) (1.0d - Math.cos(d10));
            f11 = sin;
        }
        drawable.setBounds(ec.a.b(f11, (int) a10.left, (int) a11.left), drawable.getBounds().top, ec.a.b(cos, (int) a10.right, (int) a11.right), drawable.getBounds().bottom);
    }
}
