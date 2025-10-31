package jj;

import com.uniqlo.ja.catalogue.view.mobile.reviewlist.ReviewListActivity;
import dagger.android.a;

/* compiled from: DaggerAppComponent.java */
/* loaded from: classes2.dex */
public final class ia0 implements a.InterfaceC0159a {

    /* renamed from: a, reason: collision with root package name */
    public final t9 f18794a;

    public ia0(t9 t9Var) {
        this.f18794a = t9Var;
    }

    @Override // dagger.android.a.InterfaceC0159a
    public final dagger.android.a a(Object obj) {
        ReviewListActivity reviewListActivity = (ReviewListActivity) obj;
        reviewListActivity.getClass();
        return new ma0(this.f18794a, reviewListActivity);
    }
}
