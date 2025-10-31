package yc;

import android.content.res.Resources;
import android.view.Gravity;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.LinearInterpolator;
import androidx.annotation.NonNull;
import com.uniqlo.sg.catalogue.R;
import java.util.WeakHashMap;
import v0.e0;
import v0.p0;

/* compiled from: MaterialSideContainerBackHelper.java */
/* loaded from: classes2.dex */
public final class i extends a<View> {

    /* renamed from: g, reason: collision with root package name */
    public final float f37502g;
    public final float h;

    /* renamed from: i, reason: collision with root package name */
    public final float f37503i;

    public i(@NonNull View view) {
        super(view);
        Resources resources = view.getResources();
        this.f37502g = resources.getDimension(R.dimen.m3_back_progress_side_container_max_scale_x_distance_shrink);
        this.h = resources.getDimension(R.dimen.m3_back_progress_side_container_max_scale_x_distance_grow);
        this.f37503i = resources.getDimension(R.dimen.m3_back_progress_side_container_max_scale_y_distance);
    }

    public final void a(float f10, int i10, boolean z10) {
        boolean z11;
        float f11;
        float f12;
        float f13;
        float interpolation = this.f37484a.getInterpolation(f10);
        WeakHashMap<View, p0> weakHashMap = e0.f32846a;
        V v4 = this.f37485b;
        boolean z12 = true;
        if ((Gravity.getAbsoluteGravity(i10, e0.e.d(v4)) & 3) == 3) {
            z11 = true;
        } else {
            z11 = false;
        }
        if (z10 != z11) {
            z12 = false;
        }
        int width = v4.getWidth();
        int height = v4.getHeight();
        float f14 = width;
        if (f14 > 0.0f) {
            float f15 = height;
            if (f15 > 0.0f) {
                float f16 = this.f37502g / f14;
                float f17 = this.h / f14;
                float f18 = this.f37503i / f15;
                if (z11) {
                    f14 = 0.0f;
                }
                v4.setPivotX(f14);
                if (!z12) {
                    f17 = -f16;
                }
                LinearInterpolator linearInterpolator = ec.a.f12767a;
                float a10 = androidx.activity.b.a(f17, 0.0f, interpolation, 0.0f);
                float f19 = a10 + 1.0f;
                v4.setScaleX(f19);
                float f20 = 1.0f - (((f18 - 0.0f) * interpolation) + 0.0f);
                v4.setScaleY(f20);
                if (v4 instanceof ViewGroup) {
                    ViewGroup viewGroup = (ViewGroup) v4;
                    for (int i11 = 0; i11 < viewGroup.getChildCount(); i11++) {
                        View childAt = viewGroup.getChildAt(i11);
                        if (z11) {
                            f11 = childAt.getWidth() + (width - childAt.getRight());
                        } else {
                            f11 = -childAt.getLeft();
                        }
                        childAt.setPivotX(f11);
                        childAt.setPivotY(-childAt.getTop());
                        if (z12) {
                            f12 = 1.0f - a10;
                        } else {
                            f12 = 1.0f;
                        }
                        if (f20 != 0.0f) {
                            f13 = (f19 / f20) * f12;
                        } else {
                            f13 = 1.0f;
                        }
                        childAt.setScaleX(f12);
                        childAt.setScaleY(f13);
                    }
                }
            }
        }
    }
}
