package lj;

import android.graphics.drawable.Drawable;
import com.uniqlo.sg.catalogue.R;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ImageViewExt.kt */
/* loaded from: classes2.dex */
public final class a0 extends e7.f<Drawable> {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ v<Drawable> f22500d;

    public a0(v<Drawable> vVar) {
        this.f22500d = vVar;
    }

    @Override // e7.h
    public final void d(Object obj, f7.b bVar) {
        Drawable resource = (Drawable) obj;
        Intrinsics.checkNotNullParameter(resource, "resource");
        this.f22500d.u(resource);
    }

    @Override // e7.h
    public final void f(Drawable drawable) {
        this.f22500d.t(R.drawable.placeholder_grey_rectangle);
    }
}
