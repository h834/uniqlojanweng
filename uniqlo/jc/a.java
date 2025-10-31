package jc;

import android.animation.ValueAnimator;
import androidx.annotation.NonNull;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import ed.g;

/* compiled from: BottomSheetBehavior.java */
/* loaded from: classes2.dex */
public final class a implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ BottomSheetBehavior f17897a;

    public a(BottomSheetBehavior bottomSheetBehavior) {
        this.f17897a = bottomSheetBehavior;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(@NonNull ValueAnimator valueAnimator) {
        float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        ed.g gVar = this.f17897a.f9050q;
        if (gVar != null) {
            g.b bVar = gVar.f12790a;
            if (bVar.f12816j != floatValue) {
                bVar.f12816j = floatValue;
                gVar.f12794e = true;
                gVar.invalidateSelf();
            }
        }
    }
}
