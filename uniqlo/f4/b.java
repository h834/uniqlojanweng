package f4;

import android.animation.ValueAnimator;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes.dex */
public final /* synthetic */ class b implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f13499a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f13500b;

    public /* synthetic */ b(Object obj, int i10) {
        this.f13499a = i10;
        this.f13500b = obj;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        int i10 = this.f13499a;
        Object obj = this.f13500b;
        switch (i10) {
            case 0:
                androidx.media3.ui.b bVar = (androidx.media3.ui.b) obj;
                bVar.getClass();
                bVar.N = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                bVar.invalidate(bVar.f5305a);
                return;
            default:
                jd.k kVar = (jd.k) obj;
                kVar.getClass();
                kVar.f17941d.setAlpha(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
        }
    }
}
