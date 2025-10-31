package jj;

import com.fastretailing.uqpay.screens.cardlist.CardListActivity;
import dagger.android.a;

/* compiled from: DaggerAppComponent.java */
/* loaded from: classes2.dex */
public final class ua implements a.InterfaceC0159a {

    /* renamed from: a, reason: collision with root package name */
    public final t9 f19930a;

    public ua(t9 t9Var) {
        this.f19930a = t9Var;
    }

    @Override // dagger.android.a.InterfaceC0159a
    public final dagger.android.a a(Object obj) {
        ((CardListActivity) obj).getClass();
        return new gb(this.f19930a);
    }
}
