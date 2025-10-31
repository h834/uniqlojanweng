package com.uniqlo.ja.catalogue.screen.storelist;

import gk.b0;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* compiled from: StoreListUseCaseImpl.kt */
/* loaded from: classes2.dex */
public final class i extends ms.j implements Function0<Unit> {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ StoreListUseCaseImpl f10792a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f10793b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f10794c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f10795d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f10796e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f10797f;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ b0 f10798i;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ String f10799p;

    /* renamed from: q, reason: collision with root package name */
    public final /* synthetic */ Integer f10800q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(b0 b0Var, StoreListUseCaseImpl storeListUseCaseImpl, Integer num, String str, String str2, String str3, String str4, String str5, String str6) {
        super(0);
        this.f10792a = storeListUseCaseImpl;
        this.f10793b = str;
        this.f10794c = str2;
        this.f10795d = str3;
        this.f10796e = str4;
        this.f10797f = str5;
        this.f10798i = b0Var;
        this.f10799p = str6;
        this.f10800q = num;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Unit invoke() {
        this.f10792a.a4(this.f10793b, this.f10794c, this.f10795d, this.f10796e, this.f10797f, this.f10798i, this.f10799p, this.f10800q);
        return Unit.f21786a;
    }
}
