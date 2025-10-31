package com.uniqlo.ja.catalogue.view.mobile.forceupdate;

import android.os.Bundle;
import androidx.fragment.app.h0;
import com.uniqlo.sg.catalogue.R;
import dagger.android.DispatchingAndroidInjector;
import i.c;
import jj.he0;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import zr.o;

/* compiled from: ForceUpdateActivity.kt */
@Metadata
/* loaded from: classes2.dex */
public final class ForceUpdateActivity extends c implements kp.a, he0 {

    /* renamed from: a, reason: collision with root package name */
    public DispatchingAndroidInjector<Object> f10887a;

    /* renamed from: b, reason: collision with root package name */
    public wi.a f10888b;

    @Override // kp.a
    @NotNull
    public final dagger.android.a<Object> a() {
        DispatchingAndroidInjector<Object> dispatchingAndroidInjector = this.f10887a;
        if (dispatchingAndroidInjector != null) {
            return dispatchingAndroidInjector;
        }
        Intrinsics.k("androidInjector");
        throw null;
    }

    @Override // jj.he0
    @NotNull
    public final wi.a f() {
        wi.a aVar = this.f10888b;
        if (aVar != null) {
            return aVar;
        }
        Intrinsics.k("fragNavController");
        throw null;
    }

    @Override // androidx.activity.k, android.app.Activity
    public final void onBackPressed() {
        finishAndRemoveTask();
    }

    @Override // androidx.fragment.app.v, androidx.activity.k, h0.e, android.app.Activity
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.activity_force_update);
        h0 supportFragmentManager = getSupportFragmentManager();
        Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
        wi.a aVar = new wi.a(supportFragmentManager, R.id.fragment_container);
        a.f10889n0.getClass();
        aVar.p(o.b(new a()));
        wi.a.k(aVar, bundle);
        this.f10888b = aVar;
        qf.o.a().b(Boolean.TRUE);
    }

    @Override // i.c, androidx.fragment.app.v, android.app.Activity
    public final void onDestroy() {
        qf.o.a().b(Boolean.FALSE);
        super.onDestroy();
    }
}
