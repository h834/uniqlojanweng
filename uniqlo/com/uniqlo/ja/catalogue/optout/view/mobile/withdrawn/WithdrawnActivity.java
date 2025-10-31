package com.uniqlo.ja.catalogue.optout.view.mobile.withdrawn;

import android.os.Bundle;
import com.uniqlo.sg.catalogue.R;
import dagger.android.DispatchingAndroidInjector;
import hj.j;
import i.c;
import jj.je0;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kp.a;
import org.jetbrains.annotations.NotNull;
import qf.o;

/* compiled from: WithdrawnActivity.kt */
@Metadata
/* loaded from: classes2.dex */
public final class WithdrawnActivity extends c implements je0, a {

    /* renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ int f10661d = 0;

    /* renamed from: a, reason: collision with root package name */
    public DispatchingAndroidInjector<Object> f10662a;

    /* renamed from: b, reason: collision with root package name */
    public j f10663b;

    /* renamed from: c, reason: collision with root package name */
    public boolean f10664c;

    @Override // kp.a
    @NotNull
    public final dagger.android.a<Object> a() {
        DispatchingAndroidInjector<Object> dispatchingAndroidInjector = this.f10662a;
        if (dispatchingAndroidInjector != null) {
            return dispatchingAndroidInjector;
        }
        Intrinsics.k("androidInjector");
        throw null;
    }

    @Override // jj.je0
    public final boolean b() {
        return true;
    }

    @Override // jj.je0
    public final boolean e() {
        return false;
    }

    @Override // jj.je0
    public final String m() {
        return null;
    }

    @Override // jj.je0
    public final String n() {
        return null;
    }

    @Override // androidx.activity.k, android.app.Activity
    public final void onBackPressed() {
        finishAndRemoveTask();
    }

    @Override // androidx.fragment.app.v, androidx.activity.k, h0.e, android.app.Activity
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.activity_withdrawn);
        o.a().b(Boolean.TRUE);
    }

    @Override // i.c, androidx.fragment.app.v, android.app.Activity
    public final void onDestroy() {
        o.a().b(Boolean.FALSE);
        super.onDestroy();
    }

    @Override // androidx.fragment.app.v, android.app.Activity
    public final void onResume() {
        super.onResume();
        if (!this.f10664c) {
            j jVar = this.f10663b;
            if (jVar != null) {
                j.j(jVar, "/app/membership/app_withdrawal/completed", null, null, null, null, null, "membership", null, 190);
                this.f10664c = true;
            } else {
                Intrinsics.k("firebaseAnalyticsManager");
                throw null;
            }
        }
    }
}
