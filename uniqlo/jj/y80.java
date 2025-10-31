package jj;

import com.uniqlo.ja.catalogue.view.mobile.personalization.personalizedstore.PersonalizedStoreActivity;
import dagger.android.a;

/* compiled from: DaggerAppComponent.java */
/* loaded from: classes2.dex */
public final class y80 implements a.InterfaceC0159a {

    /* renamed from: a, reason: collision with root package name */
    public final t9 f20210a;

    public y80(t9 t9Var) {
        this.f20210a = t9Var;
    }

    @Override // dagger.android.a.InterfaceC0159a
    public final dagger.android.a a(Object obj) {
        PersonalizedStoreActivity personalizedStoreActivity = (PersonalizedStoreActivity) obj;
        personalizedStoreActivity.getClass();
        return new m90(this.f20210a, personalizedStoreActivity);
    }
}
