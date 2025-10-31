package com.fastretailing.uqpay.screens.cardlist;

import android.os.Bundle;
import com.uniqlo.sg.catalogue.R;
import dagger.android.DispatchingAndroidInjector;
import h1.g;
import h1.v;
import i.c;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kp.a;
import o9.s;
import org.jetbrains.annotations.NotNull;
import p9.v0;

/* compiled from: CardListActivity.kt */
@Metadata
/* loaded from: classes.dex */
public final class CardListActivity extends c implements a, s {

    /* renamed from: a, reason: collision with root package name */
    public DispatchingAndroidInjector<Object> f8284a;

    @Override // kp.a
    @NotNull
    public final dagger.android.a<Object> a() {
        DispatchingAndroidInjector<Object> dispatchingAndroidInjector = this.f8284a;
        if (dispatchingAndroidInjector != null) {
            return dispatchingAndroidInjector;
        }
        Intrinsics.k("androidInjector");
        throw null;
    }

    @Override // o9.s
    public final int j() {
        return R.id.card_list_container;
    }

    @Override // androidx.fragment.app.v, androidx.activity.k, h0.e, android.app.Activity
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        v c10 = g.c(this, R.layout.lib_payment_activity_card_list);
        Intrinsics.checkNotNullExpressionValue(c10, "setContentView(...)");
        if (bundle == null) {
            y9.c.a(this, R.id.card_list_container, new v0());
        } else {
            vt.a.f33658a.a("Activity has been recreated", new Object[0]);
            finish();
        }
    }
}
