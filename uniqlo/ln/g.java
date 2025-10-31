package ln;

import an.h2;
import android.widget.ImageView;
import androidx.media3.common.p;
import androidx.media3.exoplayer.ExoPlaybackException;
import androidx.media3.ui.PlayerView;
import com.uniqlo.ja.catalogue.util.player.VideoAutoPlayException;
import ij.c1;
import kotlin.jvm.internal.Intrinsics;
import ln.f;
import org.jetbrains.annotations.NotNull;

/* compiled from: ChildCategoryPagingItemFactory.kt */
/* loaded from: classes2.dex */
public final class g implements p.c {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ f.C0300f f22660a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ c1 f22661b;

    public g(f.C0300f c0300f, c1 c1Var) {
        this.f22660a = c0300f;
        this.f22661b = c1Var;
    }

    @Override // androidx.media3.common.p.c
    public final void F(int i10) {
        PlayerView playerView;
        c1 c1Var = this.f22661b;
        f.C0300f c0300f = this.f22660a;
        if (i10 == 3 && (playerView = c0300f.f22647i) != null) {
            ImageView bannerImage = c1Var.D;
            Intrinsics.checkNotNullExpressionValue(bannerImage, "bannerImage");
            h2.b(bannerImage, playerView);
        }
        if (i10 == 4) {
            c0300f.y(c1Var);
        }
    }

    @Override // androidx.media3.common.p.c
    public final void L(@NotNull ExoPlaybackException error) {
        Intrinsics.checkNotNullParameter(error, "error");
        if (error.getCause() instanceof VideoAutoPlayException) {
            return;
        }
        this.f22660a.y(this.f22661b);
    }
}
