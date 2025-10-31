package y5;

import android.content.res.AssetManager;
import android.graphics.drawable.Drawable;
import android.view.View;
import g6.c;
import h2.j0;
import java.util.HashMap;

/* compiled from: FontAssetManager.java */
/* loaded from: classes.dex */
public final class a {

    /* renamed from: d, reason: collision with root package name */
    public final AssetManager f36656d;

    /* renamed from: a, reason: collision with root package name */
    public final j0 f36653a = new j0(1);

    /* renamed from: b, reason: collision with root package name */
    public final HashMap f36654b = new HashMap();

    /* renamed from: c, reason: collision with root package name */
    public final HashMap f36655c = new HashMap();

    /* renamed from: e, reason: collision with root package name */
    public final String f36657e = ".ttf";

    public a(Drawable.Callback callback) {
        if (!(callback instanceof View)) {
            c.b("LottieDrawable must be inside of a view for images to work.");
            this.f36656d = null;
        } else {
            this.f36656d = ((View) callback).getContext().getAssets();
        }
    }
}
