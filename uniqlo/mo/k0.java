package mo;

import an.h2;
import android.content.Context;
import android.view.View;
import android.widget.ImageView;
import androidx.media3.ui.PlayerView;
import com.uniqlo.sg.catalogue.R;
import dn.g;
import ek.r1;
import ij.li;
import kotlin.jvm.internal.Intrinsics;
import lj.s0;
import okhttp3.OkHttpClient;
import org.jetbrains.annotations.NotNull;

/* compiled from: VideoPlusTextBottomSheetCell.kt */
/* loaded from: classes2.dex */
public final class k0 extends hp.a<li> {

    /* renamed from: i, reason: collision with root package name */
    public static final /* synthetic */ int f23403i = 0;

    /* renamed from: d, reason: collision with root package name */
    @NotNull
    public final Context f23404d;

    /* renamed from: e, reason: collision with root package name */
    @NotNull
    public final OkHttpClient f23405e;

    /* renamed from: f, reason: collision with root package name */
    @NotNull
    public final r1 f23406f;

    /* renamed from: g, reason: collision with root package name */
    public final boolean f23407g;
    public final boolean h;

    public k0(@NotNull Context context, @NotNull OkHttpClient videoOkHttpClient, @NotNull r1 model, boolean z10) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(videoOkHttpClient, "videoOkHttpClient");
        Intrinsics.checkNotNullParameter(model, "model");
        this.f23404d = context;
        this.f23405e = videoOkHttpClient;
        this.f23406f = model;
        this.f23407g = z10;
        dn.g gVar = dn.g.f12149c;
        this.h = g.a.a();
    }

    @Override // gp.i
    public final int e() {
        return R.layout.cell_video_plus_text_bottom_sheet;
    }

    @Override // gp.i
    public final boolean s(@NotNull gp.i<?> other) {
        Intrinsics.checkNotNullParameter(other, "other");
        return other instanceof h;
    }

    @Override // hp.a
    public final void w(li liVar, int i10) {
        boolean z10;
        li viewBinding = liVar;
        Intrinsics.checkNotNullParameter(viewBinding, "viewBinding");
        r1 r1Var = this.f23406f;
        viewBinding.o0(r1Var);
        viewBinding.n0(Boolean.valueOf(this.f23407g));
        m2.a aVar = new m2.a(14, viewBinding, r1Var.f13196c);
        View view = viewBinding.f15082e;
        view.postDelayed(aVar, 200L);
        boolean z11 = true;
        if (r1Var.f13195b.length() == 0) {
            z10 = true;
        } else {
            z10 = false;
        }
        PlayerView videoView = viewBinding.D;
        ImageView imageView = viewBinding.C;
        if (!z10 && !r1Var.f13202q.f12155c) {
            if (r1Var.f13195b.length() <= 0) {
                z11 = false;
            }
            if (z11 && this.h) {
                Intrinsics.checkNotNullExpressionValue(imageView, "imageView");
                s0.g(imageView);
                Intrinsics.checkNotNullExpressionValue(videoView, "videoView");
                s0.i(videoView);
                Intrinsics.checkNotNullExpressionValue(imageView, "imageView");
                Intrinsics.checkNotNullExpressionValue(videoView, "videoView");
                h2.b(imageView, videoView);
            } else {
                Intrinsics.checkNotNullExpressionValue(imageView, "imageView");
                s0.i(imageView);
                Intrinsics.checkNotNullExpressionValue(videoView, "videoView");
                s0.h(videoView);
                view.postDelayed(new m2.a(14, viewBinding, r1Var.f13196c), 200L);
            }
            dn.b bVar = new dn.b(this.f23404d, this.f23405e);
            String str = r1Var.f13195b;
            boolean z12 = r1Var.f13198e;
            dn.h hVar = r1Var.f13202q;
            j0 j0Var = new j0(this, viewBinding);
            Intrinsics.c(videoView);
            dn.b.a(bVar, videoView, str, hVar, z12, true, j0Var, null, true, 64);
        } else {
            Intrinsics.checkNotNullExpressionValue(imageView, "imageView");
            s0.i(imageView);
            Intrinsics.checkNotNullExpressionValue(videoView, "videoView");
            s0.g(videoView);
        }
        vt.a.f33658a.a("create VideoPlayer", new Object[0]);
    }
}
