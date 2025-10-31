package mo;

import android.content.Context;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.fastretailing.data.navigation.entity.CmsContentVariantType;
import com.uniqlo.sg.catalogue.R;
import ek.n0;
import ij.v5;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.OkHttpClient;
import org.jetbrains.annotations.NotNull;
import zl.m1;

/* compiled from: ImagePlusTextCollectionData.kt */
/* loaded from: classes2.dex */
public final class j extends hp.a<v5> {

    /* renamed from: d, reason: collision with root package name */
    @NotNull
    public final ek.o f23393d;

    /* renamed from: e, reason: collision with root package name */
    @NotNull
    public final OkHttpClient f23394e;

    /* renamed from: f, reason: collision with root package name */
    @NotNull
    public final m1 f23395f;

    /* compiled from: ImagePlusTextCollectionData.kt */
    /* loaded from: classes2.dex */
    public /* synthetic */ class a {

        /* renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f23396a;

        static {
            int[] iArr = new int[CmsContentVariantType.values().length];
            try {
                iArr[CmsContentVariantType.CAROUSEL_GRID.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[CmsContentVariantType.NAVIGATION_DETAILS.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[CmsContentVariantType.CLASS_CATEGORY_ITEM.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[CmsContentVariantType.HORIZONTAL_LARGE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[CmsContentVariantType.HORIZONTAL_SMALL.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[CmsContentVariantType.HORIZONTAL_EXTRA_SMALL.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[CmsContentVariantType.LINE_UP.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            f23396a = iArr;
        }
    }

    public j(@NotNull Context context, @NotNull ek.o model, @NotNull m1 productListViewModel, @NotNull OkHttpClient videoOkHttpClient) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(videoOkHttpClient, "videoOkHttpClient");
        Intrinsics.checkNotNullParameter(productListViewModel, "productListViewModel");
        this.f23393d = model;
        this.f23394e = videoOkHttpClient;
        this.f23395f = productListViewModel;
    }

    @Override // gp.i
    public final int e() {
        return R.layout.cell_image_plus_text_collection_data;
    }

    @Override // gp.i
    public final boolean s(@NotNull gp.i<?> other) {
        Intrinsics.checkNotNullParameter(other, "other");
        return other instanceof h;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v0 */
    /* JADX WARN: Type inference failed for: r5v2, types: [kotlin.Unit] */
    /* JADX WARN: Type inference failed for: r5v3, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r5v4, types: [java.util.ArrayList] */
    @Override // hp.a
    public final void w(v5 v5Var, int i10) {
        v5 viewBinding = v5Var;
        Intrinsics.checkNotNullParameter(viewBinding, "viewBinding");
        gp.e eVar = new gp.e();
        RecyclerView recyclerView = viewBinding.C;
        ek.o oVar = this.f23393d;
        if (oVar instanceof ek.c0) {
            ek.c0 c0Var = (ek.c0) oVar;
            CmsContentVariantType cmsContentVariantType = c0Var.f13031b;
            int i11 = 0;
            if (cmsContentVariantType != CmsContentVariantType.NAVIGATION_DETAILS && cmsContentVariantType != CmsContentVariantType.LINE_UP) {
                recyclerView.getContext();
                recyclerView.setLayoutManager(new LinearLayoutManager(1));
            } else {
                recyclerView.getContext();
                recyclerView.setLayoutManager(new LinearLayoutManager(0));
            }
            recyclerView.setAdapter(eVar);
            recyclerView.setNestedScrollingEnabled(false);
            List<ek.o> list = c0Var.f13030a;
            if (list != null) {
                List<ek.o> list2 = list;
                ArrayList arrayList = new ArrayList(zr.q.i(list2));
                for (Object obj : list2) {
                    int i12 = i11 + 1;
                    ?? r52 = 0;
                    if (i11 >= 0) {
                        ek.o oVar2 = (ek.o) obj;
                        if (oVar2 instanceof n0) {
                            List<ek.o> list3 = ((n0) oVar2).f13139e;
                            if (list3 != null) {
                                List<ek.o> list4 = list3;
                                r52 = new ArrayList(zr.q.i(list4));
                                for (ek.o oVar3 : list4) {
                                    if (oVar3 instanceof ek.j0) {
                                        if (i11 == 0) {
                                            eVar.D(y((ek.j0) oVar3, cmsContentVariantType));
                                        } else {
                                            eVar.D(y((ek.j0) oVar3, cmsContentVariantType));
                                        }
                                    }
                                    r52.add(Unit.f21786a);
                                }
                            }
                        } else {
                            if (oVar2 instanceof ek.j0) {
                                if (i11 == 0) {
                                    eVar.D(y((ek.j0) oVar2, cmsContentVariantType));
                                } else {
                                    eVar.D(y((ek.j0) oVar2, cmsContentVariantType));
                                }
                            }
                            r52 = Unit.f21786a;
                        }
                        arrayList.add(r52);
                        i11 = i12;
                    } else {
                        zr.p.h();
                        throw null;
                    }
                }
            }
        }
    }

    @NotNull
    public final hp.a y(@NotNull ek.j0 items, CmsContentVariantType cmsContentVariantType) {
        int i10;
        Intrinsics.checkNotNullParameter(items, "items");
        if (cmsContentVariantType == null) {
            i10 = -1;
        } else {
            i10 = a.f23396a[cmsContentVariantType.ordinal()];
        }
        OkHttpClient okHttpClient = this.f23394e;
        switch (i10) {
            case 1:
            case 2:
                return new o(items, okHttpClient);
            case 3:
                return new i(items, okHttpClient);
            case 4:
                return new k(items, this.f23395f, okHttpClient);
            case 5:
                return new m(items, okHttpClient);
            case 6:
                return new l(items, okHttpClient);
            case 7:
                return new n(items, okHttpClient);
            default:
                return new mn.a();
        }
    }
}
