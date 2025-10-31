package y5;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.View;
import g6.c;
import java.util.HashMap;
import java.util.Map;
import u5.k;

/* compiled from: ImageAssetManager.java */
/* loaded from: classes.dex */
public final class b {

    /* renamed from: d, reason: collision with root package name */
    public static final Object f36658d = new Object();

    /* renamed from: a, reason: collision with root package name */
    public final Context f36659a;

    /* renamed from: b, reason: collision with root package name */
    public final String f36660b;

    /* renamed from: c, reason: collision with root package name */
    public final Map<String, k> f36661c;

    public b(Drawable.Callback callback, String str, Map map) {
        this.f36660b = str;
        if (!TextUtils.isEmpty(str) && str.charAt(str.length() - 1) != '/') {
            this.f36660b = str.concat("/");
        }
        if (!(callback instanceof View)) {
            c.b("LottieDrawable must be inside of a view for images to work.");
            this.f36661c = new HashMap();
            this.f36659a = null;
        } else {
            this.f36659a = ((View) callback).getContext();
            this.f36661c = map;
        }
    }
}
