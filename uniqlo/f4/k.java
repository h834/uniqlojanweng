package f4;

import android.animation.ValueAnimator;
import android.view.View;
import android.view.ViewGroup;
import com.google.android.material.internal.CheckableImageButton;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes.dex */
public final /* synthetic */ class k implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f13518a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f13519b;

    public /* synthetic */ k(Object obj, int i10) {
        this.f13518a = i10;
        this.f13519b = obj;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        int i10 = this.f13518a;
        Object obj = this.f13519b;
        switch (i10) {
            case 0:
                q qVar = (q) obj;
                qVar.getClass();
                qVar.b(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            case 1:
                q qVar2 = (q) obj;
                qVar2.getClass();
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                View view = qVar2.f13530b;
                if (view != null) {
                    view.setAlpha(floatValue);
                }
                ViewGroup viewGroup = qVar2.f13531c;
                if (viewGroup != null) {
                    viewGroup.setAlpha(floatValue);
                }
                ViewGroup viewGroup2 = qVar2.f13533e;
                if (viewGroup2 != null) {
                    viewGroup2.setAlpha(floatValue);
                    return;
                }
                return;
            default:
                jd.d dVar = (jd.d) obj;
                dVar.getClass();
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                CheckableImageButton checkableImageButton = dVar.f17941d;
                checkableImageButton.setScaleX(floatValue2);
                checkableImageButton.setScaleY(floatValue2);
                return;
        }
    }
}
