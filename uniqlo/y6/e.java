package y6;

import android.graphics.Bitmap;
import androidx.annotation.NonNull;
import y6.g;

/* compiled from: GifDrawableResource.java */
/* loaded from: classes.dex */
public final class e extends w6.b<c> {
    public e(c cVar) {
        super(cVar);
    }

    @Override // w6.b, n6.r
    public final void a() {
        ((c) this.f34062a).f36672a.f36682a.f36694l.prepareToDraw();
    }

    @Override // n6.v
    public final void b() {
        c cVar = (c) this.f34062a;
        cVar.stop();
        cVar.f36675d = true;
        g gVar = cVar.f36672a.f36682a;
        gVar.f36686c.clear();
        Bitmap bitmap = gVar.f36694l;
        if (bitmap != null) {
            gVar.f36688e.d(bitmap);
            gVar.f36694l = null;
        }
        gVar.f36689f = false;
        g.a aVar = gVar.f36691i;
        com.bumptech.glide.j jVar = gVar.f36687d;
        if (aVar != null) {
            jVar.o(aVar);
            gVar.f36691i = null;
        }
        g.a aVar2 = gVar.f36693k;
        if (aVar2 != null) {
            jVar.o(aVar2);
            gVar.f36693k = null;
        }
        g.a aVar3 = gVar.f36696n;
        if (aVar3 != null) {
            jVar.o(aVar3);
            gVar.f36696n = null;
        }
        gVar.f36684a.clear();
        gVar.f36692j = true;
    }

    @Override // n6.v
    public final int c() {
        g gVar = ((c) this.f34062a).f36672a.f36682a;
        return gVar.f36684a.g() + gVar.f36697o;
    }

    @Override // n6.v
    @NonNull
    public final Class<c> d() {
        return c.class;
    }
}
