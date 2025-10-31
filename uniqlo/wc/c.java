package wc;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.StateListAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.graphics.drawable.RippleDrawable;
import android.util.Property;
import android.view.View;
import androidx.annotation.NonNull;
import com.google.android.material.floatingactionbutton.FloatingActionButton;
import com.google.android.material.floatingactionbutton.d;
import com.uniqlo.sg.catalogue.R;
import ed.g;
import ed.k;
import java.util.ArrayList;

/* compiled from: FloatingActionButtonImplLollipop.java */
/* loaded from: classes2.dex */
public final class c extends d {
    public StateListAnimator N;

    /* compiled from: FloatingActionButtonImplLollipop.java */
    /* loaded from: classes2.dex */
    public static class a extends g {
        public a(k kVar) {
            super(kVar);
        }

        @Override // ed.g, android.graphics.drawable.Drawable
        public final boolean isStateful() {
            return true;
        }
    }

    public c(FloatingActionButton floatingActionButton, FloatingActionButton.b bVar) {
        super(floatingActionButton, bVar);
    }

    @Override // com.google.android.material.floatingactionbutton.d
    public final float e() {
        return this.f9352v.getElevation();
    }

    @Override // com.google.android.material.floatingactionbutton.d
    public final void f(@NonNull Rect rect) {
        boolean z10;
        if (FloatingActionButton.this.f9316s) {
            super.f(rect);
            return;
        }
        boolean z11 = this.f9338f;
        FloatingActionButton floatingActionButton = this.f9352v;
        if (z11 && floatingActionButton.getSizeDimension() < this.f9342k) {
            z10 = false;
        } else {
            z10 = true;
        }
        if (!z10) {
            int sizeDimension = (this.f9342k - floatingActionButton.getSizeDimension()) / 2;
            rect.set(sizeDimension, sizeDimension, sizeDimension, sizeDimension);
        } else {
            rect.set(0, 0, 0, 0);
        }
    }

    @Override // com.google.android.material.floatingactionbutton.d
    public final void g(ColorStateList colorStateList, PorterDuff.Mode mode, ColorStateList colorStateList2, int i10) {
        Drawable drawable;
        g s10 = s();
        this.f9334b = s10;
        s10.setTintList(colorStateList);
        if (mode != null) {
            this.f9334b.setTintMode(mode);
        }
        g gVar = this.f9334b;
        FloatingActionButton floatingActionButton = this.f9352v;
        gVar.i(floatingActionButton.getContext());
        if (i10 > 0) {
            Context context = floatingActionButton.getContext();
            k kVar = this.f9333a;
            kVar.getClass();
            wc.a aVar = new wc.a(kVar);
            int color = j0.a.getColor(context, R.color.design_fab_stroke_top_outer_color);
            int color2 = j0.a.getColor(context, R.color.design_fab_stroke_top_inner_color);
            int color3 = j0.a.getColor(context, R.color.design_fab_stroke_end_inner_color);
            int color4 = j0.a.getColor(context, R.color.design_fab_stroke_end_outer_color);
            aVar.f34149i = color;
            aVar.f34150j = color2;
            aVar.f34151k = color3;
            aVar.f34152l = color4;
            float f10 = i10;
            if (aVar.h != f10) {
                aVar.h = f10;
                aVar.f34143b.setStrokeWidth(f10 * 1.3333f);
                aVar.f34154n = true;
                aVar.invalidateSelf();
            }
            if (colorStateList != null) {
                aVar.f34153m = colorStateList.getColorForState(aVar.getState(), aVar.f34153m);
            }
            aVar.f34156p = colorStateList;
            aVar.f34154n = true;
            aVar.invalidateSelf();
            this.f9336d = aVar;
            wc.a aVar2 = this.f9336d;
            aVar2.getClass();
            g gVar2 = this.f9334b;
            gVar2.getClass();
            drawable = new LayerDrawable(new Drawable[]{aVar2, gVar2});
        } else {
            this.f9336d = null;
            drawable = this.f9334b;
        }
        RippleDrawable rippleDrawable = new RippleDrawable(cd.a.c(colorStateList2), drawable, null);
        this.f9335c = rippleDrawable;
        this.f9337e = rippleDrawable;
    }

    @Override // com.google.android.material.floatingactionbutton.d
    public final void i() {
        q();
    }

    @Override // com.google.android.material.floatingactionbutton.d
    public final void k(float f10, float f11, float f12) {
        FloatingActionButton floatingActionButton = this.f9352v;
        if (floatingActionButton.getStateListAnimator() == this.N) {
            StateListAnimator stateListAnimator = new StateListAnimator();
            stateListAnimator.addState(d.H, r(f10, f12));
            stateListAnimator.addState(d.I, r(f10, f11));
            stateListAnimator.addState(d.J, r(f10, f11));
            stateListAnimator.addState(d.K, r(f10, f11));
            AnimatorSet animatorSet = new AnimatorSet();
            ArrayList arrayList = new ArrayList();
            arrayList.add(ObjectAnimator.ofFloat(floatingActionButton, "elevation", f10).setDuration(0L));
            arrayList.add(ObjectAnimator.ofFloat(floatingActionButton, (Property<FloatingActionButton, Float>) View.TRANSLATION_Z, 0.0f).setDuration(100L));
            animatorSet.playSequentially((Animator[]) arrayList.toArray(new Animator[0]));
            animatorSet.setInterpolator(d.C);
            stateListAnimator.addState(d.L, animatorSet);
            stateListAnimator.addState(d.M, r(0.0f, 0.0f));
            this.N = stateListAnimator;
            floatingActionButton.setStateListAnimator(stateListAnimator);
        }
        if (o()) {
            q();
        }
    }

    @Override // com.google.android.material.floatingactionbutton.d
    public final void m(ColorStateList colorStateList) {
        Drawable drawable = this.f9335c;
        if (drawable instanceof RippleDrawable) {
            ((RippleDrawable) drawable).setColor(cd.a.c(colorStateList));
        } else {
            super.m(colorStateList);
        }
    }

    @Override // com.google.android.material.floatingactionbutton.d
    public final boolean o() {
        boolean z10;
        if (FloatingActionButton.this.f9316s) {
            return true;
        }
        if (this.f9338f && this.f9352v.getSizeDimension() < this.f9342k) {
            z10 = false;
        } else {
            z10 = true;
        }
        if (!z10) {
            return true;
        }
        return false;
    }

    @NonNull
    public final AnimatorSet r(float f10, float f11) {
        AnimatorSet animatorSet = new AnimatorSet();
        FloatingActionButton floatingActionButton = this.f9352v;
        animatorSet.play(ObjectAnimator.ofFloat(floatingActionButton, "elevation", f10).setDuration(0L)).with(ObjectAnimator.ofFloat(floatingActionButton, (Property<FloatingActionButton, Float>) View.TRANSLATION_Z, f11).setDuration(100L));
        animatorSet.setInterpolator(d.C);
        return animatorSet;
    }

    @NonNull
    public final g s() {
        k kVar = this.f9333a;
        kVar.getClass();
        return new a(kVar);
    }

    @Override // com.google.android.material.floatingactionbutton.d
    public final void h() {
    }

    @Override // com.google.android.material.floatingactionbutton.d
    public final void p() {
    }

    @Override // com.google.android.material.floatingactionbutton.d
    public final void j(int[] iArr) {
    }
}
