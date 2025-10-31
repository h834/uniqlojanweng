package mo;

import an.h2;
import android.content.Context;
import android.graphics.Point;
import android.view.Display;
import android.view.LayoutInflater;
import android.view.WindowManager;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.databinding.DataBinderMapperImpl;
import androidx.media3.ui.PlayerView;
import com.fastretailing.data.navigation.entity.CmsContentVariantType;
import com.uniqlo.ja.catalogue.view.widget.PriceView;
import com.uniqlo.sg.catalogue.R;
import dn.g;
import ek.p0;
import ek.r1;
import ek.t0;
import ij.at;
import ij.ur;
import ij.wr;
import ij.yr;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import lj.o0;
import lj.s0;
import okhttp3.OkHttpClient;
import org.jetbrains.annotations.NotNull;

/* compiled from: MediaBannerItem.kt */
/* loaded from: classes2.dex */
public final class s extends hp.a<at> {

    /* renamed from: l, reason: collision with root package name */
    public static final /* synthetic */ int f23430l = 0;

    /* renamed from: d, reason: collision with root package name */
    @NotNull
    public final t0 f23431d;

    /* renamed from: e, reason: collision with root package name */
    @NotNull
    public final Context f23432e;

    /* renamed from: f, reason: collision with root package name */
    @NotNull
    public final OkHttpClient f23433f;

    /* renamed from: g, reason: collision with root package name */
    @NotNull
    public final zl.c f23434g;
    public dn.b h;

    /* renamed from: i, reason: collision with root package name */
    public boolean f23435i;

    /* renamed from: j, reason: collision with root package name */
    public boolean f23436j;

    /* renamed from: k, reason: collision with root package name */
    public boolean f23437k;

    /* compiled from: MediaBannerItem.kt */
    /* loaded from: classes2.dex */
    public /* synthetic */ class a {

        /* renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f23438a;

        static {
            int[] iArr = new int[CmsContentVariantType.values().length];
            try {
                iArr[CmsContentVariantType.SUB_CATEGORY.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[CmsContentVariantType.WITH_PRICE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[CmsContentVariantType.WITH_DUAL_PRICE_ORIGINAL.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[CmsContentVariantType.DEFAULT.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            f23438a = iArr;
        }
    }

    public s(@NotNull t0 data, @NotNull Context context, @NotNull OkHttpClient videoOkHttpClient, @NotNull zl.c viewModel) {
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(videoOkHttpClient, "videoOkHttpClient");
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        this.f23431d = data;
        this.f23432e = context;
        this.f23433f = videoOkHttpClient;
        this.f23434g = viewModel;
        dn.g gVar = dn.g.f12149c;
        this.f23436j = g.a.a();
    }

    public final void A() {
        if (this.f23435i && this.f23437k) {
            dn.b bVar = this.h;
            if (bVar != null) {
                bVar.d();
                return;
            }
            return;
        }
        dn.b bVar2 = this.h;
        if (bVar2 != null) {
            bVar2.c();
        }
    }

    @Override // gp.i
    public final int e() {
        return R.layout.plp_media_banner;
    }

    @Override // gp.i
    public final boolean r(@NotNull gp.i<?> other) {
        Intrinsics.checkNotNullParameter(other, "other");
        return s(other);
    }

    @Override // gp.i
    public final boolean s(@NotNull gp.i<?> other) {
        Intrinsics.checkNotNullParameter(other, "other");
        if (super.s(other) && (other instanceof s)) {
            if (Intrinsics.a(this.f23431d, ((s) other).f23431d)) {
                return true;
            }
        }
        return false;
    }

    @Override // gp.i
    public final void t(gp.h hVar) {
        hp.b viewHolder = (hp.b) hVar;
        Intrinsics.checkNotNullParameter(viewHolder, "viewHolder");
        this.f23437k = true;
        this.f23435i = true;
        A();
    }

    @Override // gp.i
    public final void u(gp.h hVar) {
        hp.b viewHolder = (hp.b) hVar;
        Intrinsics.checkNotNullParameter(viewHolder, "viewHolder");
        this.f23435i = false;
        this.f23437k = false;
        A();
    }

    @Override // gp.i
    public final void v(gp.h hVar) {
        hp.b viewHolder = (hp.b) hVar;
        Intrinsics.checkNotNullParameter(viewHolder, "viewHolder");
        super.v(viewHolder);
        dn.b bVar = this.h;
        if (bVar != null) {
            vt.a.f33658a.a("destroy VideoPlayer", new Object[0]);
            bVar.b();
        }
        this.h = null;
    }

    @Override // hp.a
    public final void w(at atVar, int i10) {
        int i11;
        p0 p0Var;
        p0 p0Var2;
        p0 p0Var3;
        p0 p0Var4;
        ek.o oVar;
        String str;
        boolean z10;
        at viewBinding = atVar;
        Intrinsics.checkNotNullParameter(viewBinding, "viewBinding");
        t0 t0Var = this.f23431d;
        viewBinding.p0(t0Var);
        z(viewBinding);
        List<ek.o> list = t0Var.f13216b;
        if (list != null && (oVar = (ek.o) zr.z.v(list)) != null) {
            boolean z11 = oVar instanceof r1;
            if (z11) {
            }
            viewBinding.n0();
            boolean z12 = oVar instanceof ek.b0;
            if (z12) {
                str = ((ek.b0) oVar).f13006c;
            } else if (!z11) {
                str = "";
            } else {
                str = ((r1) oVar).f13197d;
            }
            viewBinding.o0(str);
            ImageView imageView = viewBinding.D;
            PlayerView videoView = viewBinding.F;
            if (!z12 && (!z11 || !((r1) oVar).f13202q.f12155c)) {
                r1 r1Var = (r1) oVar;
                if (r1Var.f13196c.length() == 0) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                if (z10 && this.f23436j) {
                    Intrinsics.checkNotNullExpressionValue(imageView, "imageView");
                    Intrinsics.checkNotNullExpressionValue(videoView, "videoView");
                    h2.b(imageView, videoView);
                } else {
                    Intrinsics.checkNotNullExpressionValue(imageView, "imageView");
                    s0.i(imageView);
                    Intrinsics.checkNotNullExpressionValue(videoView, "videoView");
                    s0.h(videoView);
                    z(viewBinding);
                }
                dn.b bVar = new dn.b(this.f23432e, this.f23433f);
                this.h = bVar;
                String str2 = r1Var.f13195b;
                dn.h hVar = r1Var.f13202q;
                boolean z13 = r1Var.f13198e;
                t tVar = new t(this, viewBinding, oVar);
                Intrinsics.c(videoView);
                dn.b.a(bVar, videoView, str2, hVar, z13, false, tVar, null, true, 64);
                vt.a.f33658a.a("create VideoPlayer", new Object[0]);
            } else {
                Intrinsics.checkNotNullExpressionValue(imageView, "imageView");
                s0.i(imageView);
                Intrinsics.checkNotNullExpressionValue(videoView, "videoView");
                s0.g(videoView);
            }
        }
        FrameLayout frameLayout = viewBinding.C;
        frameLayout.removeAllViews();
        CmsContentVariantType cmsContentVariantType = t0Var.u;
        if (cmsContentVariantType == null) {
            i11 = -1;
        } else {
            i11 = a.f23438a[cmsContentVariantType.ordinal()];
        }
        if (i11 != 1) {
            List<p0> list2 = t0Var.f13227v;
            if (i11 != 2 && i11 != 3) {
                if (i11 == 4) {
                    LayoutInflater from = LayoutInflater.from(frameLayout.getContext());
                    int i12 = ur.O;
                    DataBinderMapperImpl dataBinderMapperImpl = h1.g.f15062a;
                    ur urVar = (ur) h1.v.Y(from, R.layout.layout_plp_media_banner_er_default, frameLayout, true, null);
                    urVar.p0(t0Var);
                    urVar.q0("");
                    urVar.r0("");
                    urVar.s0(Integer.valueOf(y()));
                    if (list2 != null && (p0Var4 = (p0) zr.z.w(0, list2)) != null) {
                        urVar.q0(p0Var4.f13175a);
                        urVar.n0(p0Var4.f13176b);
                    }
                    if (list2 != null && (p0Var3 = (p0) zr.z.w(1, list2)) != null) {
                        urVar.r0(p0Var3.f13175a);
                        urVar.o0(p0Var3.f13176b);
                    }
                }
            } else {
                LayoutInflater from2 = LayoutInflater.from(frameLayout.getContext());
                int i13 = yr.S;
                DataBinderMapperImpl dataBinderMapperImpl2 = h1.g.f15062a;
                yr yrVar = (yr) h1.v.Y(from2, R.layout.layout_plp_media_banner_er_with_price, frameLayout, true, null);
                yrVar.q0(t0Var);
                yrVar.r0("");
                yrVar.s0("");
                String str3 = t0Var.f13225s;
                yrVar.p0(Boolean.valueOf(o0.f(str3)));
                yrVar.t0(Integer.valueOf(y()));
                PriceView priceView = yrVar.I;
                priceView.f(str3, t0Var.f13230y);
                if (t0Var.f13229x == ek.u.RIGHT) {
                    priceView.b();
                }
                if (list2 != null && (p0Var2 = (p0) zr.z.w(0, list2)) != null) {
                    yrVar.r0(p0Var2.f13175a);
                    yrVar.n0(p0Var2.f13176b);
                }
                if (list2 != null && (p0Var = (p0) zr.z.w(1, list2)) != null) {
                    yrVar.s0(p0Var.f13175a);
                    yrVar.o0(p0Var.f13176b);
                }
            }
        } else {
            LayoutInflater from3 = LayoutInflater.from(frameLayout.getContext());
            int i14 = wr.H;
            DataBinderMapperImpl dataBinderMapperImpl3 = h1.g.f15062a;
            wr wrVar = (wr) h1.v.Y(from3, R.layout.layout_plp_media_banner_er_subcategory, frameLayout, true, null);
            wrVar.n0(t0Var);
            wrVar.o0(Integer.valueOf(y()));
        }
        if (!lj.g.b(this.f23434g.W0)) {
            viewBinding.E.post(new l0.g(19, viewBinding, this));
        }
    }

    public final int y() {
        WindowManager windowManager;
        boolean z10;
        Context context = this.f23432e;
        int identifier = context.getResources().getIdentifier("navigation_bar_height", "dimen", "android");
        if (identifier > 0) {
            Object systemService = context.getSystemService("window");
            Display display = null;
            if (systemService instanceof WindowManager) {
                windowManager = (WindowManager) systemService;
            } else {
                windowManager = null;
            }
            if (windowManager != null) {
                display = windowManager.getDefaultDisplay();
            }
            Point point = new Point();
            Point point2 = new Point();
            if (display != null) {
                display.getSize(point);
            }
            if (display != null) {
                display.getRealSize(point2);
            }
            if (point2.y != point.y) {
                z10 = true;
            } else {
                z10 = false;
            }
            if (z10) {
                return context.getResources().getDimensionPixelSize(identifier);
            }
        }
        return 0;
    }

    public final void z(at atVar) {
        String str;
        ek.o oVar;
        List<ek.o> list = this.f23431d.f13216b;
        if (list != null && (oVar = (ek.o) zr.z.v(list)) != null) {
            if (oVar instanceof ek.b0) {
                str = ((ek.b0) oVar).f13005b;
            } else if (oVar instanceof r1) {
                str = ((r1) oVar).f13196c;
            }
            d7.e z10 = new d7.e().f(n6.l.f24181a).z(false);
            Intrinsics.checkNotNullExpressionValue(z10, "skipMemoryCache(...)");
            lj.w e10 = lj.h.e(this.f23432e);
            e10.v(z10);
            e10.p(str).i(R.drawable.ic_noimage).t(R.drawable.placeholder_grey_rectangle).J(atVar.D);
        }
        str = "";
        d7.e z102 = new d7.e().f(n6.l.f24181a).z(false);
        Intrinsics.checkNotNullExpressionValue(z102, "skipMemoryCache(...)");
        lj.w e102 = lj.h.e(this.f23432e);
        e102.v(z102);
        e102.p(str).i(R.drawable.ic_noimage).t(R.drawable.placeholder_grey_rectangle).J(atVar.D);
    }
}
