package com.uniqlo.ja.catalogue.screen.storelist;

import com.uniqlo.ja.catalogue.screen.storelist.StoreListUseCaseImpl;
import dr.r;
import gk.b0;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import lj.o0;
import pm.c0;
import v8.a;

/* compiled from: StoreListUseCaseImpl.kt */
/* loaded from: classes2.dex */
public final class l<T, R> implements yq.j {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f10803a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f10804b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f10805c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ b0 f10806d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f10807e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Integer f10808f;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ StoreListUseCaseImpl f10809i;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ String f10810p;

    /* renamed from: q, reason: collision with root package name */
    public final /* synthetic */ String f10811q;

    public l(b0 b0Var, StoreListUseCaseImpl storeListUseCaseImpl, Integer num, String str, String str2, String str3, String str4, String str5, String str6) {
        this.f10803a = str;
        this.f10804b = str2;
        this.f10805c = str3;
        this.f10806d = b0Var;
        this.f10807e = str4;
        this.f10808f = num;
        this.f10809i = storeListUseCaseImpl;
        this.f10810p = str5;
        this.f10811q = str6;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // yq.j
    public final Object apply(Object obj) {
        Boolean bool;
        a.b bVar;
        String str;
        String str2;
        a.f fVar;
        int i10;
        String str3;
        wq.b c10;
        boolean z10;
        Pair it = (Pair) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        StoreListUseCaseImpl.a aVar = new StoreListUseCaseImpl.a(this.f10803a, it, this.f10804b, this.f10805c, this.f10806d, this.f10807e, this.f10808f);
        StoreListUseCaseImpl storeListUseCaseImpl = this.f10809i;
        if (!Intrinsics.a(storeListUseCaseImpl.f10676p, aVar)) {
            storeListUseCaseImpl.f10675o = null;
        }
        storeListUseCaseImpl.f10676p = aVar;
        jm.c cVar = storeListUseCaseImpl.f10675o;
        if (cVar != null) {
            if (cVar.f20432a <= cVar.f20433b.size()) {
                z10 = true;
            } else {
                z10 = false;
            }
            bool = Boolean.valueOf(z10);
        } else {
            bool = null;
        }
        if (Intrinsics.a(bool, Boolean.TRUE)) {
            c10 = dr.f.f12276a;
        } else {
            v8.a<am.f, jm.c, jm.b, qm.f> aVar2 = storeListUseCaseImpl.f10668g;
            String str4 = this.f10810p;
            String str5 = this.f10803a;
            String str6 = this.f10811q;
            a.b.C0473a c0473a = a.b.Companion;
            boolean E = storeListUseCaseImpl.f10674n.E();
            c0473a.getClass();
            if (E) {
                bVar = a.b.KILOMETERS;
            } else {
                bVar = a.b.MILES;
            }
            Double d5 = (Double) it.f21784a;
            if (d5 != null) {
                str = d5.toString();
            } else {
                str = null;
            }
            Double d10 = (Double) it.f21785b;
            if (d10 != null) {
                str2 = d10.toString();
            } else {
                str2 = null;
            }
            String str7 = this.f10804b;
            String str8 = this.f10805c;
            b0 b0Var = this.f10806d;
            if (b0Var != null) {
                fVar = b0Var.toEntityType();
            } else {
                fVar = null;
            }
            String str9 = this.f10807e;
            Integer num = this.f10808f;
            jm.c cVar2 = storeListUseCaseImpl.f10675o;
            if (cVar2 != null) {
                i10 = cVar2.f20433b.size();
            } else {
                i10 = 0;
            }
            String str10 = this.f10803a;
            if (str10 != null) {
                str3 = o0.k(str10);
            } else {
                str3 = null;
            }
            if (str3 == null) {
                str3 = "";
            }
            c10 = a.C0472a.c(aVar2, str4, str5, str6, bVar, str, str2, str7, str8, fVar, str9, num, 20, i10, str3, 2339584);
        }
        return new r(c10.o(storeListUseCaseImpl.f14800a), k.f10802a).f(new c0(storeListUseCaseImpl, 1));
    }
}
