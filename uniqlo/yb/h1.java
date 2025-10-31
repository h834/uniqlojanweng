package yb;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@22.1.2 */
/* loaded from: classes.dex */
public abstract class h1 extends i0 {

    /* renamed from: c, reason: collision with root package name */
    public boolean f36979c;

    public h1(d2 d2Var) {
        super(d2Var);
        ((d2) this.f15764b).M++;
    }

    public final void p() {
        if (this.f36979c) {
        } else {
            throw new IllegalStateException("Not initialized");
        }
    }

    public final void q() {
        if (!this.f36979c) {
            if (!r()) {
                ((d2) this.f15764b).O.incrementAndGet();
                this.f36979c = true;
                return;
            }
            return;
        }
        throw new IllegalStateException("Can't initialize twice");
    }

    public abstract boolean r();
}
