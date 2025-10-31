package com.uniqlo.ja.catalogue.screen.storelist;

import gk.b0;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* compiled from: StoreListUseCaseImpl.kt */
/* loaded from: classes2.dex */
public final class e extends ms.j implements Function0<Unit> {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ StoreListUseCaseImpl f10768a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f10769b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f10770c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f10771d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f10772e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f10773f;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ b0 f10774i;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ String f10775p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(StoreListUseCaseImpl storeListUseCaseImpl, String str, String str2, String str3, String str4, String str5, b0 b0Var, String str6) {
        super(0);
        this.f10768a = storeListUseCaseImpl;
        this.f10769b = str;
        this.f10770c = str2;
        this.f10771d = str3;
        this.f10772e = str4;
        this.f10773f = str5;
        this.f10774i = b0Var;
        this.f10775p = str6;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Unit invoke() {
        this.f10768a.m5(this.f10769b, this.f10770c, this.f10771d, this.f10772e, this.f10773f, this.f10774i, this.f10775p, null);
        return Unit.f21786a;
    }
}
