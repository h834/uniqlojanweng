package xf;

import android.app.Application;
import android.util.DisplayMetrics;
import uf.n;

/* compiled from: InflaterConfigModule_ProvidesCardPortraitConfigFactory.java */
/* loaded from: classes2.dex */
public final class h implements wr.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f35679a;

    /* renamed from: b, reason: collision with root package name */
    public final Object f35680b;

    /* renamed from: c, reason: collision with root package name */
    public final wr.a f35681c;

    public /* synthetic */ h(Object obj, wr.a aVar, int i10) {
        this.f35679a = i10;
        this.f35680b = obj;
        this.f35681c = aVar;
    }

    public final n a() {
        int i10 = this.f35679a;
        wr.a aVar = this.f35681c;
        Object obj = this.f35680b;
        switch (i10) {
            case 0:
                DisplayMetrics displayMetrics = (DisplayMetrics) aVar.get();
                ((d) obj).getClass();
                n nVar = new n();
                nVar.f32530c = Integer.valueOf((int) (displayMetrics.heightPixels * 0.8d));
                nVar.f32531d = Integer.valueOf((int) (displayMetrics.widthPixels * 0.7f));
                nVar.f32528a = Float.valueOf(0.6f);
                nVar.f32529b = Float.valueOf(1.0f);
                nVar.f32533f = 17;
                nVar.f32532e = 327970;
                nVar.f32534g = -2;
                nVar.h = -2;
                Boolean bool = Boolean.FALSE;
                nVar.f32535i = bool;
                nVar.f32536j = bool;
                nVar.f32537k = bool;
                return nVar;
            default:
                DisplayMetrics displayMetrics2 = (DisplayMetrics) aVar.get();
                ((d) obj).getClass();
                n nVar2 = new n();
                nVar2.f32530c = Integer.valueOf((int) (displayMetrics2.heightPixels * 0.9f));
                nVar2.f32531d = Integer.valueOf((int) (displayMetrics2.widthPixels * 0.9f));
                nVar2.f32529b = Float.valueOf(0.8f);
                nVar2.f32528a = Float.valueOf(0.8f);
                nVar2.f32533f = 17;
                nVar2.f32532e = 327938;
                nVar2.f32534g = -2;
                nVar2.h = -2;
                Boolean bool2 = Boolean.FALSE;
                nVar2.f32535i = bool2;
                nVar2.f32536j = bool2;
                nVar2.f32537k = bool2;
                return nVar2;
        }
    }

    @Override // wr.a
    public final Object get() {
        switch (this.f35679a) {
            case 0:
                return a();
            case 1:
                return a();
            default:
                ci.b bVar = (ci.b) this.f35680b;
                Application application = (Application) this.f35681c.get();
                bVar.getClass();
                com.bumptech.glide.j e10 = com.bumptech.glide.c.c(application).e(application);
                a7.g.D(e10);
                return e10;
        }
    }
}
