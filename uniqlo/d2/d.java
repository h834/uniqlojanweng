package d2;

/* compiled from: ConditionVariable.java */
/* loaded from: classes.dex */
public final class d {

    /* renamed from: a, reason: collision with root package name */
    public boolean f11304a;

    public d() {
    }

    public final synchronized boolean a() {
        if (this.f11304a) {
            return false;
        }
        this.f11304a = true;
        notifyAll();
        return true;
    }

    public d(int i10) {
    }
}
