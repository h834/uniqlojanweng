package com.uniqlo.ja.catalogue.view.mobile.home;

import an.e1;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import ms.j;

/* compiled from: HomeActivity.kt */
/* loaded from: classes2.dex */
public final class a extends j implements Function0<Unit> {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ HomeActivity f10949a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ e1 f10950b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(HomeActivity homeActivity, e1 e1Var) {
        super(0);
        this.f10949a = homeActivity;
        this.f10950b = e1Var;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Unit invoke() {
        e1 tab = this.f10950b;
        Intrinsics.checkNotNullExpressionValue(tab, "$tab");
        int i10 = HomeActivity.O;
        this.f10949a.G(tab);
        return Unit.f21786a;
    }
}
