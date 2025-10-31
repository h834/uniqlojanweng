package jj;

import com.uniqlo.ja.catalogue.optout.view.mobile.withdrawn.WithdrawnActivity;

/* compiled from: DaggerAppComponent.java */
/* loaded from: classes2.dex */
public final class ge0 implements dagger.android.a {

    /* renamed from: a, reason: collision with root package name */
    public final t9 f18655a;

    public ge0(t9 t9Var) {
        this.f18655a = t9Var;
    }

    @Override // dagger.android.a
    public final void f(Object obj) {
        WithdrawnActivity withdrawnActivity = (WithdrawnActivity) obj;
        t9 t9Var = this.f18655a;
        withdrawnActivity.f10662a = t9Var.e();
        withdrawnActivity.f10663b = t9Var.J.get();
    }
}
