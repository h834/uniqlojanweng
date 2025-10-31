package g2;

/* compiled from: Buffer.java */
/* loaded from: classes.dex */
public abstract class a {

    /* renamed from: a, reason: collision with root package name */
    public int f14546a;

    public /* synthetic */ a() {
    }

    public final void j(int i10) {
        this.f14546a = i10 | this.f14546a;
    }

    public final boolean l(int i10) {
        if ((this.f14546a & i10) == i10) {
            return true;
        }
        return false;
    }

    public final boolean m() {
        return l(Integer.MIN_VALUE);
    }
}
