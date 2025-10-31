package mo;

import an.h2;
import android.widget.ImageView;
import androidx.media3.common.p;
import androidx.media3.exoplayer.ExoPlaybackException;
import androidx.media3.ui.PlayerView;
import com.uniqlo.ja.catalogue.util.player.VideoAutoPlayException;
import ij.li;
import kotlin.jvm.internal.Intrinsics;
import lj.s0;
import org.jetbrains.annotations.NotNull;

/* compiled from: VideoPlusTextBottomSheetCell.kt */
/* loaded from: classes2.dex */
public final class j0 implements p.c {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ k0 f23397a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ li f23398b;

    public j0(k0 k0Var, li liVar) {
        this.f23397a = k0Var;
        this.f23398b = liVar;
    }

    @Override // androidx.media3.common.p.c
    public final void F(int i10) {
        li liVar = this.f23398b;
        k0 k0Var = this.f23397a;
        if (i10 == 3) {
            k0Var.getClass();
            ImageView imageView = liVar.C;
            Intrinsics.checkNotNullExpressionValue(imageView, "imageView");
            PlayerView videoView = liVar.D;
            Intrinsics.checkNotNullExpressionValue(videoView, "videoView");
            h2.b(imageView, videoView);
        }
        if (i10 == 4) {
            k0Var.getClass();
            ImageView imageView2 = liVar.C;
            Intrinsics.checkNotNullExpressionValue(imageView2, "imageView");
            s0.i(imageView2);
            PlayerView videoView2 = liVar.D;
            Intrinsics.checkNotNullExpressionValue(videoView2, "videoView");
            s0.h(videoView2);
            liVar.f15082e.postDelayed(new m2.a(14, liVar, k0Var.f23406f.f13196c), 200L);
            k0Var.f23406f.f13202q.f12155c = true;
        }
    }

    @Override // androidx.media3.common.p.c
    public final void L(@NotNull ExoPlaybackException error) {
        Intrinsics.checkNotNullParameter(error, "error");
        if (error.getCause() instanceof VideoAutoPlayException) {
            return;
        }
        k0 k0Var = this.f23397a;
        k0Var.getClass();
        li liVar = this.f23398b;
        ImageView imageView = liVar.C;
        Intrinsics.checkNotNullExpressionValue(imageView, "imageView");
        s0.i(imageView);
        PlayerView videoView = liVar.D;
        Intrinsics.checkNotNullExpressionValue(videoView, "videoView");
        s0.h(videoView);
        liVar.f15082e.postDelayed(new m2.a(14, liVar, k0Var.f23406f.f13196c), 200L);
    }
}
