package f4;

import android.animation.ValueAnimator;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes.dex */
public final /* synthetic */ class l implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f13520a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f13521b;

    public /* synthetic */ l(Object obj, int i10) {
        this.f13520a = i10;
        this.f13521b = obj;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        int i10 = this.f13520a;
        Object obj = this.f13521b;
        switch (i10) {
            case 0:
                q qVar = (q) obj;
                qVar.getClass();
                qVar.b(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            default:
                jd.d dVar = (jd.d) obj;
                dVar.getClass();
                dVar.f17941d.setAlpha(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
        }
    }
}
