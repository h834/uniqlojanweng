package yb;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@22.1.2 */
/* loaded from: classes.dex */
public abstract class y2 extends hb.b {

    /* renamed from: c, reason: collision with root package name */
    public boolean f37446c;

    public y2(d2 d2Var) {
        super(d2Var);
        ((d2) this.f15764b).M++;
    }

    public final void j() {
        if (this.f37446c) {
        } else {
            throw new IllegalStateException("Not initialized");
        }
    }

    public final void k() {
        if (!this.f37446c) {
            if (!l()) {
                ((d2) this.f15764b).O.incrementAndGet();
                this.f37446c = true;
                return;
            }
            return;
        }
        throw new IllegalStateException("Can't initialize twice");
    }

    public abstract boolean l();
}
