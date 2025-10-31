package s7;

import com.fastretailing.data.cms.entity.CmsInfo;
import hr.a0;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import w7.s;
import w7.x;

/* compiled from: CmsInfoDataManagerV1Impl.kt */
/* loaded from: classes.dex */
public final class f<BUSINESS_MODEL> implements e<BUSINESS_MODEL> {

    /* renamed from: a, reason: collision with root package name */
    @NotNull
    public final h f30546a;

    /* renamed from: b, reason: collision with root package name */
    @NotNull
    public final x<BUSINESS_MODEL, CmsInfo> f30547b;

    /* renamed from: c, reason: collision with root package name */
    @NotNull
    public final a8.f f30548c;

    /* renamed from: d, reason: collision with root package name */
    @NotNull
    public final tr.b<BUSINESS_MODEL> f30549d;

    /* compiled from: CmsInfoDataManagerV1Impl.kt */
    /* loaded from: classes.dex */
    public static final class a<T> implements yq.e {

        /* renamed from: a, reason: collision with root package name */
        public final /* synthetic */ f<BUSINESS_MODEL> f30550a;

        public a(f<BUSINESS_MODEL> fVar) {
            this.f30550a = fVar;
        }

        @Override // yq.e
        public final void accept(Object obj) {
            CmsInfo it = (CmsInfo) obj;
            Intrinsics.checkNotNullParameter(it, "it");
            f<BUSINESS_MODEL> fVar = this.f30550a;
            fVar.f30549d.c(fVar.f30547b.a(it));
        }
    }

    /* compiled from: CmsInfoDataManagerV1Impl.kt */
    /* loaded from: classes.dex */
    public static final class b extends ms.j implements Function0<wq.b> {

        /* renamed from: a, reason: collision with root package name */
        public final /* synthetic */ f<BUSINESS_MODEL> f30551a;

        /* renamed from: b, reason: collision with root package name */
        public final /* synthetic */ String f30552b;

        /* renamed from: c, reason: collision with root package name */
        public final /* synthetic */ boolean f30553c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(f<BUSINESS_MODEL> fVar, String str, boolean z10) {
            super(0);
            this.f30551a = fVar;
            this.f30552b = str;
            this.f30553c = z10;
        }

        @Override // kotlin.jvm.functions.Function0
        public final wq.b invoke() {
            return this.f30551a.b(this.f30552b, this.f30553c);
        }
    }

    public f(@NotNull h remoteV1, @NotNull x<BUSINESS_MODEL, CmsInfo> mapper, @NotNull a8.f devicesDataManager) {
        Intrinsics.checkNotNullParameter(remoteV1, "remoteV1");
        Intrinsics.checkNotNullParameter(mapper, "mapper");
        Intrinsics.checkNotNullParameter(devicesDataManager, "devicesDataManager");
        this.f30546a = remoteV1;
        this.f30547b = mapper;
        this.f30548c = devicesDataManager;
        this.f30549d = androidx.activity.b.l("create(...)");
    }

    @Override // s7.e
    @NotNull
    public final a0 a() {
        tr.b<BUSINESS_MODEL> bVar = this.f30549d;
        return androidx.activity.b.b(bVar, bVar, "hide(...)");
    }

    @Override // s7.e
    @NotNull
    public final wq.b b(@NotNull String path, boolean z10) {
        Intrinsics.checkNotNullParameter(path, "path");
        h hVar = this.f30546a;
        hVar.getClass();
        Intrinsics.checkNotNullParameter(path, "path");
        w7.b bVar = hVar.f30559b;
        return s.a(ag.x.d(new ir.f(s.d(hVar.f30558a.a(bVar.B0(), bVar.getLocale(), bVar.b(false), path), hVar.f30560c), new a(this)), "ignoreElement(...)"), this.f30548c, z10, new b(this, path, z10));
    }
}
