package com.uniqlo.ja.catalogue.view.mobile.product.styling;

import dagger.android.DispatchingAndroidInjector;
import i.c;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kp.a;
import org.jetbrains.annotations.NotNull;
import xl.e1;

/* compiled from: StylingDetailActivity.kt */
@Metadata
/* loaded from: classes2.dex */
public final class StylingDetailActivity extends c implements a {

    /* renamed from: a, reason: collision with root package name */
    public DispatchingAndroidInjector<Object> f11028a;

    /* renamed from: b, reason: collision with root package name */
    @NotNull
    public final String f11029b = "";

    /* renamed from: c, reason: collision with root package name */
    @NotNull
    public final e1 f11030c = e1.BOOK;

    @Override // kp.a
    @NotNull
    public final dagger.android.a<Object> a() {
        DispatchingAndroidInjector<Object> dispatchingAndroidInjector = this.f11028a;
        if (dispatchingAndroidInjector != null) {
            return dispatchingAndroidInjector;
        }
        Intrinsics.k("androidInjector");
        throw null;
    }
}
