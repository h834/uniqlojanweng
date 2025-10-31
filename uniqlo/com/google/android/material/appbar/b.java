package com.google.android.material.appbar;

import android.view.View;
import androidx.annotation.NonNull;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.google.android.material.appbar.AppBarLayout;
import w0.j;

/* compiled from: AppBarLayout.java */
/* loaded from: classes2.dex */
public final class b implements j {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ CoordinatorLayout f8976a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ AppBarLayout f8977b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ View f8978c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f8979d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ AppBarLayout.BaseBehavior f8980e;

    public b(AppBarLayout.BaseBehavior baseBehavior, CoordinatorLayout coordinatorLayout, AppBarLayout appBarLayout, View view, int i10) {
        this.f8980e = baseBehavior;
        this.f8976a = coordinatorLayout;
        this.f8977b = appBarLayout;
        this.f8978c = view;
        this.f8979d = i10;
    }

    @Override // w0.j
    public final boolean a(@NonNull View view) {
        this.f8980e.o(this.f8976a, this.f8977b, this.f8978c, 0, this.f8979d, new int[]{0, 0}, 1);
        return true;
    }
}
