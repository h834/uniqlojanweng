package ko;

import an.s1;
import android.content.Context;
import android.content.res.Resources;
import com.fastretailing.data.navigation.entity.CmsContentVariantType;
import com.uniqlo.sg.catalogue.R;
import ek.b1;
import ek.f1;
import ek.i1;
import ek.j1;
import ek.k1;
import ek.m1;
import ek.p1;
import ek.q1;
import ek.r1;
import ek.t0;
import ek.u0;
import ek.x0;
import ko.t;
import kotlin.jvm.internal.Intrinsics;
import ln.f;
import okhttp3.OkHttpClient;
import org.jetbrains.annotations.NotNull;

/* compiled from: PlpPagingItemFactory.kt */
/* loaded from: classes2.dex */
public final class b implements d9.g<ek.n> {

    /* renamed from: a, reason: collision with root package name */
    @NotNull
    public final zl.c f21500a;

    /* renamed from: b, reason: collision with root package name */
    @NotNull
    public final Context f21501b;

    /* renamed from: c, reason: collision with root package name */
    @NotNull
    public final OkHttpClient f21502c;

    /* renamed from: d, reason: collision with root package name */
    public final boolean f21503d;

    /* renamed from: e, reason: collision with root package name */
    @NotNull
    public final s1 f21504e;

    /* renamed from: f, reason: collision with root package name */
    @NotNull
    public final xq.a f21505f;

    /* renamed from: g, reason: collision with root package name */
    public final int f21506g;

    /* compiled from: PlpPagingItemFactory.kt */
    /* loaded from: classes2.dex */
    public /* synthetic */ class a {

        /* renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f21507a;

        static {
            int[] iArr = new int[CmsContentVariantType.values().length];
            try {
                iArr[CmsContentVariantType.CAROUSEL_GRID.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[CmsContentVariantType.CLASS_CATEGORY_ITEM.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[CmsContentVariantType.HORIZONTAL_LARGE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[CmsContentVariantType.HORIZONTAL_SMALL.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[CmsContentVariantType.HORIZONTAL_EXTRA_SMALL.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[CmsContentVariantType.LINE_UP.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            f21507a = iArr;
        }
    }

    public b(int i10, @NotNull zl.c productListViewModel, @NotNull Context context, @NotNull OkHttpClient videoOkHttpClient, boolean z10, @NotNull s1 region, @NotNull xq.a disposable) {
        Intrinsics.checkNotNullParameter(productListViewModel, "productListViewModel");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(videoOkHttpClient, "videoOkHttpClient");
        Intrinsics.checkNotNullParameter(region, "region");
        Intrinsics.checkNotNullParameter(disposable, "disposable");
        this.f21500a = productListViewModel;
        this.f21501b = context;
        this.f21502c = videoOkHttpClient;
        this.f21503d = z10;
        this.f21504e = region;
        this.f21505f = disposable;
        this.f21506g = i10;
    }

    @Override // d9.g
    @NotNull
    public final gp.i<?> a() {
        return new ep.c();
    }

    @Override // d9.g
    public final gp.i<?> b() {
        return null;
    }

    @Override // d9.g
    @NotNull
    public final gp.i<?> c(@NotNull d9.k status) {
        Intrinsics.checkNotNullParameter(status, "status");
        return new d9.b(R.layout.cell_product_category_search_failure, 1);
    }

    @Override // d9.g
    public final int d() {
        return this.f21506g;
    }

    @Override // d9.g
    @NotNull
    public final gp.i<?> e() {
        return new d9.b(R.layout.cell_loading_now, 1);
    }

    @Override // d9.g
    @NotNull
    public final gp.i<?> f() {
        return new d9.a(R.layout.cell_product_placeholder, this.f21506g);
    }

    @Override // d9.g
    public final gp.i g(ek.n nVar) {
        ek.n content = nVar;
        Intrinsics.checkNotNullParameter(content, "content");
        return h(content.f13133a, "");
    }

    @NotNull
    public final gp.i<?> h(@NotNull ek.o layoutData, String str) {
        int i10;
        gp.i<?> aVar;
        Intrinsics.checkNotNullParameter(layoutData, "layoutData");
        boolean z10 = layoutData instanceof t0;
        Context context = this.f21501b;
        OkHttpClient okHttpClient = this.f21502c;
        zl.c cVar = this.f21500a;
        if (z10) {
            return new mo.s((t0) layoutData, context, okHttpClient, cVar);
        }
        if (layoutData instanceof ek.c0) {
            ek.c0 c0Var = (ek.c0) layoutData;
            if (c0Var.f13031b == CmsContentVariantType.LINE_UP) {
                aVar = new no.b(c0Var, cVar);
            } else {
                return new mo.j(context, layoutData, cVar, okHttpClient);
            }
        } else if (layoutData instanceof p1) {
            p1 p1Var = (p1) layoutData;
            if (p1Var.f13180d == CmsContentVariantType.GENDER) {
                return new mo.b0(p1Var, cVar);
            }
            aVar = new mn.a();
        } else {
            if (layoutData instanceof ek.x) {
                return new mo.g((ek.x) layoutData, cVar, false);
            }
            if (layoutData instanceof ek.v) {
                return new t.e(cVar, this.f21503d, this.f21504e, this.f21505f);
            }
            if (layoutData instanceof j1) {
                lj.g.c(cVar.f38768k1, true);
                return new t.g(cVar);
            }
            if (layoutData instanceof m1) {
                return new t.h(cVar);
            }
            if (layoutData instanceof u0) {
                return new mo.x((u0) layoutData, context, cVar, okHttpClient);
            }
            if (layoutData instanceof b1) {
                return new mo.z((b1) layoutData, cVar);
            }
            if (layoutData instanceof ek.d) {
                return new mo.d((ek.d) layoutData, cVar);
            }
            if (layoutData instanceof ek.b) {
                return new mo.b((ek.b) layoutData, false);
            }
            if (layoutData instanceof q1) {
                return new mo.i0((q1) layoutData);
            }
            if (layoutData instanceof ek.e) {
                return new mo.e((ek.e) layoutData, cVar);
            }
            if (layoutData instanceof x0) {
                x0 x0Var = (x0) layoutData;
                if (x0Var.f13274d instanceof f1) {
                    return new mn.a();
                }
                return new mo.y(context, okHttpClient, x0Var, cVar);
            }
            if (layoutData instanceof ek.b0) {
                return new mo.h(layoutData);
            }
            if (layoutData instanceof r1) {
                return new mo.k0(context, okHttpClient, (r1) layoutData, false);
            }
            if (layoutData instanceof i1) {
                Resources resources = context.getResources();
                Intrinsics.checkNotNullExpressionValue(resources, "getResources(...)");
                return new mo.g0(cVar, resources, ((i1) layoutData).f13098a, str);
            }
            if (layoutData instanceof k1) {
                return new f.j((k1) layoutData, cVar);
            }
            if (layoutData instanceof ek.o0) {
                return new mo.q((ek.o0) layoutData, cVar);
            }
            if (layoutData instanceof ek.n0) {
                return new mo.p((ek.n0) layoutData, okHttpClient, cVar);
            }
            if (layoutData instanceof ek.j0) {
                CmsContentVariantType cmsContentVariantType = ((ek.j0) layoutData).f13110p;
                if (cmsContentVariantType == null) {
                    i10 = -1;
                } else {
                    i10 = a.f21507a[cmsContentVariantType.ordinal()];
                }
                switch (i10) {
                    case 1:
                        return new mo.o(layoutData, okHttpClient);
                    case 2:
                        return new mo.i(layoutData, okHttpClient);
                    case 3:
                        return new mo.k(layoutData, cVar, okHttpClient);
                    case 4:
                        return new mo.m(layoutData, okHttpClient);
                    case 5:
                        return new mo.l(layoutData, okHttpClient);
                    case 6:
                        return new mo.n(layoutData, okHttpClient);
                    default:
                        aVar = new mn.a();
                        break;
                }
            } else {
                return new mn.a();
            }
        }
        return aVar;
    }
}
