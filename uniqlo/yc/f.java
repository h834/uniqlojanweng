package yc;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.res.Resources;
import android.util.Property;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.LinearInterpolator;
import androidx.annotation.NonNull;
import com.uniqlo.sg.catalogue.R;

/* compiled from: MaterialBottomContainerBackHelper.java */
/* loaded from: classes2.dex */
public final class f extends a<View> {

    /* renamed from: g, reason: collision with root package name */
    public final float f37498g;
    public final float h;

    public f(@NonNull View view) {
        super(view);
        Resources resources = view.getResources();
        this.f37498g = resources.getDimension(R.dimen.m3_back_progress_bottom_container_max_scale_x_distance);
        this.h = resources.getDimension(R.dimen.m3_back_progress_bottom_container_max_scale_y_distance);
    }

    public final AnimatorSet a() {
        AnimatorSet animatorSet = new AnimatorSet();
        V v4 = this.f37485b;
        animatorSet.playTogether(ObjectAnimator.ofFloat(v4, (Property<V, Float>) View.SCALE_X, 1.0f), ObjectAnimator.ofFloat(v4, (Property<V, Float>) View.SCALE_Y, 1.0f));
        if (v4 instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) v4;
            for (int i10 = 0; i10 < viewGroup.getChildCount(); i10++) {
                animatorSet.playTogether(ObjectAnimator.ofFloat(viewGroup.getChildAt(i10), (Property<View, Float>) View.SCALE_Y, 1.0f));
            }
        }
        animatorSet.setInterpolator(new u1.b());
        return animatorSet;
    }

    public final void b(float f10) {
        float f11;
        float interpolation = this.f37484a.getInterpolation(f10);
        V v4 = this.f37485b;
        float width = v4.getWidth();
        float height = v4.getHeight();
        if (width > 0.0f && height > 0.0f) {
            float f12 = this.f37498g / width;
            float f13 = this.h / height;
            LinearInterpolator linearInterpolator = ec.a.f12767a;
            float a10 = 1.0f - androidx.activity.b.a(f12, 0.0f, interpolation, 0.0f);
            float a11 = 1.0f - androidx.activity.b.a(f13, 0.0f, interpolation, 0.0f);
            v4.setScaleX(a10);
            v4.setPivotY(height);
            v4.setScaleY(a11);
            if (v4 instanceof ViewGroup) {
                ViewGroup viewGroup = (ViewGroup) v4;
                for (int i10 = 0; i10 < viewGroup.getChildCount(); i10++) {
                    View childAt = viewGroup.getChildAt(i10);
                    childAt.setPivotY(-childAt.getTop());
                    if (a11 != 0.0f) {
                        f11 = a10 / a11;
                    } else {
                        f11 = 1.0f;
                    }
                    childAt.setScaleY(f11);
                }
            }
        }
    }
}
