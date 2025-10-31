package g6;

import android.animation.Animator;
import android.graphics.PointF;
import android.view.Choreographer;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArraySet;
import mp.t;

/* compiled from: LottieValueAnimator.java */
/* loaded from: classes.dex */
public final class d extends a implements Choreographer.FrameCallback {

    /* renamed from: r, reason: collision with root package name */
    public u5.c f14638r;

    /* renamed from: c, reason: collision with root package name */
    public float f14631c = 1.0f;

    /* renamed from: d, reason: collision with root package name */
    public boolean f14632d = false;

    /* renamed from: e, reason: collision with root package name */
    public long f14633e = 0;

    /* renamed from: f, reason: collision with root package name */
    public float f14634f = 0.0f;

    /* renamed from: i, reason: collision with root package name */
    public int f14635i = 0;

    /* renamed from: p, reason: collision with root package name */
    public float f14636p = -2.1474836E9f;

    /* renamed from: q, reason: collision with root package name */
    public float f14637q = 2.1474836E9f;

    /* renamed from: s, reason: collision with root package name */
    public boolean f14639s = false;

    public final float c() {
        u5.c cVar = this.f14638r;
        if (cVar == null) {
            return 0.0f;
        }
        float f10 = this.f14637q;
        if (f10 == 2.1474836E9f) {
            return cVar.f32060l;
        }
        return f10;
    }

    @Override // android.animation.ValueAnimator, android.animation.Animator
    public final void cancel() {
        Iterator it = this.f14628b.iterator();
        while (it.hasNext()) {
            ((Animator.AnimatorListener) it.next()).onAnimationCancel(this);
        }
        f(true);
    }

    public final float d() {
        u5.c cVar = this.f14638r;
        if (cVar == null) {
            return 0.0f;
        }
        float f10 = this.f14636p;
        if (f10 == -2.1474836E9f) {
            return cVar.f32059k;
        }
        return f10;
    }

    @Override // android.view.Choreographer.FrameCallback
    public final void doFrame(long j10) {
        boolean z10;
        float d5;
        float c10;
        if (this.f14639s) {
            f(false);
            Choreographer.getInstance().postFrameCallback(this);
        }
        u5.c cVar = this.f14638r;
        if (cVar != null && this.f14639s) {
            long j11 = this.f14633e;
            long j12 = 0;
            if (j11 != 0) {
                j12 = j10 - j11;
            }
            float abs = ((float) j12) / ((1.0E9f / cVar.f32061m) / Math.abs(this.f14631c));
            float f10 = this.f14634f;
            if (e()) {
                abs = -abs;
            }
            float f11 = f10 + abs;
            this.f14634f = f11;
            float d10 = d();
            float c11 = c();
            PointF pointF = f.f14641a;
            if (f11 >= d10 && f11 <= c11) {
                z10 = true;
            } else {
                z10 = false;
            }
            boolean z11 = !z10;
            this.f14634f = f.b(this.f14634f, d(), c());
            this.f14633e = j10;
            b();
            if (z11) {
                int repeatCount = getRepeatCount();
                CopyOnWriteArraySet copyOnWriteArraySet = this.f14628b;
                if (repeatCount != -1 && this.f14635i >= getRepeatCount()) {
                    if (this.f14631c < 0.0f) {
                        c10 = d();
                    } else {
                        c10 = c();
                    }
                    this.f14634f = c10;
                    f(true);
                    boolean e10 = e();
                    Iterator it = copyOnWriteArraySet.iterator();
                    while (it.hasNext()) {
                        ((Animator.AnimatorListener) it.next()).onAnimationEnd(this, e10);
                    }
                } else {
                    Iterator it2 = copyOnWriteArraySet.iterator();
                    while (it2.hasNext()) {
                        ((Animator.AnimatorListener) it2.next()).onAnimationRepeat(this);
                    }
                    this.f14635i++;
                    if (getRepeatMode() == 2) {
                        this.f14632d = !this.f14632d;
                        this.f14631c = -this.f14631c;
                    } else {
                        if (e()) {
                            d5 = c();
                        } else {
                            d5 = d();
                        }
                        this.f14634f = d5;
                    }
                    this.f14633e = j10;
                }
            }
            if (this.f14638r != null) {
                float f12 = this.f14634f;
                if (f12 < this.f14636p || f12 > this.f14637q) {
                    throw new IllegalStateException(String.format("Frame must be [%f,%f]. It is %f", Float.valueOf(this.f14636p), Float.valueOf(this.f14637q), Float.valueOf(this.f14634f)));
                }
            }
            t.p();
        }
    }

    public final boolean e() {
        if (this.f14631c < 0.0f) {
            return true;
        }
        return false;
    }

    public final void f(boolean z10) {
        Choreographer.getInstance().removeFrameCallback(this);
        if (z10) {
            this.f14639s = false;
        }
    }

    public final void g(float f10) {
        if (this.f14634f == f10) {
            return;
        }
        this.f14634f = f.b(f10, d(), c());
        this.f14633e = 0L;
        b();
    }

    @Override // android.animation.ValueAnimator
    public final float getAnimatedFraction() {
        float d5;
        float c10;
        float d10;
        if (this.f14638r == null) {
            return 0.0f;
        }
        if (e()) {
            d5 = c() - this.f14634f;
            c10 = c();
            d10 = d();
        } else {
            d5 = this.f14634f - d();
            c10 = c();
            d10 = d();
        }
        return d5 / (c10 - d10);
    }

    @Override // android.animation.ValueAnimator
    public final Object getAnimatedValue() {
        float f10;
        u5.c cVar = this.f14638r;
        if (cVar == null) {
            f10 = 0.0f;
        } else {
            float f11 = this.f14634f;
            float f12 = cVar.f32059k;
            f10 = (f11 - f12) / (cVar.f32060l - f12);
        }
        return Float.valueOf(f10);
    }

    @Override // android.animation.ValueAnimator, android.animation.Animator
    public final long getDuration() {
        if (this.f14638r == null) {
            return 0L;
        }
        return r0.b();
    }

    public final void i(float f10, float f11) {
        float f12;
        float f13;
        if (f10 <= f11) {
            u5.c cVar = this.f14638r;
            if (cVar == null) {
                f12 = -3.4028235E38f;
            } else {
                f12 = cVar.f32059k;
            }
            if (cVar == null) {
                f13 = Float.MAX_VALUE;
            } else {
                f13 = cVar.f32060l;
            }
            this.f14636p = f.b(f10, f12, f13);
            this.f14637q = f.b(f11, f12, f13);
            g((int) f.b(this.f14634f, f10, f11));
            return;
        }
        throw new IllegalArgumentException(String.format("minFrame (%s) must be <= maxFrame (%s)", Float.valueOf(f10), Float.valueOf(f11)));
    }

    @Override // android.animation.ValueAnimator, android.animation.Animator
    public final boolean isRunning() {
        return this.f14639s;
    }

    @Override // android.animation.ValueAnimator
    public final void setRepeatMode(int i10) {
        super.setRepeatMode(i10);
        if (i10 != 2 && this.f14632d) {
            this.f14632d = false;
            this.f14631c = -this.f14631c;
        }
    }
}
