package s7;

import com.fastretailing.data.cms.entity.CmsInfoResultSpa;
import com.fastretailing.data.common.entity.SPAResponseT;
import hr.a0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import w7.x;

/* compiled from: CmsInfoDataManagerV2Impl.kt */
/* loaded from: classes.dex */
public final class g<BUSINESS_MODEL> implements e<BUSINESS_MODEL> {

    /* renamed from: a, reason: collision with root package name */
    @NotNull
    public final k f30554a;

    /* renamed from: b, reason: collision with root package name */
    @NotNull
    public final x<BUSINESS_MODEL, CmsInfoResultSpa> f30555b;

    /* renamed from: c, reason: collision with root package name */
    @NotNull
    public final tr.b<BUSINESS_MODEL> f30556c;

    /* compiled from: CmsInfoDataManagerV2Impl.kt */
    /* loaded from: classes.dex */
    public static final class a<T> implements yq.e {

        /* renamed from: a, reason: collision with root package name */
        public final /* synthetic */ g<BUSINESS_MODEL> f30557a;

        public a(g<BUSINESS_MODEL> gVar) {
            this.f30557a = gVar;
        }

        @Override // yq.e
        public final void accept(Object obj) {
            SPAResponseT it = (SPAResponseT) obj;
            Intrinsics.checkNotNullParameter(it, "it");
            CmsInfoResultSpa cmsInfoResultSpa = (CmsInfoResultSpa) it.getResult();
            if (cmsInfoResultSpa != null) {
                g<BUSINESS_MODEL> gVar = this.f30557a;
                gVar.f30556c.c(gVar.f30555b.a(cmsInfoResultSpa));
            }
        }
    }

    public g(@NotNull k remote, @NotNull x<BUSINESS_MODEL, CmsInfoResultSpa> mapper) {
        Intrinsics.checkNotNullParameter(remote, "remote");
        Intrinsics.checkNotNullParameter(mapper, "mapper");
        this.f30554a = remote;
        this.f30555b = mapper;
        this.f30556c = androidx.activity.b.l("create(...)");
    }

    @Override // s7.e
    @NotNull
    public final a0 a() {
        tr.b<BUSINESS_MODEL> bVar = this.f30556c;
        return androidx.activity.b.b(bVar, bVar, "hide(...)");
    }

    @Override // s7.e
    @NotNull
    public final wq.b b(@NotNull String path, boolean z10) {
        Intrinsics.checkNotNullParameter(path, "path");
        return ag.x.d(new ir.f(this.f30554a.a(path), new a(this)), "ignoreElement(...)");
    }
}
