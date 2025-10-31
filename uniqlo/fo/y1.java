package fo;

import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.media3.exoplayer.ExoPlaybackException;
import androidx.media3.ui.PlayerView;
import com.github.chrisbanes.photoview.PhotoView;
import com.uniqlo.ja.catalogue.util.player.VideoAutoPlayException;
import ij.xd;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: ProductZoomImagePagerAdapter.kt */
/* loaded from: classes2.dex */
public final class y1 extends dn.c {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ z1 f14399a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f14400b;

    public y1(z1 z1Var, int i10) {
        this.f14399a = z1Var;
        this.f14400b = i10;
    }

    @Override // dn.c, androidx.media3.common.p.c
    public final void F(int i10) {
        super.F(i10);
        z1 z1Var = this.f14399a;
        if (i10 != 3) {
            if (i10 == 4) {
                z1Var.getClass();
                LinkedHashMap linkedHashMap = u2.f14356a;
                ArrayList arrayList = z1Var.f14413i;
                int i11 = this.f14400b;
                u2.b(((xl.l0) arrayList.get(i11)).f35967b).f12155c = true;
                z1Var.p(i11);
                return;
            }
            return;
        }
        z1Var.f14416l = true;
    }

    @Override // dn.c, androidx.media3.common.p.c
    public final void L(@NotNull ExoPlaybackException error) {
        Intrinsics.checkNotNullParameter(error, "error");
        if (error.getCause() instanceof VideoAutoPlayException) {
            return;
        }
        super.L(error);
        z1 z1Var = this.f14399a;
        boolean z10 = z1Var.f14417m;
        int i10 = this.f14400b;
        if (!z10) {
            z1Var.p(i10);
            return;
        }
        xd xdVar = (xd) z1Var.f14414j.get(Integer.valueOf(i10));
        if (xdVar != null) {
            PhotoView productImage = xdVar.C;
            Intrinsics.checkNotNullExpressionValue(productImage, "productImage");
            lj.s0.h(productImage);
            PlayerView productVideo = xdVar.D;
            Intrinsics.checkNotNullExpressionValue(productVideo, "productVideo");
            lj.s0.h(productVideo);
            ConstraintLayout videoLoadFailed = xdVar.E;
            Intrinsics.checkNotNullExpressionValue(videoLoadFailed, "videoLoadFailed");
            lj.s0.i(videoLoadFailed);
        }
    }

    @Override // dn.c, androidx.media3.common.p.c
    public final void p0(boolean z10) {
        xd xdVar;
        super.p0(z10);
        if (z10) {
            z1 z1Var = this.f14399a;
            boolean z11 = z1Var.f14417m;
            int i10 = this.f14400b;
            if (z11 && (xdVar = (xd) z1Var.f14414j.get(Integer.valueOf(i10))) != null) {
                PhotoView productImage = xdVar.C;
                Intrinsics.checkNotNullExpressionValue(productImage, "productImage");
                PlayerView productVideo = xdVar.D;
                Intrinsics.checkNotNullExpressionValue(productVideo, "productVideo");
                an.h2.b(productImage, productVideo);
                ConstraintLayout videoLoadFailed = xdVar.E;
                Intrinsics.checkNotNullExpressionValue(videoLoadFailed, "videoLoadFailed");
                lj.s0.h(videoLoadFailed);
            }
            if (z1Var.f14418n) {
                z1Var.f14418n = false;
                wl.i1 i1Var = z1Var.f14410e;
                i1Var.getClass();
                Intrinsics.checkNotNullParameter("ProductsImageZoom", "category");
                i1Var.T1(i10, "ProductsImageZoom", "Video_Start");
            }
        }
    }
}
