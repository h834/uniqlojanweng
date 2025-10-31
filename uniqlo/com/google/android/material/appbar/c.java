package com.google.android.material.appbar;

import android.view.View;
import androidx.annotation.NonNull;
import w0.j;

/* compiled from: AppBarLayout.java */
/* loaded from: classes2.dex */
public final class c implements j {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ AppBarLayout f8981a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ boolean f8982b;

    public c(AppBarLayout appBarLayout, boolean z10) {
        this.f8981a = appBarLayout;
        this.f8982b = z10;
    }

    @Override // w0.j
    public final boolean a(@NonNull View view) {
        this.f8981a.setExpanded(this.f8982b);
        return true;
    }
}
