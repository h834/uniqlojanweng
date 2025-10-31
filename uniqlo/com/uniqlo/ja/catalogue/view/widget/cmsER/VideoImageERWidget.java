package com.uniqlo.ja.catalogue.view.widget.cmsER;

import an.h2;
import android.content.Context;
import android.util.AttributeSet;
import android.widget.ImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.media3.ui.PlayerView;
import com.uniqlo.sg.catalogue.R;
import dn.b;
import dn.g;
import ek.b0;
import ek.o;
import ek.r1;
import fp.i;
import fp.j;
import ij.aq;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import lj.h;
import lj.s0;
import lj.w;
import n6.l;
import okhttp3.OkHttpClient;
import org.jetbrains.annotations.NotNull;
import yr.d;
import yr.e;

/* compiled from: VideoImageERWidget.kt */
@Metadata
/* loaded from: classes2.dex */
public final class VideoImageERWidget extends ConstraintLayout {
    public static final /* synthetic */ int A = 0;

    /* renamed from: y, reason: collision with root package name */
    public final boolean f11173y;

    /* renamed from: z, reason: collision with root package name */
    @NotNull
    public final d f11174z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VideoImageERWidget(@NotNull Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(context, "context");
        g gVar = g.f12149c;
        this.f11173y = g.a.a();
        this.f11174z = e.a(new i(context, this));
    }

    private final aq getBinding() {
        return (aq) this.f11174z.getValue();
    }

    public final void i(r1 r1Var) {
        ImageView videoPlaceholder = getBinding().D;
        Intrinsics.checkNotNullExpressionValue(videoPlaceholder, "videoPlaceholder");
        s0.i(videoPlaceholder);
        PlayerView videoView = getBinding().E;
        Intrinsics.checkNotNullExpressionValue(videoView, "videoView");
        s0.h(videoView);
        p(r1Var);
    }

    public final void p(r1 r1Var) {
        d7.e z10 = new d7.e().f(l.f24181a).z(false);
        Intrinsics.checkNotNullExpressionValue(z10, "skipMemoryCache(...)");
        w e10 = h.e(getBinding().f15082e.getContext());
        e10.v(z10);
        e10.p(r1Var.f13195b).i(R.drawable.ic_noimage).t(R.drawable.placeholder_grey_rectangle).J(getBinding().D);
    }

    public final void q(o oVar, @NotNull OkHttpClient videoOkHttpClient) {
        boolean z10;
        Intrinsics.checkNotNullParameter(videoOkHttpClient, "videoOkHttpClient");
        if (oVar != null) {
            if (oVar instanceof b0) {
                getBinding().n0((b0) oVar);
                PlayerView videoView = getBinding().E;
                Intrinsics.checkNotNullExpressionValue(videoView, "videoView");
                s0.g(videoView);
                ImageView imageView = getBinding().C;
                Intrinsics.checkNotNullExpressionValue(imageView, "imageView");
                s0.i(imageView);
                return;
            }
            if (oVar instanceof r1) {
                r1 r1Var = (r1) oVar;
                getBinding().o0(r1Var);
                ImageView imageView2 = getBinding().C;
                Intrinsics.checkNotNullExpressionValue(imageView2, "imageView");
                s0.g(imageView2);
                PlayerView videoView2 = getBinding().E;
                Intrinsics.checkNotNullExpressionValue(videoView2, "videoView");
                s0.i(videoView2);
                p(r1Var);
                String str = r1Var.f13195b;
                boolean z11 = true;
                if (str.length() == 0) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                if (!z10 && !r1Var.f13202q.f12155c) {
                    if (str.length() <= 0) {
                        z11 = false;
                    }
                    if (z11 && this.f11173y) {
                        ImageView videoPlaceholder = getBinding().D;
                        Intrinsics.checkNotNullExpressionValue(videoPlaceholder, "videoPlaceholder");
                        s0.g(videoPlaceholder);
                        PlayerView videoView3 = getBinding().E;
                        Intrinsics.checkNotNullExpressionValue(videoView3, "videoView");
                        s0.i(videoView3);
                        r();
                    } else {
                        i(r1Var);
                    }
                    Context context = getContext();
                    Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                    b bVar = new b(context, videoOkHttpClient);
                    String str2 = r1Var.f13195b;
                    boolean z12 = r1Var.f13198e;
                    PlayerView playerView = getBinding().E;
                    dn.h hVar = r1Var.f13202q;
                    j jVar = new j(this, r1Var);
                    Intrinsics.c(playerView);
                    b.a(bVar, playerView, str2, hVar, z12, true, jVar, null, true, 64);
                    return;
                }
                ImageView videoPlaceholder2 = getBinding().D;
                Intrinsics.checkNotNullExpressionValue(videoPlaceholder2, "videoPlaceholder");
                s0.i(videoPlaceholder2);
                PlayerView videoView4 = getBinding().E;
                Intrinsics.checkNotNullExpressionValue(videoView4, "videoView");
                s0.g(videoView4);
            }
        }
    }

    public final void r() {
        ImageView videoPlaceholder = getBinding().D;
        Intrinsics.checkNotNullExpressionValue(videoPlaceholder, "videoPlaceholder");
        PlayerView videoView = getBinding().E;
        Intrinsics.checkNotNullExpressionValue(videoView, "videoView");
        h2.b(videoPlaceholder, videoView);
    }
}
