package androidx.lifecycle;

/* compiled from: MutableLiveData.java */
/* loaded from: classes.dex */
public class x<T> extends w<T> {
    @Override // androidx.lifecycle.w
    public void h(T t7) {
        super.h(t7);
    }

    public final void i(T t7) {
        boolean z10;
        synchronized (this.f3776a) {
            if (this.f3781f == w.f3775k) {
                z10 = true;
            } else {
                z10 = false;
            }
            this.f3781f = t7;
        }
        if (z10) {
            o.c.a().b(this.f3784j);
        }
    }
}
