package ec;

import android.animation.Animator;
import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import androidx.annotation.NonNull;

/* compiled from: MotionTiming.java */
/* loaded from: classes2.dex */
public final class i {

    /* renamed from: a, reason: collision with root package name */
    public final long f12781a;

    /* renamed from: b, reason: collision with root package name */
    public final long f12782b;

    /* renamed from: c, reason: collision with root package name */
    public final TimeInterpolator f12783c;

    /* renamed from: d, reason: collision with root package name */
    public int f12784d;

    /* renamed from: e, reason: collision with root package name */
    public int f12785e;

    public i(long j10) {
        this.f12781a = 0L;
        this.f12782b = 300L;
        this.f12783c = null;
        this.f12784d = 0;
        this.f12785e = 1;
        this.f12781a = j10;
        this.f12782b = 150L;
    }

    public final void a(@NonNull Animator animator) {
        animator.setStartDelay(this.f12781a);
        animator.setDuration(this.f12782b);
        animator.setInterpolator(b());
        if (animator instanceof ValueAnimator) {
            ValueAnimator valueAnimator = (ValueAnimator) animator;
            valueAnimator.setRepeatCount(this.f12784d);
            valueAnimator.setRepeatMode(this.f12785e);
        }
    }

    public final TimeInterpolator b() {
        TimeInterpolator timeInterpolator = this.f12783c;
        if (timeInterpolator == null) {
            return a.f12768b;
        }
        return timeInterpolator;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof i)) {
            return false;
        }
        i iVar = (i) obj;
        if (this.f12781a != iVar.f12781a || this.f12782b != iVar.f12782b || this.f12784d != iVar.f12784d || this.f12785e != iVar.f12785e) {
            return false;
        }
        return b().getClass().equals(iVar.b().getClass());
    }

    public final int hashCode() {
        long j10 = this.f12781a;
        long j11 = this.f12782b;
        return ((((b().getClass().hashCode() + (((((int) (j10 ^ (j10 >>> 32))) * 31) + ((int) ((j11 >>> 32) ^ j11))) * 31)) * 31) + this.f12784d) * 31) + this.f12785e;
    }

    @NonNull
    public final String toString() {
        StringBuilder sb2 = new StringBuilder("\n");
        sb2.append(i.class.getName());
        sb2.append('{');
        sb2.append(Integer.toHexString(System.identityHashCode(this)));
        sb2.append(" delay: ");
        sb2.append(this.f12781a);
        sb2.append(" duration: ");
        sb2.append(this.f12782b);
        sb2.append(" interpolator: ");
        sb2.append(b().getClass());
        sb2.append(" repeatCount: ");
        sb2.append(this.f12784d);
        sb2.append(" repeatMode: ");
        return a0.f.k(sb2, this.f12785e, "}\n");
    }

    public i(long j10, long j11, @NonNull TimeInterpolator timeInterpolator) {
        this.f12781a = 0L;
        this.f12782b = 300L;
        this.f12783c = null;
        this.f12784d = 0;
        this.f12785e = 1;
        this.f12781a = j10;
        this.f12782b = j11;
        this.f12783c = timeInterpolator;
    }
}
