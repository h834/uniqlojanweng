package com.uniqlo.ja.catalogue.view.widget.cmsER;

import an.h2;
import android.content.Context;
import android.graphics.Point;
import android.util.AttributeSet;
import android.view.Display;
import android.view.LayoutInflater;
import android.view.WindowManager;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.DataBinderMapperImpl;
import androidx.media3.common.p;
import androidx.media3.exoplayer.ExoPlaybackException;
import androidx.media3.ui.PlayerView;
import com.fastretailing.data.navigation.entity.CmsContentVariantType;
import com.uniqlo.ja.catalogue.util.player.VideoAutoPlayException;
import com.uniqlo.ja.catalogue.view.widget.PriceView;
import com.uniqlo.sg.catalogue.R;
import dn.g;
import ek.b0;
import ek.o;
import ek.p0;
import ek.r1;
import ek.t0;
import ek.u;
import h1.v;
import ij.at;
import ij.ur;
import ij.wr;
import ij.yr;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import lj.h;
import lj.o0;
import lj.s0;
import lj.w;
import n6.l;
import okhttp3.OkHttpClient;
import org.jetbrains.annotations.NotNull;
import yr.d;
import yr.e;
import zr.z;

/* compiled from: MediaBannerERWidget.kt */
@Metadata
/* loaded from: classes2.dex */
public final class MediaBannerERWidget extends ConstraintLayout {
    public boolean A;

    /* renamed from: y, reason: collision with root package name */
    @NotNull
    public final d f11163y;

    /* renamed from: z, reason: collision with root package name */
    public dn.b f11164z;

    /* compiled from: MediaBannerERWidget.kt */
    /* loaded from: classes2.dex */
    public /* synthetic */ class a {

        /* renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f11165a;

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
            f11165a = iArr;
        }
    }

    /* compiled from: MediaBannerERWidget.kt */
    /* loaded from: classes2.dex */
    public static final class b implements p.c {

        /* renamed from: b, reason: collision with root package name */
        public final /* synthetic */ o f11167b;

        /* renamed from: c, reason: collision with root package name */
        public final /* synthetic */ t0 f11168c;

        public b(o oVar, t0 t0Var) {
            this.f11167b = oVar;
            this.f11168c = t0Var;
        }

        @Override // androidx.media3.common.p.c
        public final void F(int i10) {
            MediaBannerERWidget mediaBannerERWidget = MediaBannerERWidget.this;
            if (i10 == 3) {
                at viewBinding = mediaBannerERWidget.getViewBinding();
                ImageView imageView = viewBinding.D;
                Intrinsics.checkNotNullExpressionValue(imageView, "imageView");
                PlayerView videoView = viewBinding.F;
                Intrinsics.checkNotNullExpressionValue(videoView, "videoView");
                h2.b(imageView, videoView);
            }
            if (i10 == 4) {
                at viewBinding2 = mediaBannerERWidget.getViewBinding();
                ImageView imageView2 = viewBinding2.D;
                Intrinsics.checkNotNullExpressionValue(imageView2, "imageView");
                s0.i(imageView2);
                PlayerView videoView2 = viewBinding2.F;
                Intrinsics.checkNotNullExpressionValue(videoView2, "videoView");
                s0.h(videoView2);
                MediaBannerERWidget.p(viewBinding2, this.f11168c);
                ((r1) this.f11167b).f13202q.f12155c = true;
            }
        }

        @Override // androidx.media3.common.p.c
        public final void L(@NotNull ExoPlaybackException error) {
            Intrinsics.checkNotNullParameter(error, "error");
            if (!(error.getCause() instanceof VideoAutoPlayException)) {
                at viewBinding = MediaBannerERWidget.this.getViewBinding();
                ImageView imageView = viewBinding.D;
                Intrinsics.checkNotNullExpressionValue(imageView, "imageView");
                s0.i(imageView);
                PlayerView videoView = viewBinding.F;
                Intrinsics.checkNotNullExpressionValue(videoView, "videoView");
                s0.h(videoView);
                MediaBannerERWidget.p(viewBinding, this.f11168c);
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MediaBannerERWidget(@NotNull Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(context, "context");
        this.f11163y = e.a(new fp.e(context, this));
        g gVar = g.f12149c;
        this.A = g.a.a();
    }

    private final int getDynamicNavigationBarHeight() {
        WindowManager windowManager;
        boolean z10;
        int identifier = getContext().getResources().getIdentifier("navigation_bar_height", "dimen", "android");
        if (identifier > 0) {
            Object systemService = getContext().getSystemService("window");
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
                return getContext().getResources().getDimensionPixelSize(identifier);
            }
        }
        return 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final at getViewBinding() {
        return (at) this.f11163y.getValue();
    }

    public static void p(at atVar, t0 t0Var) {
        String str;
        o oVar;
        List<o> list = t0Var.f13216b;
        if (list != null && (oVar = (o) z.v(list)) != null) {
            if (oVar instanceof b0) {
                str = ((b0) oVar).f13005b;
            } else if (oVar instanceof r1) {
                str = ((r1) oVar).f13196c;
            }
            d7.e z10 = new d7.e().f(l.f24181a).z(false);
            Intrinsics.checkNotNullExpressionValue(z10, "skipMemoryCache(...)");
            w e10 = h.e(atVar.f15082e.getContext());
            e10.v(z10);
            e10.p(str).i(R.drawable.ic_noimage).t(R.drawable.placeholder_grey_rectangle).J(atVar.D);
        }
        str = "";
        d7.e z102 = new d7.e().f(l.f24181a).z(false);
        Intrinsics.checkNotNullExpressionValue(z102, "skipMemoryCache(...)");
        w e102 = h.e(atVar.f15082e.getContext());
        e102.v(z102);
        e102.p(str).i(R.drawable.ic_noimage).t(R.drawable.placeholder_grey_rectangle).J(atVar.D);
    }

    private final void setNetworkState(boolean z10) {
        this.A = z10;
        setPlayableVideo(z10);
    }

    private final void setPlayableVideo(boolean z10) {
        dn.b bVar = this.f11164z;
        if (bVar != null) {
            bVar.c();
        }
    }

    public final void q(t0 t0Var, @NotNull OkHttpClient videoOkHttpClient) {
        int i10;
        p0 p0Var;
        p0 p0Var2;
        p0 p0Var3;
        p0 p0Var4;
        o oVar;
        String str;
        boolean z10;
        Intrinsics.checkNotNullParameter(videoOkHttpClient, "videoOkHttpClient");
        getViewBinding().p0(t0Var);
        p(getViewBinding(), t0Var);
        List<o> list = t0Var.f13216b;
        if (list != null && (oVar = (o) z.v(list)) != null) {
            at viewBinding = getViewBinding();
            boolean z11 = oVar instanceof r1;
            if (z11) {
            }
            viewBinding.n0();
            boolean z12 = oVar instanceof b0;
            if (z12) {
                str = ((b0) oVar).f13006c;
            } else if (!z11) {
                str = "";
            } else {
                str = ((r1) oVar).f13197d;
            }
            getViewBinding().o0(str);
            if (!z12 && (!z11 || !((r1) oVar).f13202q.f12155c)) {
                r1 r1Var = (r1) oVar;
                if (r1Var.f13196c.length() == 0) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                if (z10 && this.A) {
                    at viewBinding2 = getViewBinding();
                    ImageView imageView = viewBinding2.D;
                    Intrinsics.checkNotNullExpressionValue(imageView, "imageView");
                    PlayerView videoView = viewBinding2.F;
                    Intrinsics.checkNotNullExpressionValue(videoView, "videoView");
                    h2.b(imageView, videoView);
                } else {
                    at viewBinding3 = getViewBinding();
                    ImageView imageView2 = viewBinding3.D;
                    Intrinsics.checkNotNullExpressionValue(imageView2, "imageView");
                    s0.i(imageView2);
                    PlayerView videoView2 = viewBinding3.F;
                    Intrinsics.checkNotNullExpressionValue(videoView2, "videoView");
                    s0.h(videoView2);
                    p(viewBinding3, t0Var);
                }
                Context context = getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                dn.b bVar = new dn.b(context, videoOkHttpClient);
                this.f11164z = bVar;
                PlayerView playerView = getViewBinding().F;
                String str2 = r1Var.f13195b;
                dn.h hVar = r1Var.f13202q;
                boolean z13 = r1Var.f13198e;
                b bVar2 = new b(oVar, t0Var);
                Intrinsics.c(playerView);
                dn.b.a(bVar, playerView, str2, hVar, z13, false, bVar2, null, true, 64);
                vt.a.f33658a.a("create VideoPlayer", new Object[0]);
            } else {
                ImageView imageView3 = getViewBinding().D;
                Intrinsics.checkNotNullExpressionValue(imageView3, "imageView");
                s0.i(imageView3);
                PlayerView videoView3 = getViewBinding().F;
                Intrinsics.checkNotNullExpressionValue(videoView3, "videoView");
                s0.g(videoView3);
            }
        }
        getViewBinding().C.removeAllViews();
        FrameLayout frameLayout = getViewBinding().C;
        CmsContentVariantType cmsContentVariantType = t0Var.u;
        if (cmsContentVariantType == null) {
            i10 = -1;
        } else {
            i10 = a.f11165a[cmsContentVariantType.ordinal()];
        }
        if (i10 != 1) {
            List<p0> list2 = t0Var.f13227v;
            if (i10 != 2 && i10 != 3) {
                if (i10 == 4) {
                    Intrinsics.c(frameLayout);
                    LayoutInflater from = LayoutInflater.from(frameLayout.getContext());
                    int i11 = ur.O;
                    DataBinderMapperImpl dataBinderMapperImpl = h1.g.f15062a;
                    ur urVar = (ur) v.Y(from, R.layout.layout_plp_media_banner_er_default, frameLayout, true, null);
                    urVar.p0(t0Var);
                    urVar.q0("");
                    urVar.r0("");
                    urVar.s0(Integer.valueOf(getDynamicNavigationBarHeight()));
                    if (list2 != null && (p0Var4 = (p0) z.w(0, list2)) != null) {
                        urVar.q0(p0Var4.f13175a);
                        urVar.n0(p0Var4.f13176b);
                    }
                    if (list2 != null && (p0Var3 = (p0) z.w(1, list2)) != null) {
                        urVar.r0(p0Var3.f13175a);
                        urVar.o0(p0Var3.f13176b);
                        return;
                    }
                    return;
                }
                return;
            }
            Intrinsics.c(frameLayout);
            LayoutInflater from2 = LayoutInflater.from(frameLayout.getContext());
            int i12 = yr.S;
            DataBinderMapperImpl dataBinderMapperImpl2 = h1.g.f15062a;
            yr yrVar = (yr) v.Y(from2, R.layout.layout_plp_media_banner_er_with_price, frameLayout, true, null);
            yrVar.q0(t0Var);
            yrVar.r0("");
            yrVar.s0("");
            String str3 = t0Var.f13225s;
            yrVar.p0(Boolean.valueOf(o0.f(str3)));
            yrVar.t0(Integer.valueOf(getDynamicNavigationBarHeight()));
            PriceView priceView = yrVar.I;
            priceView.f(str3, t0Var.f13230y);
            if (t0Var.f13229x == u.RIGHT) {
                priceView.b();
            }
            if (list2 != null && (p0Var2 = (p0) z.w(0, list2)) != null) {
                yrVar.r0(p0Var2.f13175a);
                yrVar.n0(p0Var2.f13176b);
            }
            if (list2 != null && (p0Var = (p0) z.w(1, list2)) != null) {
                yrVar.s0(p0Var.f13175a);
                yrVar.o0(p0Var.f13176b);
                return;
            }
            return;
        }
        Intrinsics.c(frameLayout);
        LayoutInflater from3 = LayoutInflater.from(frameLayout.getContext());
        int i13 = wr.H;
        DataBinderMapperImpl dataBinderMapperImpl3 = h1.g.f15062a;
        wr wrVar = (wr) v.Y(from3, R.layout.layout_plp_media_banner_er_subcategory, frameLayout, true, null);
        wrVar.n0(t0Var);
        wrVar.o0(Integer.valueOf(getDynamicNavigationBarHeight()));
    }
}
