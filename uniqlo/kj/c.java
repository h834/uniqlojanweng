package kj;

import com.fastretailing.data.account.entity.Account;
import com.fastretailing.data.account.entity.AccountLinkageResult;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ConditionalDataManagerModule_ProvideAccountDataManagerForPaymentV2Factory.java */
/* loaded from: classes2.dex */
public final class c implements lp.b<l7.a<x9.b, x9.a>> {

    /* renamed from: a, reason: collision with root package name */
    public final wr.a<l7.g0> f20905a;

    /* renamed from: b, reason: collision with root package name */
    public final wr.a<l7.i0> f20906b;

    /* renamed from: c, reason: collision with root package name */
    public final wr.a<w7.x<x9.b, Account>> f20907c;

    /* renamed from: d, reason: collision with root package name */
    public final wr.a<y7.a> f20908d;

    /* renamed from: e, reason: collision with root package name */
    public final wr.a<w7.x<x9.a, Pair<Boolean, AccountLinkageResult>>> f20909e;

    /* renamed from: f, reason: collision with root package name */
    public final wr.a<a8.f> f20910f;

    /* renamed from: g, reason: collision with root package name */
    public final wr.a<w7.a> f20911g;
    public final wr.a<q8.b> h;

    public c(lp.d dVar, lp.d dVar2, lp.d dVar3, lp.d dVar4, lp.d dVar5, lp.d dVar6, lp.d dVar7, lp.d dVar8) {
        this.f20905a = dVar;
        this.f20906b = dVar2;
        this.f20907c = dVar3;
        this.f20908d = dVar4;
        this.f20909e = dVar5;
        this.f20910f = dVar6;
        this.f20911g = dVar7;
        this.h = dVar8;
    }

    @Override // wr.a
    public final Object get() {
        l7.g0 remote = this.f20905a.get();
        l7.i0 local = this.f20906b.get();
        w7.x<x9.b, Account> memberMapper = this.f20907c.get();
        y7.a cookieDataManager = this.f20908d.get();
        w7.x<x9.a, Pair<Boolean, AccountLinkageResult>> accountSettingMapper = this.f20909e.get();
        a8.f devicesDataManager = this.f20910f.get();
        w7.a apiErrorHandler = this.f20911g.get();
        q8.b accountPreferencesDataManager = this.h.get();
        Intrinsics.checkNotNullParameter(remote, "remote");
        Intrinsics.checkNotNullParameter(local, "local");
        Intrinsics.checkNotNullParameter(memberMapper, "memberMapper");
        Intrinsics.checkNotNullParameter(cookieDataManager, "cookieDataManager");
        Intrinsics.checkNotNullParameter(accountSettingMapper, "accountSettingMapper");
        Intrinsics.checkNotNullParameter(devicesDataManager, "devicesDataManager");
        Intrinsics.checkNotNullParameter(apiErrorHandler, "apiErrorHandler");
        Intrinsics.checkNotNullParameter(accountPreferencesDataManager, "accountPreferencesDataManager");
        return new l7.e0(remote, local, apiErrorHandler, memberMapper, accountSettingMapper, cookieDataManager, devicesDataManager, accountPreferencesDataManager);
    }
}
