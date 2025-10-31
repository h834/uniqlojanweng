package e7;

import android.graphics.Bitmap;
import android.widget.ImageView;

/* compiled from: BitmapImageViewTarget.java */
/* loaded from: classes.dex */
public final class b extends e<Bitmap> {
    public b(ImageView imageView) {
        super(imageView);
    }

    @Override // e7.e
    public final void l(Bitmap bitmap) {
        ((ImageView) this.f12562b).setImageBitmap(bitmap);
    }
}
