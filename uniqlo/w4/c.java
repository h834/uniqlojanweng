package w4;

import android.animation.Animator;
import w4.d;

/* compiled from: CircularProgressDrawable.java */
/* loaded from: classes.dex */
public final class c implements Animator.AnimatorListener {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ d.a f33903a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ d f33904b;

    public c(d dVar, d.a aVar) {
        this.f33904b = dVar;
        this.f33903a = aVar;
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationRepeat(Animator animator) {
        d dVar = this.f33904b;
        d.a aVar = this.f33903a;
        dVar.a(1.0f, aVar, true);
        aVar.f33923k = aVar.f33918e;
        aVar.f33924l = aVar.f33919f;
        aVar.f33925m = aVar.f33920g;
        aVar.a((aVar.f33922j + 1) % aVar.f33921i.length);
        if (dVar.f33913f) {
            dVar.f33913f = false;
            animator.cancel();
            animator.setDuration(1332L);
            animator.start();
            if (aVar.f33926n) {
                aVar.f33926n = false;
                return;
            }
            return;
        }
        dVar.f33912e += 1.0f;
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        this.f33904b.f33912e = 0.0f;
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
    }
}
