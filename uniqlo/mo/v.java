package mo;

import an.h2;
import android.app.Activity;
import android.content.Context;
import android.view.View;
import android.widget.ImageView;
import androidx.databinding.DataBinderMapperImpl;
import androidx.media3.ui.PlayerView;
import com.uniqlo.ja.catalogue.view.widget.cmsER.LinkERWidget;
import com.uniqlo.sg.catalogue.R;
import dn.g;
import ek.n0;
import ek.r1;
import ek.t;
import ij.ss;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import lj.s0;
import okhttp3.OkHttpClient;
import org.jetbrains.annotations.NotNull;

/* compiled from: MediaCarouselPagerItem.kt */
/* loaded from: classes2.dex */
public final class v extends ip.a<ss> {

    /* renamed from: d, reason: collision with root package name */
    @NotNull
    public final ek.o f23445d;

    /* renamed from: e, reason: collision with root package name */
    @NotNull
    public final Context f23446e;

    /* renamed from: f, reason: collision with root package name */
    @NotNull
    public final OkHttpClient f23447f;

    /* renamed from: g, reason: collision with root package name */
    @NotNull
    public final zl.c f23448g;
    public final boolean h;

    /* renamed from: i, reason: collision with root package name */
    public dn.b f23449i;

    /* renamed from: j, reason: collision with root package name */
    public boolean f23450j;

    /* renamed from: k, reason: collision with root package name */
    public boolean f23451k;

    /* renamed from: l, reason: collision with root package name */
    public boolean f23452l;

    /* renamed from: m, reason: collision with root package name */
    @NotNull
    public String f23453m;

    public v(@NotNull ek.o data, @NotNull Context context, @NotNull OkHttpClient videoOkHttpClient, @NotNull zl.c viewModel, boolean z10) {
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(videoOkHttpClient, "videoOkHttpClient");
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        this.f23445d = data;
        this.f23446e = context;
        this.f23447f = videoOkHttpClient;
        this.f23448g = viewModel;
        this.h = z10;
        dn.g gVar = dn.g.f12149c;
        this.f23451k = g.a.a();
        this.f23453m = "";
    }

    @Override // gp.i
    public final int e() {
        return R.layout.media_carousel_item;
    }

    @Override // gp.i
    public final void t(gp.h hVar) {
        ip.b viewHolder = (ip.b) hVar;
        Intrinsics.checkNotNullParameter(viewHolder, "viewHolder");
        this.f23452l = true;
        z();
    }

    @Override // gp.i
    public final void u(gp.h hVar) {
        ip.b viewHolder = (ip.b) hVar;
        Intrinsics.checkNotNullParameter(viewHolder, "viewHolder");
        this.f23452l = false;
        z();
    }

    @Override // gp.i
    public final void v(gp.h hVar) {
        ip.b viewHolder = (ip.b) hVar;
        Intrinsics.checkNotNullParameter(viewHolder, "viewHolder");
        super.v(viewHolder);
        dn.b bVar = this.f23449i;
        if (bVar != null) {
            bVar.b();
        }
        this.f23449i = null;
    }

    @Override // ip.a
    public final void w(ss ssVar, int i10) {
        boolean z10;
        ss viewBinding = ssVar;
        Intrinsics.checkNotNullParameter(viewBinding, "viewBinding");
        zl.c cVar = this.f23448g;
        viewBinding.o0(cVar);
        ek.o oVar = this.f23445d;
        boolean z11 = oVar instanceof n0;
        LinkERWidget linkLayoutView = viewBinding.D;
        PlayerView videoView = viewBinding.E;
        ImageView imageView = viewBinding.C;
        if (z11) {
            n0 n0Var = (n0) oVar;
            n0Var.f13138d.getClass();
            List<ek.o> list = n0Var.f13139e;
            if (list != null) {
            }
            viewBinding.n0(new ek.c(new t.a(n0Var.f13138d.f13103a, n0Var.f13137c, n0Var.f13135a, n0Var.f13136b, 94)));
            Intrinsics.checkNotNullExpressionValue(imageView, "imageView");
            s0.g(imageView);
            Intrinsics.checkNotNullExpressionValue(videoView, "videoView");
            s0.g(videoView);
            Intrinsics.checkNotNullExpressionValue(linkLayoutView, "linkLayoutView");
            s0.i(linkLayoutView);
            LinkERWidget linkERWidget = viewBinding.D;
            Intrinsics.d(cVar, "null cannot be cast to non-null type com.uniqlo.ja.catalogue.screen.productlist.ProductListViewModel");
            linkERWidget.i(n0Var, cVar, this.f23447f, this.h, true);
            return;
        }
        boolean z12 = oVar instanceof ek.b0;
        boolean z13 = true;
        if (z12) {
            z10 = true;
        } else {
            z10 = oVar instanceof r1;
        }
        if (z10) {
            Intrinsics.checkNotNullExpressionValue(linkLayoutView, "linkLayoutView");
            s0.g(linkLayoutView);
            if (z12) {
                Intrinsics.checkNotNullExpressionValue(imageView, "imageView");
                s0.i(imageView);
                Intrinsics.checkNotNullExpressionValue(videoView, "videoView");
                s0.g(videoView);
                this.f23453m = ((ek.b0) oVar).f13005b;
                y(viewBinding);
                return;
            }
            if (oVar instanceof r1) {
                r1 r1Var = (r1) oVar;
                if (kotlin.text.r.S(r1Var.f13196c).toString().length() != 0) {
                    z13 = false;
                }
                if (z13 && this.f23451k) {
                    Intrinsics.checkNotNullExpressionValue(imageView, "imageView");
                    Intrinsics.checkNotNullExpressionValue(videoView, "videoView");
                    h2.b(imageView, videoView);
                } else {
                    Intrinsics.checkNotNullExpressionValue(imageView, "imageView");
                    s0.i(imageView);
                    Intrinsics.checkNotNullExpressionValue(videoView, "videoView");
                    s0.h(videoView);
                    y(viewBinding);
                    this.f23453m = r1Var.f13196c;
                    y(viewBinding);
                }
                dn.h hVar = new dn.h(0);
                dn.b bVar = new dn.b(this.f23446e, this.f23447f);
                this.f23449i = bVar;
                String str = r1Var.f13195b;
                boolean z14 = r1Var.f13198e;
                u uVar = new u(this, viewBinding, hVar);
                Intrinsics.c(videoView);
                dn.b.a(bVar, videoView, str, hVar, z14, false, uVar, null, true, 64);
            }
        }
    }

    @Override // ip.a
    public final ss x(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        int i10 = ss.F;
        DataBinderMapperImpl dataBinderMapperImpl = h1.g.f15062a;
        ss ssVar = (ss) h1.v.s(R.layout.media_carousel_item, view, null);
        Intrinsics.checkNotNullExpressionValue(ssVar, "bind(...)");
        return ssVar;
    }

    /* JADX WARN: Code restructure failed: missing block: B:6:0x0015, code lost:
    
        if (r0.isDestroyed() == true) goto L11;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void y(ss ssVar) {
        Activity activity;
        boolean z10;
        Context context = ssVar.f15082e.getContext();
        if (context instanceof Activity) {
            activity = (Activity) context;
        } else {
            activity = null;
        }
        if (activity != null) {
            z10 = true;
        }
        z10 = false;
        if (z10) {
            return;
        }
        ImageView imageView = ssVar.C;
        Intrinsics.checkNotNullExpressionValue(imageView, "imageView");
        lj.z.d(imageView, this.f23453m, null, null, Integer.valueOf(R.drawable.placeholder_grey_rectangle), Integer.valueOf(R.drawable.ic_noimage), false, false, false, null, 3790);
    }

    public final void z() {
        if (this.f23450j && this.f23452l) {
            dn.b bVar = this.f23449i;
            if (bVar != null) {
                bVar.d();
                return;
            }
            return;
        }
        dn.b bVar2 = this.f23449i;
        if (bVar2 != null) {
            bVar2.c();
        }
    }
}
