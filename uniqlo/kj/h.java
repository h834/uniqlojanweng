package kj;

import android.content.SharedPreferences;
import cn.b;
import com.fastretailing.data.cms.entity.CmsInfoChildren;
import com.fastretailing.data.cms.entity.CmsInfoResultSpa;
import com.fastretailing.data.cms.entity.CmsInfoResultSpaList;
import com.fastretailing.data.cms.entity.CmsMembershipBannerSpa;
import com.fastretailing.data.cms.entity.CmsV2;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ConditionalDataManagerModule_ProvideCmsDataManagerFactory.java */
/* loaded from: classes2.dex */
public final class h implements lp.b<s7.a<sk.w, hl.h, bk.a, hl.a, hl.d>> {

    /* renamed from: a, reason: collision with root package name */
    public final wr.a<an.a0> f21013a;

    /* renamed from: b, reason: collision with root package name */
    public final wr.a<s7.i> f21014b;

    /* renamed from: c, reason: collision with root package name */
    public final wr.a<s7.j> f21015c;

    /* renamed from: d, reason: collision with root package name */
    public final wr.a<s7.k> f21016d;

    /* renamed from: e, reason: collision with root package name */
    public final wr.a<w7.x<sk.w, CmsV2>> f21017e;

    /* renamed from: f, reason: collision with root package name */
    public final wr.a<w7.x<sk.w, u7.a>> f21018f;

    /* renamed from: g, reason: collision with root package name */
    public final wr.a<w7.x<bk.a, sk.w>> f21019g;
    public final wr.a<w7.x<sk.w, CmsInfoResultSpaList>> h;

    /* renamed from: i, reason: collision with root package name */
    public final wr.a<w7.x<hl.h, CmsInfoChildren>> f21020i;

    /* renamed from: j, reason: collision with root package name */
    public final wr.a<w7.x<hl.a, CmsMembershipBannerSpa>> f21021j;

    /* renamed from: k, reason: collision with root package name */
    public final wr.a<w7.x<hl.d, CmsInfoResultSpa>> f21022k;

    /* renamed from: l, reason: collision with root package name */
    public final wr.a<SharedPreferences> f21023l;

    /* renamed from: m, reason: collision with root package name */
    public final wr.a<a8.f> f21024m;

    public h(lp.d dVar, lp.d dVar2, lp.d dVar3, lp.d dVar4, lp.d dVar5, lp.d dVar6, lp.d dVar7, lp.d dVar8, lp.d dVar9, lp.d dVar10, lp.d dVar11, lp.d dVar12, lp.d dVar13) {
        this.f21013a = dVar;
        this.f21014b = dVar2;
        this.f21015c = dVar3;
        this.f21016d = dVar4;
        this.f21017e = dVar5;
        this.f21018f = dVar6;
        this.f21019g = dVar7;
        this.h = dVar8;
        this.f21020i = dVar9;
        this.f21021j = dVar10;
        this.f21022k = dVar11;
        this.f21023l = dVar12;
        this.f21024m = dVar13;
    }

    @Override // wr.a
    public final Object get() {
        an.a0 config = this.f21013a.get();
        s7.i local = this.f21014b.get();
        s7.j remoteNormal = this.f21015c.get();
        s7.k remoteResponsive = this.f21016d.get();
        w7.x<sk.w, CmsV2> cmsMapper = this.f21017e.get();
        w7.x<sk.w, u7.a> cmsMapperEr = this.f21018f.get();
        w7.x<bk.a, sk.w> cmsToCategoryMapper = this.f21019g.get();
        w7.x<sk.w, CmsInfoResultSpaList> cmsMapperSpa = this.h.get();
        w7.x<hl.h, CmsInfoChildren> tickerMapper = this.f21020i.get();
        w7.x<hl.a, CmsMembershipBannerSpa> bannerMapper = this.f21021j.get();
        w7.x<hl.d, CmsInfoResultSpa> pdpTickerMapper = this.f21022k.get();
        SharedPreferences sharedPreferences = this.f21023l.get();
        a8.f devicesDataManager = this.f21024m.get();
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(local, "local");
        Intrinsics.checkNotNullParameter(remoteNormal, "remoteNormal");
        Intrinsics.checkNotNullParameter(remoteResponsive, "remoteResponsive");
        Intrinsics.checkNotNullParameter(cmsMapper, "cmsMapper");
        Intrinsics.checkNotNullParameter(cmsMapperEr, "cmsMapperEr");
        Intrinsics.checkNotNullParameter(cmsToCategoryMapper, "cmsToCategoryMapper");
        Intrinsics.checkNotNullParameter(cmsMapperSpa, "cmsMapperSpa");
        Intrinsics.checkNotNullParameter(tickerMapper, "tickerMapper");
        Intrinsics.checkNotNullParameter(bannerMapper, "bannerMapper");
        Intrinsics.checkNotNullParameter(pdpTickerMapper, "pdpTickerMapper");
        Intrinsics.checkNotNullParameter(sharedPreferences, "sharedPreferences");
        Intrinsics.checkNotNullParameter(devicesDataManager, "devicesDataManager");
        if (config.Z()) {
            return new s7.d(local, remoteResponsive, cmsMapperSpa, cmsToCategoryMapper, tickerMapper, bannerMapper, sharedPreferences, Intrinsics.a(b.c.f7565a, b.C0092b.f7564a));
        }
        return new s7.b(local, remoteNormal, cmsMapper, cmsMapperEr, sharedPreferences, devicesDataManager, pdpTickerMapper);
    }
}
