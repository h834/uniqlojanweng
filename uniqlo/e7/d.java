package e7;

import android.graphics.drawable.Drawable;
import android.widget.ImageView;

/* compiled from: DrawableImageViewTarget.java */
/* loaded from: classes.dex */
public final class d extends e<Drawable> {
    public d(ImageView imageView) {
        super(imageView);
    }

    @Override // e7.e
    public final void l(Drawable drawable) {
        ((ImageView) this.f12562b).setImageDrawable(drawable);
    }
}
