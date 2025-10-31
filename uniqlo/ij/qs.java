package ij;

import android.view.View;
import androidx.annotation.NonNull;
import com.uniqlo.ja.catalogue.view.widget.cmsER.ImagePlusTextERWidget;
import com.uniqlo.ja.catalogue.view.widget.cmsER.MediaBannerERWidget;
import com.uniqlo.ja.catalogue.view.widget.cmsER.MediaEnhancementERWidget;

/* compiled from: LinkLayoutWidgetBinding.java */
/* loaded from: classes2.dex */
public abstract class qs extends h1.v {
    public static final /* synthetic */ int G = 0;

    @NonNull
    public final ImagePlusTextERWidget C;

    @NonNull
    public final MediaBannerERWidget D;

    @NonNull
    public final MediaEnhancementERWidget E;
    public ek.n0 F;

    public qs(Object obj, View view, ImagePlusTextERWidget imagePlusTextERWidget, MediaBannerERWidget mediaBannerERWidget, MediaEnhancementERWidget mediaEnhancementERWidget) {
        super(0, view, obj);
        this.C = imagePlusTextERWidget;
        this.D = mediaBannerERWidget;
        this.E = mediaEnhancementERWidget;
    }

    public abstract void n0(ek.n0 n0Var);
}
