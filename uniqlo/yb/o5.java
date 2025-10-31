package yb;

/* compiled from: com.google.android.gms:play-services-measurement@@22.1.2 */
/* loaded from: classes.dex */
public abstract class o5 extends p5 {

    /* renamed from: d, reason: collision with root package name */
    public boolean f37186d;

    public o5(s5 s5Var) {
        super(s5Var);
        this.f37204c.f37293z++;
    }

    public final void m() {
        if (this.f37186d) {
        } else {
            throw new IllegalStateException("Not initialized");
        }
    }

    public final void n() {
        if (!this.f37186d) {
            o();
            this.f37204c.A++;
            this.f37186d = true;
            return;
        }
        throw new IllegalStateException("Can't initialize twice");
    }

    public abstract boolean o();
}
