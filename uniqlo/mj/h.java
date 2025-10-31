package mj;

import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;

/* compiled from: OnRefreshListener.java */
/* loaded from: classes2.dex */
public final class h implements SwipeRefreshLayout.f {

    /* renamed from: a, reason: collision with root package name */
    public final a f23233a;

    /* renamed from: b, reason: collision with root package name */
    public final int f23234b;

    /* compiled from: OnRefreshListener.java */
    /* loaded from: classes2.dex */
    public interface a {
        void d(int i10);
    }

    public h(a aVar, int i10) {
        this.f23233a = aVar;
        this.f23234b = i10;
    }

    @Override // androidx.swiperefreshlayout.widget.SwipeRefreshLayout.f
    public final void l() {
        this.f23233a.d(this.f23234b);
    }
}
