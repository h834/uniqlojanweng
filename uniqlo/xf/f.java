package xf;

import android.util.DisplayMetrics;
import uf.n;

/* compiled from: InflaterConfigModule_ProvidesBannerPortraitLayoutConfigFactory.java */
/* loaded from: classes2.dex */
public final class f implements wr.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f35673a;

    /* renamed from: b, reason: collision with root package name */
    public final d f35674b;

    /* renamed from: c, reason: collision with root package name */
    public final wr.a f35675c;

    public /* synthetic */ f(d dVar, i iVar, int i10) {
        this.f35673a = i10;
        this.f35674b = dVar;
        this.f35675c = iVar;
    }

    public final n a() {
        int i10 = this.f35673a;
        d dVar = this.f35674b;
        wr.a aVar = this.f35675c;
        switch (i10) {
            case 0:
                DisplayMetrics displayMetrics = (DisplayMetrics) aVar.get();
                dVar.getClass();
                n nVar = new n();
                nVar.f32528a = Float.valueOf(0.3f);
                nVar.f32529b = Float.valueOf(0.3f);
                nVar.f32530c = Integer.valueOf((int) (displayMetrics.heightPixels * 0.5f));
                nVar.f32531d = Integer.valueOf((int) (displayMetrics.widthPixels * 0.9f));
                nVar.f32533f = 48;
                nVar.f32532e = 65824;
                nVar.f32534g = -1;
                nVar.h = -2;
                Boolean bool = Boolean.TRUE;
                nVar.f32535i = bool;
                nVar.f32536j = bool;
                nVar.f32537k = bool;
                return nVar;
            default:
                DisplayMetrics displayMetrics2 = (DisplayMetrics) aVar.get();
                dVar.getClass();
                n nVar2 = new n();
                nVar2.f32530c = Integer.valueOf((int) (displayMetrics2.heightPixels * 0.8d));
                nVar2.f32531d = Integer.valueOf(displayMetrics2.widthPixels);
                nVar2.f32528a = Float.valueOf(1.0f);
                nVar2.f32529b = Float.valueOf(0.4f);
                nVar2.f32533f = 17;
                nVar2.f32532e = 327938;
                nVar2.f32534g = -1;
                nVar2.h = -1;
                Boolean bool2 = Boolean.FALSE;
                nVar2.f32535i = bool2;
                nVar2.f32536j = bool2;
                nVar2.f32537k = bool2;
                return nVar2;
        }
    }

    @Override // wr.a
    public final /* bridge */ /* synthetic */ Object get() {
        switch (this.f35673a) {
            case 0:
                return a();
            default:
                return a();
        }
    }
}
