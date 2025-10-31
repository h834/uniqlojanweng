package fo;

import android.widget.ImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.media3.exoplayer.ExoPlaybackException;
import androidx.media3.ui.PlayerView;
import com.uniqlo.ja.catalogue.util.player.VideoAutoPlayException;
import ij.v9;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: ProductImagePagerAdapter.kt */
/* loaded from: classes2.dex */
public final class t1 extends dn.c {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ v1 f14349a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f14350b;

    public t1(v1 v1Var, int i10) {
        this.f14349a = v1Var;
        this.f14350b = i10;
    }

    @Override // dn.c, androidx.media3.common.p.c
    public final void F(int i10) {
        String str;
        super.F(i10);
        v1 v1Var = this.f14349a;
        if (i10 != 3) {
            if (i10 == 4) {
                ArrayList arrayList = v1Var.f14367g;
                int i11 = this.f14350b;
                xl.l0 l0Var = (xl.l0) arrayList.get(i11);
                if (l0Var != null && (str = l0Var.f35967b) != null) {
                    u2.b(str).f12155c = true;
                }
                v1Var.q(i11);
                return;
            }
            return;
        }
        v1Var.f14370k = true;
    }

    @Override // dn.c, androidx.media3.common.p.c
    public final void L(@NotNull ExoPlaybackException error) {
        Intrinsics.checkNotNullParameter(error, "error");
        if (error.getCause() instanceof VideoAutoPlayException) {
            return;
        }
        super.L(error);
        v1 v1Var = this.f14349a;
        v1Var.f14372m = true;
        v1Var.r(this.f14350b);
        v1Var.f14366f.invoke();
    }

    @Override // dn.c, androidx.media3.common.p.c
    public final void p0(boolean z10) {
        super.p0(z10);
        if (z10) {
            v1 v1Var = this.f14349a;
            if (v1Var.f14371l) {
                LinkedHashMap linkedHashMap = v1Var.f14368i;
                int i10 = this.f14350b;
                v9 v9Var = (v9) linkedHashMap.get(Integer.valueOf(i10));
                if (v9Var != null) {
                    ImageView productImage = v9Var.C;
                    Intrinsics.checkNotNullExpressionValue(productImage, "productImage");
                    PlayerView productVideo = v9Var.D;
                    Intrinsics.checkNotNullExpressionValue(productVideo, "productVideo");
                    an.h2.b(productImage, productVideo);
                    ConstraintLayout videoLoadFailed = v9Var.E;
                    Intrinsics.checkNotNullExpressionValue(videoLoadFailed, "videoLoadFailed");
                    lj.s0.h(videoLoadFailed);
                }
                if (v1Var.f14373n) {
                    v1Var.f14373n = false;
                    wl.i1 i1Var = v1Var.f14364d;
                    i1Var.getClass();
                    Intrinsics.checkNotNullParameter("Products", "category");
                    i1Var.T1(i10, "Products", "Video_Start");
                }
            }
        }
    }
}
